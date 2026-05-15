<template>
  <div class="login-wrapper">
    <div class="bg-shape shape-1"></div>
    <div class="bg-shape shape-2"></div>

    <div class="login-card">
      
      <div class="brand-section">
        <div class="logo-circle">
          <svg viewBox="0 0 100 100" xmlns="http://www.w3.org/2000/svg" class="logo-svg">
            <circle cx="50" cy="50" r="50" fill="#FFCC00" />
            <path d="M 20 60 Q 50 15 80 60" stroke="#FFFFFF" stroke-width="8" stroke-linecap="round" fill="none"/>
            <path d="M 35 75 Q 50 45 65 75" stroke="#FFFFFF" stroke-width="6" stroke-linecap="round" fill="none"/>
            <circle cx="80" cy="60" r="7" fill="#2855AC" />
          </svg>
        </div>
        <h1 class="brand-name">TelcoForce</h1>
        <p class="brand-subtitle">Yönetim Paneli</p>
      </div>

      <transition name="fade">
        <div v-if="errorMessage" class="error-badge">
          ⚠️ {{ errorMessage }}
        </div>
      </transition>

      <form @submit.prevent="handleLogin" class="login-form">
        
        <div class="input-group">
          <span class="input-icon">👤</span>
          <input 
            type="text" 
            v-model="username" 
            class="custom-input" 
            placeholder="Kullanıcı Adı (Örn: admin)" 
            required 
            :disabled="isLoading"
          />
        </div>

        <div class="input-group">
          <span class="input-icon">🔒</span>
          <input 
            type="password" 
            v-model="password" 
            class="custom-input" 
            placeholder="Şifre (Örn: 1234)" 
            required 
            :disabled="isLoading"
          />
        </div>

        <button type="submit" class="btn-login" :disabled="isLoading || !username || !password">
          <span v-if="!isLoading">Sisteme Giriş Yap</span>
          <span v-else class="loader"></span>
        </button>

      </form>
      
      <div class="login-footer">
        <p>Güvenli Bağlantı Noktası © 2026</p>
      </div>

    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
// import axios from 'axios'; // Gerçek API bağlantısı için

const router = useRouter();
const username = ref('');
const password = ref('');
const isLoading = ref(false);
const errorMessage = ref('');

const handleLogin = async () => {
  isLoading.value = true;
  errorMessage.value = '';

  // API İsteği simülasyonu (Gerçekçilik için 1 saniye bekletiyoruz)
  setTimeout(() => {
      // 1. ADMIN GİRİŞİ
    if (username.value === 'admin' && password.value === '1234') {
      localStorage.setItem('userId', '1'); // <-- BUNU EKLE
      localStorage.setItem('role', 'ADMIN');
      
      // ÇÖZÜM: Yönlendirmeyi 50 milisaniye geciktirerek çakışmayı önlüyoruz
      setTimeout(() => {
        // DİKKAT: Eğer router dosyasında path farklıysa burayı düzelt! (Örn: '/admin-panel')
        router.push('/admin');
      }, 50);
    }  
     // 2. KULLANICI GİRİŞİ (user[id] / 0000)
    else if (/^user\d+$/.test(username.value) && password.value === '0000') {
      const extractedId = username.value.replace('user', '');
      localStorage.setItem('userId', extractedId); 
      localStorage.setItem('role', 'USER');
      window.dispatchEvent(new Event('auth-changed'));
      
      // ÇÖZÜM: Yönlendirmeyi 50 milisaniye geciktirerek çakışmayı önlüyoruz
      setTimeout(() => {
        // DİKKAT: Eğer router dosyasında path farklıysa burayı düzelt! (Örn: '/user-profile')
        router.push('/user');
      }, 50);
    } 

    else {
      errorMessage.value = 'Hatalı kullanıcı adı veya şifre!';
    }
    isLoading.value = false;
  }, 1000);
};
</script>

<style scoped>
/* Arka Plan ve Modern Düzen */
.login-wrapper {
  position: relative;
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #f4f7fa;
  overflow: hidden;
  font-family: 'Inter', sans-serif;
}

/* Arkadaki Süsleme Şekilleri */
.bg-shape {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  z-index: 0;
  opacity: 0.6;
}
.shape-1 {
  width: 500px;
  height: 500px;
  background: #2855AC;
  top: -150px;
  right: -100px;
  animation: float 8s ease-in-out infinite;
}
.shape-2 {
  width: 400px;
  height: 400px;
  background: #FFCC00;
  bottom: -100px;
  left: -150px;
  animation: float 10s ease-in-out infinite reverse;
}

/* Modern Cam/Gölge Kartı */
.login-card {
  position: relative;
  z-index: 1;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(20px);
  width: 100%;
  max-width: 420px;
  padding: 50px 40px;
  border-radius: 24px;
  box-shadow: 0 25px 50px -12px rgba(40, 85, 172, 0.15), 
              0 0 0 1px rgba(255,255,255,0.5) inset;
  text-align: center;
  animation: slideUp 0.6s cubic-bezier(0.16, 1, 0.3, 1);
}

/* Logo ve Marka */
.brand-section { margin-bottom: 40px; }
.logo-circle {
  width: 80px;
  height: 80px;
  margin: 0 auto 15px;
  animation: popIn 0.8s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}
.logo-svg { width: 100%; height: 100%; filter: drop-shadow(0 4px 6px rgba(255, 204, 0, 0.3)); }
.brand-name { color: #1a202c; font-size: 28px; font-weight: 800; margin: 0 0 5px 0; letter-spacing: -0.5px; }
.brand-subtitle { color: #718096; font-size: 14px; margin: 0; font-weight: 500; text-transform: uppercase; letter-spacing: 2px; }

/* Hata Mesajı */
.error-badge {
  background: #fff5f5;
  color: #c53030;
  padding: 12px;
  border-radius: 10px;
  font-size: 13px;
  font-weight: 600;
  margin-bottom: 20px;
  border: 1px solid #fed7d7;
}

/* Form Elemanları */
.login-form { display: flex; flex-direction: column; gap: 20px; }

.input-group {
  position: relative;
  display: flex;
  align-items: center;
}

.input-icon {
  position: absolute;
  left: 16px;
  font-size: 18px;
  color: #a0aec0;
  pointer-events: none;
}

.custom-input {
  width: 100%;
  padding: 16px 16px 16px 45px;
  border: 2px solid #e2e8f0;
  border-radius: 14px;
  font-size: 15px;
  color: #2d3748;
  background-color: #f8fafc;
  transition: all 0.3s ease;
  box-sizing: border-box;
}

.custom-input:focus {
  outline: none;
  border-color: #2855AC;
  background-color: #ffffff;
  box-shadow: 0 0 0 4px rgba(40, 85, 172, 0.1);
}

.custom-input::placeholder { color: #a0aec0; }

/* Modern Buton */
.btn-login {
  background: linear-gradient(135deg, #2855AC, #1e4082);
  color: white;
  border: none;
  padding: 16px;
  border-radius: 14px;
  font-size: 16px;
  font-weight: 700;
  cursor: pointer;
  transition: all 0.3s ease;
  margin-top: 10px;
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 54px;
  box-shadow: 0 10px 20px -5px rgba(40, 85, 172, 0.4);
}

.btn-login:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 15px 25px -5px rgba(40, 85, 172, 0.5);
}

.btn-login:disabled {
  background: #cbd5e1;
  box-shadow: none;
  cursor: not-allowed;
}

/* Yükleme Animasyonu (Spinner) */
.loader {
  width: 22px;
  height: 22px;
  border: 3px solid rgba(255,255,255,0.3);
  border-radius: 50%;
  border-top-color: #fff;
  animation: spin 1s ease-in-out infinite;
}

.login-footer { margin-top: 30px; color: #a0aec0; font-size: 12px; }

/* Animasyonlar */
@keyframes float {
  0% { transform: translate(0, 0) scale(1); }
  50% { transform: translate(30px, 20px) scale(1.05); }
  100% { transform: translate(0, 0) scale(1); }
}
@keyframes slideUp {
  from { opacity: 0; transform: translateY(40px); }
  to { opacity: 1; transform: translateY(0); }
}
@keyframes popIn {
  0% { opacity: 0; transform: scale(0.5); }
  100% { opacity: 1; transform: scale(1); }
}
@keyframes spin { to { transform: rotate(360deg); } }
.fade-enter-active, .fade-leave-active { transition: opacity 0.3s; }
.fade-enter-from, .fade-leave-to { opacity: 0; }
</style>