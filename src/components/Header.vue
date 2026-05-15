<template>
  <header class="turkcell-blue-header">
    
    <div class="top-bar">
      <div class="container top-container">
        <div class="top-left">
          <router-link to="/" class="active">Bireysel</router-link>
          <span class="divider">|</span>
          <router-link to="/">Kurumsal</router-link>
        </div>
        <div class="top-right">
          <a href="#">telcoforce.net</a>
        </div>
      </div>
    </div>

    <div class="main-bar">
      <div class="container main-container">
        
        <div class="main-left">
          <router-link to="/" class="logo">
            <svg class="header-logo-svg" viewBox="0 0 100 100" xmlns="http://www.w3.org/2000/svg">
              <defs>
                <linearGradient id="header-yellow-grad" x1="0%" y1="0%" x2="100%" y2="100%">
                  <stop offset="0%" stop-color="#FFE000" />
                  <stop offset="100%" stop-color="#FFA000" />
                </linearGradient>
              </defs>
              <circle cx="50" cy="50" r="45" fill="url(#header-yellow-grad)" />
              <path d="M 15 50 Q 50 10 85 50" stroke="#FFFFFF" stroke-width="8" stroke-linecap="round" fill="none" opacity="0.9"/>
              <path d="M 25 70 Q 50 40 75 70" stroke="#FFFFFF" stroke-width="6" stroke-linecap="round" fill="none" opacity="0.7"/>
              <circle cx="85" cy="50" r="6" fill="#2855AC" />
            </svg>
            <span class="logo-text">TelcoForce</span>
          </router-link>
          
          <nav class="main-nav">
            <a href="#">Pasaj</a>
            <a href="#">Paketler</a>
            <a href="#">Dijital Servisler ve Uygulamalar</a>
            <a href="#">Ev İnterneti ve TV+</a>
            <a href="#">Kampanyalar</a>
          </nav>
        </div>

        <div class="main-right">
          <div class="nav-item">
            <span>Hızlı İşlemler</span>
            <span class="chevron">˅</span>
          </div>
          
          <a href="#" class="icon-link">🔍</a>
          
          <a href="#" class="icon-link cart-link">
            🛒
            <span class="cart-badge">0</span>
          </a>
          
          <router-link :to="targetRoute" class="login-btn">
            {{ buttonText }}
          </router-link>
        </div>
        
      </div>
    </div>
    
  </header>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const isLoggedIn = ref(false)
const buttonText = ref('Giriş Yap')
const targetRoute = ref('/login')

const checkLoginStatus = () => {
  // Artık token'a değil, kaydettiğimiz 'role' ve 'userId' değerlerine bakıyoruz
  const role = localStorage.getItem('role')
  const userId = localStorage.getItem('userId')
  const userName = localStorage.getItem('userName')
  
  // 1. Durum: Admin Girişi Yaptıysa
  if (role === 'ADMIN') {
    isLoggedIn.value = true
    buttonText.value = '👑 Yönetici'
    targetRoute.value = '/admin'
  } 
  // 2. Durum: Normal Abone Girişi Yaptıysa
  else if (role === 'USER' || userId) {
    isLoggedIn.value = true
    buttonText.value = userName ? `👤 ${userName}` : `👤 Abone #${userId}`
    targetRoute.value = '/user'
  } 
  // 3. Durum: Giriş Yapılmadıysa
  else {
    isLoggedIn.value = false
    buttonText.value = 'Giriş Yap'
    targetRoute.value = '/login'
  }
}

watch(() => route.path, () => {
  checkLoginStatus()
}, { immediate: true })

window.addEventListener('auth-changed', () => {
  checkLoginStatus()
})

onMounted(() => {
  checkLoginStatus()
})
</script>

<style scoped>
.turkcell-blue-header {
  width: 100%;
  font-family: 'Inter', sans-serif;
}

.container {
  max-width: 1350px;
  margin: 0 auto;
  padding: 0 20px;
}

/* 1. ÜST İNCE BAR */
.top-bar {
  background-color: #204184;
  height: 35px;
  display: flex;
  align-items: center;
}
.top-container {
  width: 100%;
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 13px;
}
.top-left a { color: #8da4d0; text-decoration: none; font-weight: 500; }
.top-left a.active { color: #FFFFFF; font-weight: 700; }
.top-left .divider { color: #4b6baf; margin: 0 10px; }
.top-right a { color: #FFFFFF; text-decoration: none; font-weight: 600; }

/* 2. ANA BAR */
.main-bar {
  background-color: #2855AC;
  height: 75px;
  display: flex;
  align-items: center;
}
.main-container {
  width: 100%;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

/* SOL KISIM */
.main-left {
  display: flex;
  align-items: center;
  gap: 40px; 
}
.logo {
  display: flex;
  align-items: center;
  gap: 10px;
  text-decoration: none;
}
.header-logo-svg {
  width: 38px; 
  height: 38px;
}
.logo-text {
  font-size: 24px;
  font-weight: 800;
  color: #FFFFFF;
  letter-spacing: -0.5px; 
}

/* ANA MENÜ */
.main-nav {
  display: flex;
  align-items: center;
  gap: 24px; 
}
.main-nav a {
  color: #FFFFFF;
  text-decoration: none;
  font-size: 14px; 
  font-weight: 600;
  letter-spacing: 0.3px;
  transition: opacity 0.2s;
}
.main-nav a:hover { opacity: 0.8; }

/* SAĞ KISIM */
.main-right {
  display: flex;
  align-items: center;
  gap: 25px; 
  color: #FFFFFF;
}

.nav-item {
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 6px;
}
.chevron { font-size: 11px; margin-top: 2px; }

.icon-link {
  color: #FFFFFF;
  text-decoration: none;
  font-size: 18px;
  position: relative;
  display: flex;
  align-items: center;
}

.cart-link { display: flex; align-items: center; }
.cart-badge {
  position: absolute;
  top: -6px;
  right: -8px;
  background-color: #FFCC00;
  color: #000;
  font-size: 10px;
  font-weight: 700;
  width: 16px;
  height: 16px;
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.login-btn {
  background-color: #FFCC00;
  color: #111111;
  text-decoration: none;
  font-weight: 700;
  font-size: 14px;
  padding: 10px 24px;
  border-radius: 25px;
  transition: background-color 0.2s;
  min-width: 120px;
  text-align: center;
  white-space: nowrap;
}
.login-btn:hover { background-color: #e6b800; }
</style>