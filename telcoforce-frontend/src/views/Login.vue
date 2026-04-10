<template>
  <div class="login-wrapper">
    <div class="login-container">
      
      <div class="logo-area">
        <svg class="login-logo-svg" viewBox="0 0 100 100" xmlns="http://www.w3.org/2000/svg">
          <defs>
            <linearGradient id="login-yellow-grad" x1="0%" y1="0%" x2="100%" y2="100%">
              <stop offset="0%" stop-color="#FFE000" />
              <stop offset="100%" stop-color="#FFA000" />
            </linearGradient>
          </defs>
          <circle cx="50" cy="50" r="45" fill="url(#login-yellow-grad)" />
          <path d="M 15 50 Q 50 10 85 50" stroke="#FFFFFF" stroke-width="8" stroke-linecap="round" fill="none" opacity="0.9"/>
          <path d="M 25 70 Q 50 40 75 70" stroke="#FFFFFF" stroke-width="6" stroke-linecap="round" fill="none" opacity="0.7"/>
          <circle cx="85" cy="50" r="6" fill="#2855AC" />
        </svg>
        
        <h2>TelcoForce <small>Yönetim Paneli</small></h2>
      </div>
      
      <form @submit.prevent="girisYap">
        <div class="form-group">
          <label>Kullanıcı Adı:</label>
          <input v-model="username" type="text" placeholder="admin veya user19" required :disabled="isLoggedIn" />
        </div>
        
        <div class="form-group">
          <label>Şifre:</label>
          <input v-model="password" type="password" placeholder="1234" required :disabled="isLoggedIn" />
        </div>
        
        <button 
          type="submit" 
          :class="{'btn-success': isLoggedIn, 'btn-primary': !isLoggedIn}"
          class="login-button"
          :disabled="isLoggedIn"
        >
          <span v-if="!isLoggedIn">Sisteme Giriş Yap</span>
          <span v-else>
            ✅ Hoş geldin, {{ loggedInUser }}
          </span>
        </button>
      </form>

      <p v-if="hataMesaji" class="error-msg">{{ hataMesaji }}</p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const username = ref('')
const password = ref('')
const hataMesaji = ref('')

const isLoggedIn = ref(false)
const loggedInUser = ref('')

const girisYap = () => {
  const kAdi = username.value.toLowerCase().trim()
  hataMesaji.value = ""

  // 1. Durum: Admin Girişi
  if (kAdi === 'admin') {
    localStorage.setItem('token', 'admin-token')
    isLoggedIn.value = true
    loggedInUser.value = "Yönetici"
    
    setTimeout(() => {
      router.push('/admin') 
    }, 1200)
  } 
  // 2. Durum: Müşteri Girişi (user19, user6 vb.)
  else if (kAdi.startsWith('user')) {
    const extractId = kAdi.replace('user', '')
    
    if (extractId && !isNaN(extractId)) {
      localStorage.setItem('token', 'user-token')
      localStorage.setItem('userId', extractId)
      
      isLoggedIn.value = true
      loggedInUser.value = `Abone #${extractId}`
      
      setTimeout(() => {
        router.push('/user')
      }, 1200)
    } else {
      hataMesaji.value = "Lütfen geçerli bir ID girin (Örn: user19)"
    }
  } 
  else {
    hataMesaji.value = "Geçersiz kullanıcı! (admin veya user[ID] yazınız)"
  }
}
</script>

<style scoped>
/* Sayfayı ortalamak için genel sarıcı */
.login-wrapper {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 150px); /* Header ve Footer payı bırakıldı */
  background-color: #f4f7fa;
  width: 100%;
}

.login-container {
  width: 100%;
  max-width: 400px;
  padding: 40px;
  background: white;
  border-radius: 15px;
  text-align: center;
  font-family: 'Inter', sans-serif;
  box-shadow: 0 10px 25px rgba(0,0,0,0.06);
}

.logo-area { margin-bottom: 25px; }

/* YENİ EKLENEN LOGO STİLİ */
.login-logo-svg {
  width: 55px; /* Karta uyumlu boyut */
  height: 55px;
  margin-bottom: 12px;
  display: inline-block;
  filter: drop-shadow(0px 4px 6px rgba(0,0,0,0.1)); /* Hafif gölge */
}

h2 { color: #2d3748; margin: 0; font-size: 24px; font-weight: 800; }
h2 small { display: block; font-size: 14px; color: #a0aec0; font-weight: 500; margin-top: 5px;}

.form-group { margin-bottom: 20px; text-align: left; }
label { font-size: 14px; font-weight: 600; color: #4a5568; }
input {
  width: 100%;
  padding: 12px;
  margin-top: 8px;
  box-sizing: border-box;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  transition: 0.3s;
  font-family: 'Inter', sans-serif;
}
input:focus { border-color: #2855AC; outline: none; box-shadow: 0 0 0 3px rgba(40, 85, 172, 0.1); }

.login-button {
  width: 100%;
  padding: 14px;
  color: white;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  font-size: 16px;
  font-weight: bold;
  transition: all 0.4s ease;
  margin-top: 10px;
}
.btn-primary { background-color: #2855AC; }
.btn-primary:hover { background-color: #1e4285; transform: translateY(-1px); }

.btn-success { background-color: #48bb78 !important; transform: scale(1.02); }

.error-msg { color: #e53e3e; margin-top: 15px; font-size: 14px; font-weight: bold; }
</style>