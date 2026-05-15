<template>
  <div class="history-container">
    
    <UsageHeader 
      :current-user-role="currentUserRole"
      @role-change="handleRoleChange"
    />

    <ProxyAlertCard 
      v-if="proxyError"
      :proxy-error="proxyError"
      :current-user-role="currentUserRole"
    />

    <CdrLogTable 
      v-else
      :cdr-logs="cdrLogs"
    />

    <AdminAuthModal 
      v-if="showPasswordModal"
      @confirm="confirmPassword"
      @cancel="cancelPassword"
    />

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import axios from 'axios';

// Bileşenleri İçeri Aktar
import UsageHeader from '@/components/history/UsageHeader.vue';
import ProxyAlertCard from '@/components/history/ProxyAlertCard.vue';
import CdrLogTable from '@/components/history/CdrLogTable.vue';
import AdminAuthModal from '@/components/history/AdminAuthModal.vue';

const route = useRoute();

// --- STATE (VERİLER) ---
const cdrLogs = ref([]);
const currentUserRole = ref('USER'); 
const proxyError = ref(null);
const showPasswordModal = ref(false);
const expectedPassword = "user123";

// --- İŞ MANTIĞI VE PROXY KONTROLÜ ---
const handleRoleChange = async (newRole) => {
  if (newRole === 'ADMIN') {
    showPasswordModal.value = true;
  } else {
    currentUserRole.value = 'USER';
    await fetchData();
  }
};

const confirmPassword = async (enteredPassword) => {
  showPasswordModal.value = false; 
  
  if (enteredPassword === expectedPassword) {
    alert("✅ Şifre Doğru! Proxy kapıları açılıyor...");
    currentUserRole.value = 'ADMIN'; // Şifre doğruysa rolü ayarla
    await fetchData();
  } else {
    alert("❌ Hatalı Şifre! Güvenlik ihlali şüphesiyle 'USER' yetkisine düşürüldünüz.");
    currentUserRole.value = 'USER';
    await fetchData();
  }
};

const cancelPassword = async () => {
  showPasswordModal.value = false;
  currentUserRole.value = 'USER'; 
  await fetchData();
};

const fetchData = async () => {
  proxyError.value = null;
  cdrLogs.value = [];

  try {
    const response = await axios.get(`http://localhost:8081/api/cdr/history/${route.params.phoneNumber}`, {
      headers: { 'X-User-Role': currentUserRole.value }
    });
    cdrLogs.value = response.data;
  } catch (err) {
    if (err.response && err.response.status === 403) {
      proxyError.value = err.response.data || "Sadece Sistem Yöneticileri (ADMIN) bu verilere ulaşabilir.";
    } else {
      console.error("Beklenmeyen bir hata oluştu:", err);
    }
  }
};

onMounted(fetchData);
</script>

<style scoped>
/* Sadece ana konteyner CSS'i kaldı */
.history-container { max-width: 1000px; margin: 40px auto; padding: 0 20px; font-family: 'Segoe UI', sans-serif; }
</style>