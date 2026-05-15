<template>
  <div class="dashboard-wrapper">
    <div class="dashboard-container">
      
      <Sidebar 
        :abone-data="aboneData" 
        :active-tab="activeTab" 
        @change-tab="activeTab = $event" 
        @logout="cikisYap" 
      />

      <main class="main-content">
        <SummaryTab 
          v-if="activeTab === 'ozet'"
          :abone-data="aboneData"
          :bildirimler="bildirimler"
          :available-packages="availablePackages"
          :base-tariff-price="baseTariffPrice"
          :is-loading="isLoading"
          v-model:selectedAddons="selectedAddons"
          @save-packages="paketleriKaydet"
          @simulate-usage="kullanimiSimuleEt"
          @go-to-history="goToUsageHistory"
        />

        <InvoiceTab 
          v-if="activeTab === 'fatura'"
          :abone-data="aboneData"
          :saved-addons="savedAddons"
          :base-tariff-price="baseTariffPrice"
          :db-fatura-tutari="dbFaturaTutari"
          :siparis-sonucu="siparisSonucu"
          :available-packages="availablePackages"
        />

        <PackagesTab 
          v-if="activeTab === 'paketler'"
          :addons-list="aboneData.activeAddons"
        />
      </main>

    </div>
  </div>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

// Vite/Vue projelerinde '@' işareti direkt olarak 'src' klasörünü temsil eder.
// Bu en temiz ve en profesyonel import yöntemidir:
import Sidebar from '@/components/dashboard/Sidebar.vue'
import SummaryTab from '@/components/dashboard/SummaryTab.vue'
import InvoiceTab from '@/components/dashboard/InvoiceTab.vue'
import PackagesTab from '@/components/dashboard/PackagesTab.vue'

const router = useRouter()

// --- ANA STATE (VERİLER) ---
const activeTab = ref('ozet')
const isLoading = ref(false)
const siparisSonucu = ref(null) 
const cdrLogs = ref([]) 
const bildirimler = ref([])
const dbFaturaTutari = ref(150.0);

const availablePackages = ref([
  { code: 'SPOTIFY', name: 'Spotify Premium', price: 30, extraGb: 0, extraMin: 0 },
  { code: 'SOCIAL', name: 'Sosyal Medya Paketi', price: 40, extraGb: 10, extraMin: 0 },
  { code: 'GAMER', name: 'Gamer Paketi', price: 45, extraGb: 5, extraMin: 0 },
  { code: 'ROAMING', name: 'Yurt Dışı Dolaşım', price: 50, extraGb: 2, extraMin: 100 }
])
const baseTariffPrice = ref(150)
const selectedAddons = ref([]) 
const savedAddons = ref([])    

const aboneData = ref({ 
  id: 0, fullName: "", phoneNumber: "", lineType: "", tariffName: "", status: "ACTIVE", 
  totalInternet: 10, remainingInternet: 10, 
  totalMinutes: 1000, remainingMinutes: 1000, 
  totalSms: 1000, remainingSms: 1000,
  activeAddons: []
})

// --- ANA FONKSİYONLAR (İŞ MANTIĞI) ---
const bildirimEkle = (type, mesaj) => {
  const id = Date.now();
  bildirimler.value.push({ id, type, mesaj });
  setTimeout(() => { bildirimler.value = bildirimler.value.filter(b => b.id !== id); }, 6000);
}

const goToUsageHistory = () => {
  router.push({ name: 'UsageHistory', params: { phoneNumber: aboneData.value.phoneNumber } });
};

const getCdrHistory = async () => {
  if (!aboneData.value?.phoneNumber) return; 
  try {
    const response = await axios.get(`http://localhost:8081/api/cdr/history/${aboneData.value.phoneNumber}`);
    cdrLogs.value = response.data;
  } catch (error) { console.error("CDR Hatası:", error); }
};

const paketleriKaydet = async () => {
  if (selectedAddons.value.length === 0) { alert("⚠️ En az bir ek paket seçin."); return; }
  isLoading.value = true;
  siparisSonucu.value = null; 
  const yeniEklenenler = selectedAddons.value.filter(x => !savedAddons.value.includes(x));

  try {
    const res = await axios.post(`http://localhost:8081/api/subscribers/${aboneData.value.id}/add-packages`, selectedAddons.value);
    
    yeniEklenenler.forEach(code => {
      const pkg = availablePackages.value.find(p => p.code === code);
      if (pkg) {
        aboneData.value.totalInternet += pkg.extraGb;
        aboneData.value.remainingInternet = parseFloat((aboneData.value.remainingInternet + pkg.extraGb).toFixed(2));
        aboneData.value.totalMinutes += pkg.extraMin;
        aboneData.value.remainingMinutes += pkg.extraMin;
        // Yeni alınan paketi listeye ekle ki "Paketlerim" anında güncellensin
        if (!aboneData.value.activeAddons) aboneData.value.activeAddons = [];
        aboneData.value.activeAddons.push(code); 
      }
    });

    savedAddons.value = [...selectedAddons.value];
    siparisSonucu.value = res.data; 
    activeTab.value = 'fatura'; 
    alert("✅ İşlem Başarılı: Paketler faturaya yansıtıldı!");

  } catch (e) {
    console.error("Paket ekleme hatası:", e);
    alert("❌ Paket eklenemedi. Veritabanına ulaşılamıyor.");
  } finally {
    isLoading.value = false;
  }
}

const kullanimiSimuleEt = async () => {
  if (aboneData.value.remainingInternet > 0) {
    const harcananGb = 2.00; 
    try {
      await axios.put(`http://localhost:8081/api/subscribers/use-data/${aboneData.value.id}?usedGB=${harcananGb}`);
      const yeniDeger = (aboneData.value.remainingInternet - harcananGb).toFixed(2);
      aboneData.value.remainingInternet = Math.max(0, parseFloat(yeniDeger));
    } catch (error) {
      alert("❌ Java sunucusuna bağlanılamadı veya işlem reddedildi!");
    }
  } 
};

const cikisYap = () => { 
  localStorage.clear(); window.dispatchEvent(new Event('auth-changed')); router.push('/'); 
}

// OBSERVER PATTERN
watch(() => aboneData.value.remainingInternet, (yeniKalan, eskiKalan) => {
  if (yeniKalan < eskiKalan) {
    const yuzde = (yeniKalan / aboneData.value.totalInternet) * 100;
    if (yeniKalan <= 0) bildirimEkle('danger', '🛑 [Observer Tetiklendi]: İnternet paketiniz tamamen tükendi!');
    else if (yuzde <= 20) bildirimEkle('warning', `⚠️ [Observer Tetiklendi]: İnternet kotanızın %80'ini kullandınız!`);
  }
})

// SAYFA YÜKLENDİĞİNDE VERİLERİ ÇEK
onMounted(async () => {
  const currentId = localStorage.getItem('userId');
  if (!currentId) { router.push('/'); return; } 
  try {
    const res = await axios.get(`http://localhost:8081/api/subscribers/summary/${currentId}`);
    aboneData.value = { ...aboneData.value, ...res.data, id: parseInt(currentId) };
    if (res.data.invoiceAmount) dbFaturaTutari.value = res.data.invoiceAmount;
    if (res.data.activeAddons) {
        savedAddons.value = res.data.activeAddons;
        selectedAddons.value = [...res.data.activeAddons]; 
    }
    localStorage.setItem('userName', res.data.fullName);
    window.dispatchEvent(new Event('auth-changed')); 
    await getCdrHistory();
  } catch (e) { 
    console.error("Veri çekilemedi:", e); 
  }
});
</script>

<style scoped>
.dashboard-wrapper { background: #f4f7fa; min-height: 100vh; padding: 40px 20px; }
.dashboard-container { max-width: 1200px; margin: 0 auto; display: flex; gap: 30px; align-items: flex-start; }
.main-content { flex-grow: 1; }
.page-title { margin-bottom: 25px; color: #2d3748; font-size: 26px; font-weight: 700; }
</style>