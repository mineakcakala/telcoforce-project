<template>
  <div class="app-layout">
    <Header />
    
    <main class="main-body">
      <RouterView />
    </main>
    
    <Footer />
  </div>
</template>

<script setup>
import { RouterView } from 'vue-router'
// Yeni bileşenleri içeri aktarıyoruz
import Header from './components/Header.vue'
import Footer from './components/Footer.vue'
// Stil rehberini içeri aktarıyoruz
import './assets/main.css'
</script>

<style>
/* Footer'ı aşağıda tutmak için layout ayarı */
.app-layout {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
}
.main-body {
  flex: 1; /* Body alanı mevcut boşluğu doldurur */
}
</style>