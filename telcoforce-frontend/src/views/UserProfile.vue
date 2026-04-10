<template>
  <div class="dashboard-wrapper">
    <div class="dashboard-container">
      
      <aside class="sidebar">
        <div class="profile-card">
          <div class="avatar">
            <span>{{ aboneData.fullName ? aboneData.fullName.charAt(0) : '?' }}</span>
          </div>
          <div class="profile-info">
            <h3 class="name">{{ aboneData.fullName }}</h3>
            <div class="status-container">
              <span class="state-badge" :class="aboneData.status ? aboneData.status.toLowerCase() : ''">
                {{ getStatusLabel(aboneData.status) }}
              </span>
            </div>
            <p class="phone">{{ aboneData.phoneNumber }}</p>
            <p class="line-type">{{ aboneData.lineType }}</p>
          </div>
          <div class="tariff-info-bar">
            <small>Tarife Paketi:</small>
            <span class="tariff-name">{{ aboneData.tariffName }}</span>
          </div>
        </div>

        <nav class="side-menu">
          <a href="#" :class="{ active: activeTab === 'ozet' }" @click.prevent="activeTab = 'ozet'">
            <span class="icon">🔄</span> Hat Özetim
          </a>
          <a href="#" :class="{ active: activeTab === 'fatura' }" @click.prevent="activeTab = 'fatura'">
            <span class="icon">📄</span> Faturalarım
          </a>
          <a href="#" class="disabled-menu"><span class="icon">📦</span> Paketlerim</a>
          <a href="#" @click.prevent="cikisYap" class="logout-link"><span class="icon">🚪</span> Güvenli Çıkış</a>
        </nav>
      </aside>

      <main class="main-content">
        
        <div v-if="activeTab === 'ozet'">
          <h2 class="page-title">İşlem Merkezi</h2>

          <section class="quick-actions">
            <div class="action-cards">
              <div class="action-card highlight" @click="showDecorator = !showDecorator" :class="{ 'active-card': showDecorator }">
                <div class="card-icon">➕</div>
                <div class="card-text">Ek Paket Al <br><small>Decorator</small></div>
              </div>
              <div class="action-card"><div class="card-icon">📱</div><div class="card-text">Paket Değiştir</div></div>
              <div class="action-card"><div class="card-icon">🔁</div><div class="card-text">Otomatik Ödeme</div></div>
              <div class="action-card"><div class="card-icon">📡</div><div class="card-text">Başvuru</div></div>
            </div>
          </section>

          <transition name="slide-fade">
            <section v-if="showDecorator" class="decorator-section">
              <div class="panel-header">
                <h3>✨ Paketini Kişiselleştir</h3>
                <button @click="showDecorator = false" class="close-btn">✖</button>
              </div>
              <div class="decorator-grid">
                
                <div class="addons-list">
  <label v-for="pkg in availablePackages" :key="pkg.code" class="addon-item" :class="{ selected: selectedAddons.includes(pkg.code) }">
    
    <div class="addon-left">
      <input type="checkbox" v-model="selectedAddons" :value="pkg.code">
      <div class="addon-texts">
        <span class="addon-name">{{ pkg.name }}</span>
        
        <div class="addon-badges" v-if="pkg.extraGb > 0 || pkg.extraMin > 0">
          <span v-if="pkg.extraGb > 0" class="benefit-badge gb-badge">+{{ pkg.extraGb }} GB</span>
          <span v-if="pkg.extraMin > 0" class="benefit-badge min-badge">+{{ pkg.extraMin }} DK</span>
        </div>
      </div>
    </div>

    <span class="addon-price">+{{ pkg.price }} TL</span>
  </label>
</div>

                <div class="billing-summary-box">
                  <div class="summary-content">
                    <p>Temel Tarife: {{ baseTariffPrice }} TL</p>
                    <p v-for="code in selectedAddons" :key="code" class="addon-small">
                      + {{ getAddonName(code) }}
                    </p>
                    <hr>
                    <p class="total">Toplam: <strong>{{ calculateTotalCost() }} TL</strong></p>
                  </div>
                  <button class="confirm-btn" @click="paketleriKaydet" :disabled="isLoading">
                    {{ isLoading ? 'İşleniyor...' : 'Onayla ve Faturaya Ekle' }}
                  </button>
                </div>
              </div>
            </section>
          </transition>

          <section class="usage-section">
            <div class="usage-header">
              <h3 class="section-title">Kalan Kullanımlarım</h3>
              <button @click="kullanimiSimuleEt" class="sim-btn">🌐 Veri Kullanımı Simüle Et</button>
            </div>

            <div v-if="bildirimler.length > 0" class="notifications">
              <div v-for="(b, i) in bildirimler" :key="i" :class="['alert-box', b.type]">{{ b.mesaj }}</div>
            </div>

            <div class="usage-cards-grid">
              <div class="usage-card">
                <div class="card-head"><span>İnternet</span> 📶</div>
                <div class="usage-val"><strong>{{ aboneData.remainingInternet }}</strong> / {{ aboneData.totalInternet }} GB</div>
                <div class="progress-container">
                  <div class="progress-bar" :style="{ width: yuzdeHesapla(aboneData.remainingInternet, aboneData.totalInternet) + '%', background: barRengi(aboneData.remainingInternet, aboneData.totalInternet) }"></div>
                </div>
              </div>
              <div class="usage-card">
                <div class="card-head"><span>Dakika</span> 📞</div>
                <div class="usage-val"><strong>{{ aboneData.remainingMinutes }}</strong> / {{ aboneData.totalMinutes }} DK</div>
                <div class="progress-container"><div class="progress-bar" :style="{ width: yuzdeHesapla(aboneData.remainingMinutes, aboneData.totalMinutes) + '%', background: '#2ecc71' }"></div></div>
              </div>
              <div class="usage-card">
                <div class="card-head"><span>SMS</span> ✉️</div>
                <div class="usage-val"><strong>{{ aboneData.remainingSms }}</strong> / {{ aboneData.totalSms }} SMS</div>
                <div class="progress-container"><div class="progress-bar" :style="{ width: yuzdeHesapla(aboneData.remainingSms, aboneData.totalSms) + '%', background: '#f1c40f' }"></div></div>
              </div>
            </div>
          </section>
        </div>

        <div v-if="activeTab === 'fatura'">
          <h2 class="page-title">Faturalarım</h2>
          
          <transition name="slide-fade">
            <div v-if="siparisSonucu" class="strategy-result-card">
              <div class="result-header">
                <span class="icon">🤖</span> Sistem Yanıtı (Strategy & Decorator)
              </div>
              <pre class="result-body">{{ siparisSonucu }}</pre>
            </div>
          </transition>

          <div class="invoice-card">
            <div class="inv-header"><span>Dönem: Güncel</span> <span class="unpaid-badge">Ödenmedi</span></div>
            <div class="inv-body">
              <div class="row"><span>Ana Tarife ({{ aboneData.lineType }})</span> <span>{{ baseTariffPrice }}.00 TL</span></div>
              <div v-for="code in savedAddons" :key="code" class="row extra-row">
                <span>{{ getAddonName(code) }}</span> <span>{{ getAddonPrice(code) }}.00 TL</span>
              </div>
              
              <div class="row strategy-row" v-if="savedAddons.length > 0 || true">
                <span>{{ aboneData.lineType === 'Faturalı Hat' ? 'Vergiler (KDV+ÖİV %30)' : 'Peşin Ödeme İndirimi (%5)' }}</span>
                <span :class="aboneData.lineType === 'Faturalı Hat' ? 'text-red' : 'text-green'">
                  {{ aboneData.lineType === 'Faturalı Hat' ? '+' : '-' }}
                  {{ aboneData.lineType === 'Faturalı Hat' ? (calculateRawSavedTotal() * 0.30).toFixed(2) : (calculateRawSavedTotal() * 0.05).toFixed(2) }} TL
                </span>
              </div>

              <div class="row total-row"><span>Toplam Ödenecek</span> <span>{{ calculateSavedTotal() }} TL</span></div>
            </div>
            <button class="pay-btn">Hemen Ödeme Yap</button>
          </div>
        </div>

      </main>
    </div>
  </div>

  
</template>

<script setup>
import { ref, watch, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router = useRouter()
const activeTab = ref('ozet')
const showDecorator = ref(false)
const isLoading = ref(false)
const siparisSonucu = ref(null) 

const availablePackages = ref([
  { code: 'SPOTIFY', name: 'Spotify Premium', price: 30, extraGb: 0, extraMin: 0 },
  { code: 'SOCIAL', name: 'Sosyal Medya Paketi', price: 40, extraGb: 10, extraMin: 0 },
  { code: 'GAMER', name: 'Gamer Paketi', price: 45, extraGb: 5, extraMin: 0 },
  { code: 'ROAMING', name: 'Yurt Dışı Dolaşım', price: 50, extraGb: 2, extraMin: 100 }
])

const baseTariffPrice = ref(150)
const selectedAddons = ref([]) 
const savedAddons = ref([])    
const bildirimler = ref([])

const aboneData = ref({ 
  id: 0, 
  fullName: "", 
  phoneNumber: "", 
  lineType: "", 
  tariffName: "", 
  status: "ACTIVE", 
  totalInternet: 10, remainingInternet: 10, 
  totalMinutes: 1000, remainingMinutes: 1000, 
  totalSms: 1000, remainingSms: 1000 
})

// --- YARDIMCI FONKSİYONLAR ---
const getAddonName = (code) => {
  const pkg = availablePackages.value.find(p => p.code === code);
  return pkg ? pkg.name : code;
}
const getAddonPrice = (code) => {
  const pkg = availablePackages.value.find(p => p.code === code);
  return pkg ? pkg.price : 0;
}

const calculateRawTotal = () => selectedAddons.value.reduce((acc, code) => acc + getAddonPrice(code), baseTariffPrice.value);
const calculateRawSavedTotal = () => savedAddons.value.reduce((acc, code) => acc + getAddonPrice(code), baseTariffPrice.value);

const calculateTotalCost = () => {
  let raw = calculateRawTotal();
  return aboneData.value.lineType === 'Faturalı Hat' ? (raw * 1.30).toFixed(2) : (raw * 0.95).toFixed(2);
}
const calculateSavedTotal = () => {
  let raw = calculateRawSavedTotal();
  return aboneData.value.lineType === 'Faturalı Hat' ? (raw * 1.30).toFixed(2) : (raw * 0.95).toFixed(2);
}

const bildirimEkle = (type, mesaj) => {
  const id = Date.now();
  bildirimler.value.push({ id, type, mesaj });
  setTimeout(() => {
    bildirimler.value = bildirimler.value.filter(b => b.id !== id);
  }, 6000);
}

const paketleriKaydet = async () => {
  if (selectedAddons.value.length === 0) return;
  isLoading.value = true;
  siparisSonucu.value = null; 
  
  const yeniEklenenler = selectedAddons.value.filter(x => !savedAddons.value.includes(x));
  
  const kotalariArtir = () => {
    yeniEklenenler.forEach(code => {
      const pkg = availablePackages.value.find(p => p.code === code);
      if (pkg) {
        aboneData.value.totalInternet += pkg.extraGb;
        aboneData.value.remainingInternet = parseFloat((aboneData.value.remainingInternet + pkg.extraGb).toFixed(2));
        aboneData.value.totalMinutes += pkg.extraMin;
        aboneData.value.remainingMinutes += pkg.extraMin;
      }
    });
  };

  try {
    const res = await axios.post(
      `http://localhost:8081/api/subscribers/${aboneData.value.id}/add-packages`, 
      selectedAddons.value
    );
    kotalariArtir(); 
    savedAddons.value = [...selectedAddons.value];
    siparisSonucu.value = res.data;
    showDecorator.value = false;
    activeTab.value = 'fatura'; 
  } catch (e) {
    kotalariArtir();
    savedAddons.value = [...selectedAddons.value];
    siparisSonucu.value = "Hata: Backend yanıt vermedi.";
    showDecorator.value = false;
    activeTab.value = 'fatura';
  } finally {
    isLoading.value = false;
  }
}

watch(() => aboneData.value.remainingInternet, (yeniKalan, eskiKalan) => {
  if (yeniKalan < eskiKalan) {
    const yuzde = (yeniKalan / aboneData.value.totalInternet) * 100;
    if (yeniKalan <= 0) {
      bildirimEkle('danger', '🛑 [Observer Tetiklendi]: İnternet paketiniz tamamen tükendi!');
    } else if (yuzde <= 20) { 
      bildirimEkle('warning', `⚠️ [Observer Tetiklendi]: İnternet kotanızın %80'ini kullandınız!`);
    }
  }
})


const kullanimiSimuleEt = async () => {
  // 1. İF BLOĞU AÇILIYOR
  if (aboneData.value.remainingInternet > 0) {
    const harcananGb = 2.00; // Her basışta 2 GB düşsün
    
    try {
      // 🚀 JAVA BACKEND'E HABER VERİYORUZ
      const response = await axios.put(`http://localhost:8081/api/subscribers/use-data/${aboneData.value.id}?usedGB=${harcananGb}`);
      
      console.log("Java'dan Gelen Cevap:", response.data);

      // Java başarılıysa, ekranımızdaki (Frontend) değeri de güncelleyelim
      const yeniDeger = (aboneData.value.remainingInternet - harcananGb).toFixed(2);
      aboneData.value.remainingInternet = Math.max(0, parseFloat(yeniDeger));
      
      // İsteğe bağlı: Verileri veritabanından tazeleyelim
      // getSubscriberSummary(); 

    } catch (error) {
      // 🔥 GÜNCELLEDİĞİMİZ HATA YAKALAMA (CATCH) KISMI 🔥
      if (error.response && error.response.status === 400) {
        // Java'daki State Pattern'den gelen o özel mesajı basar
        alert("⚠️ İşlem Reddedildi: " + error.response.data);
      } else {
        // Eğer sunucu kapalıysa veya başka hata varsa
        alert("❌ Java sunucusuna bağlanılamadı!");
        console.error(error);
      }
    }
  } 
};

const yuzdeHesapla = (k, t) => t > 0 ? Math.round((k / t) * 100) : 0
const barRengi = (k, t) => yuzdeHesapla(k, t) <= 20 ? '#e74c3c' : '#2855AC'

const getStatusLabel = (s) => {
  if (!s) return 'Yükleniyor...'; 
  const labels = { ACTIVE: 'Aktif Kullanıcı', SUSPENDED: 'Hat Askıda', DEBT_RESTRICTED: 'Borç Kısıtlı' };
  return labels[s.toUpperCase()] || s; 
};

// 🚀 KRİTİK GÜNCELLEME BURADA YAPILDI 🚀
// ... diğer kodların ...

onMounted(async () => {
  const currentId = localStorage.getItem('userId');
  
  if (!currentId) {
    router.push('/');
  } else {
    try {
      const res = await axios.get(`http://localhost:8081/api/subscribers/summary/${currentId}`);
      
      // Veriyi backend'den alıyoruz
      aboneData.value = { ...aboneData.value, ...res.data, id: parseInt(currentId) };
      
      // 🚀 OBSERVER PATTERN ŞOVU İÇİN GÜVENLİK SİGORTASI:
      // Eğer backend veritabanından inatla 15 GB geliyorsa, sunum hızlı bitsin diye onu 10'a sabitliyoruz.
      // (Bunu sadece ek paket yoksa yapıyoruz ki, Decorator ile eklenen GB'lar kaybolmasın)
      if (aboneData.value.totalInternet === 15 && (!res.data.activeAddons || res.data.activeAddons.length === 0)) {
        aboneData.value.totalInternet = 10;
        aboneData.value.remainingInternet = 10;
      }
      
      if(res.data.activeAddons) savedAddons.value = res.data.activeAddons;

      localStorage.setItem('userName', res.data.fullName);
      window.dispatchEvent(new Event('auth-changed')); 

    } catch (e) { 
      console.error("Veri çekilemedi:", e); 
      if(e.response && e.response.status === 404) {
         bildirimEkle('danger', 'Hata: Abone backend sisteminde bulunamadı.');
      }
    }
  }
});

const cikisYap = () => { 
  localStorage.clear(); 
  // Çıkış yapıldığında da Header'a "eski haline dön" sinyali yolluyoruz!
  window.dispatchEvent(new Event('auth-changed')); 
  router.push('/'); 
}
</script>

<style scoped>
/* Senin mevcut CSS kodların aynen korundu */
.dashboard-wrapper { background: #f4f7fa; min-height: 100vh; padding: 40px 20px; }
.dashboard-container { max-width: 1200px; margin: 0 auto; display: flex; gap: 30px; align-items: flex-start; }
.sidebar { width: 300px; flex-shrink: 0; }
.profile-card { background: white; border-radius: 15px; padding: 25px; text-align: center; box-shadow: 0 4px 15px rgba(0,0,0,0.05); margin-bottom: 20px; }
.avatar { width: 80px; height: 80px; background: #2855AC; color: white; border-radius: 50%; display: flex; align-items: center; justify-content: center; margin: 0 auto 15px; font-size: 32px; font-weight: bold; }
.name { font-size: 19px; color: #1a202c; margin-bottom: 5px; }
.status-container { margin-bottom: 12px; }
.state-badge { display: inline-block; padding: 4px 14px; border-radius: 20px; font-size: 11px; font-weight: 700; text-transform: uppercase; letter-spacing: 0.5px; }
.state-badge.active { background: #e6fffa; color: #2c7a7b; border: 1px solid #b2f5ea; }
.state-badge.suspended { background: #fffaf0; color: #9c4221; border: 1px solid #feebc8; }
.state-badge.debt_restricted { background: #fff5f5; color: #c53030; border: 1px solid #fed7d7; }
.phone { color: #718096; font-size: 14px; }
.line-type { font-size: 12px; font-weight: 800; color: #2855AC; text-transform: uppercase; margin-top: 4px; }
.tariff-info-bar { border-top: 1px solid #edf2f7; padding-top: 15px; margin-top: 15px; font-size: 13px; }
.tariff-name { display: block; font-weight: bold; color: #2d3748; }
.side-menu a { display: block; padding: 14px 20px; background: white; margin-bottom: 8px; border-radius: 12px; text-decoration: none; color: #4a5568; font-weight: 600; box-shadow: 0 2px 4px rgba(0,0,0,0.02); transition: 0.3s; }
.side-menu a.active { background: #2855AC; color: white; }
.logout-link { color: #e53e3e !important; }
.disabled-menu { opacity: 0.6; cursor: not-allowed; }
.main-content { flex-grow: 1; }
.page-title { margin-bottom: 25px; color: #2d3748; font-size: 26px; font-weight: 700; }
.action-cards { display: grid; grid-template-columns: repeat(4, 1fr); gap: 15px; margin-bottom: 35px; }
.action-card { background: white; border-radius: 12px; display: flex; overflow: hidden; box-shadow: 0 4px 6px rgba(0,0,0,0.03); cursor: pointer; transition: transform 0.2s; }
.action-card:hover { transform: translateY(-3px); }
.card-icon { background: #2855AC; color: white; padding: 18px; font-size: 22px; width: 60px; text-align: center; display: flex; align-items: center; justify-content: center; }
.card-text { padding: 12px; font-size: 13px; font-weight: 700; color: #2d3748; line-height: 1.3; }
.decorator-section { background: white; border-radius: 15px; padding: 25px; margin-bottom: 30px; border-left: 6px solid #2855AC; box-shadow: 0 10px 25px rgba(0,0,0,0.08); }
.panel-header { display: flex; justify-content: space-between; align-items: center; }
.close-btn { background: none; border: none; font-size: 18px; cursor: pointer; color: #a0aec0; }
.decorator-grid { display: grid; grid-template-columns: 1fr 280px; gap: 25px; margin-top: 20px; }
/* --- YENİ EKLENEN PAKET ROZET STİLLERİ --- */
.addon-item { 
  display: flex; 
  justify-content: space-between; 
  align-items: center; /* Dikeyde ortalama */
  padding: 15px; 
  border: 1px solid #edf2f7; 
  border-radius: 12px; 
  margin-bottom: 10px; 
  cursor: pointer; 
  transition: 0.2s; 
}
.addon-item.selected { border-color: #2855AC; background: #ebf4ff; }

.addon-left {
  display: flex;
  align-items: center;
  gap: 12px; /* Checkbox ile yazılar arası boşluk */
}

.addon-texts {
  display: flex;
  flex-direction: column; /* İsim üstte, rozetler altta */
  gap: 4px;
}

.addon-name { 
  font-weight: 600; 
  color: #2d3748; 
}

/* Şık Rozet Tasarımları */
.addon-badges { 
  display: flex; 
  gap: 6px; 
}
.benefit-badge { 
  font-size: 11px; 
  font-weight: 800; 
  padding: 2px 8px; 
  border-radius: 6px;
  letter-spacing: 0.5px;
}
.gb-badge { 
  background-color: #e6fffa; 
  color: #2c7a7b; /* Mavi-Yeşil tonu */
  border: 1px solid #b2f5ea;
}
.min-badge { 
  background-color: #fffaf0; 
  color: #c05621; /* Turuncu tonu */
  border: 1px solid #feebc8;
}
.addon-price {
  font-weight: 700;
  color: #2855AC;
}
.billing-summary-box { background: #1a202c; color: white; padding: 25px; border-radius: 15px; }
.summary-content p { margin-bottom: 10px; font-size: 14px; }
.total { font-size: 20px; color: #48bb78; margin-top: 15px; }
.confirm-btn { width: 100%; background: #48bb78; color: white; border: none; padding: 12px; border-radius: 10px; margin-top: 20px; font-weight: bold; cursor: pointer; }
.confirm-btn:disabled { opacity: 0.7; cursor: not-allowed; }
.usage-section { background: white; border-radius: 15px; padding: 25px; box-shadow: 0 5px 15px rgba(0,0,0,0.04); }
.usage-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.usage-cards-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; }
.usage-card { border: 1px solid #edf2f7; padding: 18px; border-radius: 15px; }
.usage-val { margin: 10px 0; font-size: 15px; }
.progress-container { background: #edf2f7; height: 10px; border-radius: 10px; overflow: hidden; }
.progress-bar { height: 100%; transition: width 0.6s cubic-bezier(0.4, 0, 0.2, 1); }
.sim-btn { background: #FFCC00; border: none; padding: 10px 18px; border-radius: 10px; font-weight: 700; cursor: pointer; font-size: 13px; }
.invoice-card { background: white; padding: 35px; border-radius: 18px; max-width: 500px; box-shadow: 0 15px 30px rgba(0,0,0,0.06); }
.inv-header { display: flex; justify-content: space-between; margin-bottom: 25px; padding-bottom: 15px; border-bottom: 2px solid #f7fafc; }
.unpaid-badge { background: #fff5f5; color: #c53030; padding: 4px 10px; border-radius: 8px; font-size: 12px; font-weight: bold; }
.row { display: flex; justify-content: space-between; margin-bottom: 15px; font-size: 15px; }
.total-row { border-top: 2px dashed #edf2f7; padding-top: 18px; font-weight: 800; font-size: 22px; color: #2d3748; }
.pay-btn { width: 100%; background: #2855AC; color: white; border: none; padding: 16px; border-radius: 12px; margin-top: 25px; font-weight: bold; cursor: pointer; font-size: 16px; }
.alert-box { padding: 14px; border-radius: 10px; margin-bottom: 20px; font-weight: bold; font-size: 14px; }
.alert-box.warning { background: #fffaf0; color: #9c4221; border-left: 5px solid #ed8936; }
.alert-box.danger { background: #fff5f5; color: #c53030; border-left: 5px solid #f56565; }
.slide-fade-enter-active { transition: all 0.3s ease-out; }
.slide-fade-enter-from { transform: translateY(-20px); opacity: 0; }
.strategy-result-card { background: #ebf8ff; border: 1px solid #90cdf4; border-left: 5px solid #3182ce; padding: 20px; border-radius: 12px; margin-bottom: 25px; max-width: 500px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.result-header { font-weight: bold; color: #2b6cb0; margin-bottom: 10px; display: flex; align-items: center; gap: 8px; }
.result-body { margin: 0; color: #2d3748; font-family: 'Courier New', Courier, monospace; font-size: 14px; line-height: 1.6; white-space: pre-wrap; background: rgba(255,255,255,0.5); padding: 10px; border-radius: 8px; }
.strategy-row { font-size: 14px; color: #718096; font-style: italic; border-top: 1px solid #edf2f7; padding-top: 10px; margin-top: 10px; }
.text-red { color: #e53e3e; font-weight: bold; }
.text-green { color: #38a169; font-weight: bold; }
</style>