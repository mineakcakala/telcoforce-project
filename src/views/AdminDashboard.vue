<template>
  <div class="admin-wrapper">
    <div class="admin-container">
      
      <AdminHeader @logout="cikisYap" />

      <div class="admin-content">
        <AdminStats :total="subscribers.length" :active="activeCount" :debt="debtCount" />

        <SubscriberTable 
          v-model:searchQuery="searchQuery"
          :filteredSubscribers="filteredSubscribers"
          @open-add-modal="isAddModalOpen = true"
          @undo-last-action="sonIslemiGeriAl"
          @change-status="durumDegistir"
          @edit-subscriber="aboneDuzenleAc"
          @delete-subscriber="aboneSil"
        />
      </div>

      <AddSubscriberModal 
        v-if="isAddModalOpen" 
        @close="isAddModalOpen = false" 
        @save="kaydetYeniAbone" 
      />

      <EditSubscriberModal 
        v-if="isEditModalOpen" 
        :subscriberData="editingSubscriber" 
        @close="isEditModalOpen = false" 
        @save="kaydetDuzenleme" 
      />

    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import axios from 'axios';
import { useRouter } from 'vue-router';

// Bileşenleri İçeri Aktar
import AdminHeader from '@/components/admin/AdminHeader.vue';
import AdminStats from '@/components/admin/AdminStats.vue';
import SubscriberTable from '@/components/admin/SubscriberTable.vue';
import AddSubscriberModal from '@/components/admin/AddSubscriberModal.vue';
import EditSubscriberModal from '@/components/admin/EditSubscriberModal.vue';

const router = useRouter();

// --- STATE (VERİLER) ---
const subscribers = ref([]);
const searchQuery = ref('');
const isAddModalOpen = ref(false);
const isEditModalOpen = ref(false);
const editingSubscriber = ref({});

// --- COMPUTED (HESAPLANAN VERİLER) ---
const activeCount = computed(() => subscribers.value.filter(s => s.status === 'ACTIVE').length);
const debtCount = computed(() => subscribers.value.filter(s => s.status === 'DEBT_RESTRICTED' || s.status === 'SUSPENDED').length);

const filteredSubscribers = computed(() => {
  if (!searchQuery.value) return subscribers.value;
  return subscribers.value.filter(s => 
    (s.fullName && s.fullName.toLowerCase().includes(searchQuery.value.toLowerCase())) ||
    (s.phoneNumber && s.phoneNumber.includes(searchQuery.value))
  );
});

// --- API VE İŞ MANTIĞI FONKSİYONLARI ---
const fetchSubscribers = async () => {
  try {
    const res = await axios.get('http://localhost:8081/api/admin/lines/subscribers');
    subscribers.value = res.data; 
  } catch (e) { console.error("Bağlantı Hatası:", e); }
};

const durumDegistir = async (id, phoneNumber, newStatus) => {
  if (confirm(`Hattı ${newStatus} yapmak istediğinize emin misiniz?`)) {
    try {
      await axios.put(`http://localhost:8081/api/admin/lines/update-status/${id}?newStatus=${newStatus}`);
      await fetchSubscribers();
    } catch (e) { alert("Hata oluştu! Backend'i kontrol edin."); }
  }
};

const sonIslemiGeriAl = async () => {
  try {
    const response = await axios.post('http://localhost:8081/api/admin/lines/undo');
    alert("✅ " + response.data); 
    await fetchSubscribers();
  } catch (error) {
    if (error.response && error.response.status === 400) alert("ℹ️ " + error.response.data);
    else { console.error("Geri alma hatası:", error); alert("❌ İşlem geri alınırken bir hata oluştu."); }
  }
};

const aboneDuzenleAc = (abone) => {
  let ad = abone.firstName || "";
  let soyad = abone.lastName || "";
  if (!ad && abone.fullName) {
    const dizi = abone.fullName.trim().split(" ");
    ad = dizi[0];
    soyad = dizi.slice(1).join(" ");
  }
  editingSubscriber.value = { ...abone, firstName: ad, lastName: soyad };
  isEditModalOpen.value = true; 
};

const kaydetDuzenleme = async (guncelData) => {
  try {
    await axios.put(`http://localhost:8081/api/subscribers/update/${guncelData.id}`, guncelData);
    alert("Tüm abone bilgileri başarıyla güncellendi!");
    isEditModalOpen.value = false;
    await fetchSubscribers(); 
  } catch (error) { console.error("Güncelleme hatası:", error); alert("Sunucuya bağlanırken hata oluştu."); }
};

const aboneSil = async (id, ad, soyad) => {
  if (confirm(`${ad} ${soyad} isimli aboneyi tamamen silmek istediğinize emin misiniz? Bu işlem geri alınamaz!`)) {
    try {
      await axios.delete(`http://localhost:8081/api/subscribers/delete/${id}`);
      alert("Abone veritabanından silindi.");
      await fetchSubscribers(); 
    } catch (error) { console.error("Silme hatası:", error); alert("Silme işlemi başarısız oldu."); }
  }
};

const kaydetYeniAbone = async (yeniData) => {
  try {
    await axios.post(`http://localhost:8081/api/subscribers/create`, yeniData);
    alert("Yeni abone başarıyla oluşturuldu!");
    isAddModalOpen.value = false;
    await fetchSubscribers(); 
  } catch (error) { console.error("Ekleme hatası:", error); alert("Abone eklenirken hata oluştu."); }
};

const cikisYap = () => {
  localStorage.clear(); 
  window.dispatchEvent(new Event('auth-changed')); 
  router.push('/'); 
};

onMounted(() => {
  fetchSubscribers();
});
</script>

<style scoped>
/* Sadece Ana Taşıyıcı CSS'leri burada kaldı */
.admin-wrapper { background: #f0f2f5; min-height: 100vh; padding: 20px; font-family: 'Inter', sans-serif; }
.admin-container { max-width: 1200px; margin: 0 auto; }
</style>