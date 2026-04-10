<template>
  <div class="home-wrapper">
    <div class="bg-shape shape-1"></div>
    <div class="bg-shape shape-2"></div>

    <section class="hero-section">
      <div class="hero-card">
        
        <div class="brand-area">
          <div class="logo-svg">
            <svg viewBox="0 0 100 100" xmlns="http://www.w3.org/2000/svg">
              <defs>
                <linearGradient id="yellow-grad" x1="0%" y1="0%" x2="100%" y2="100%">
                  <stop offset="0%" stop-color="#FFE000" />
                  <stop offset="100%" stop-color="#FFA000" />
                </linearGradient>
                <filter id="shadow" x="-20%" y="-20%" width="140%" height="140%">
                  <feDropShadow dx="2" dy="4" stdDeviation="4" flood-opacity="0.3" />
                </filter>
              </defs>
              <circle cx="50" cy="50" r="45" fill="url(#yellow-grad)" filter="url(#shadow)" />
              <path d="M 15 50 Q 50 10 85 50" stroke="#FFFFFF" stroke-width="8" stroke-linecap="round" fill="none" opacity="0.9"/>
              <path d="M 25 70 Q 50 40 75 70" stroke="#FFFFFF" stroke-width="6" stroke-linecap="round" fill="none" opacity="0.7"/>
              <circle cx="85" cy="50" r="6" fill="#2855AC" />
            </svg>
          </div>
          <h1 class="brand-title">TELCO<span class="force-text">FORCE</span></h1>
        </div>

        <h2 class="slogan">Telekomünikasyonda Yeni Güç</h2>
        <p class="description">
          Geleceğin bağlantısını deneyimleyin. Hız, güven ve teknoloji TelcoForce altyapısında birleşiyor. 
          Bireysel ve kurumsal çözümlerimizle her an yanınızdayız.
        </p>

        <div class="action-buttons">
          <button class="btn-primary">Paketleri İncele</button>
        </div>

      </div>
    </section>
  </div>
</template>

<script setup>
// Ana sayfa için özel bir JS mantığına şimdilik gerek yok
</script>

<style scoped>
/* --- ANA SAYFA GENEL YAPI --- */
.home-wrapper {
  min-height: calc(100vh - 110px);
  display: flex;
  justify-content: center;
  align-items: center;
  position: relative;
  overflow: hidden;
  background-color: #f4f7fa;
  font-family: 'Inter', sans-serif;
  width: 100%;
}

/* Arka Plan Dekoratif Şekilleri */
.bg-shape {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  z-index: 0;
}
.shape-1 {
  width: 500px;
  height: 500px;
  background-color: rgba(40, 85, 172, 0.15); /* Turkcell Mavisi saydam */
  top: -100px;
  left: -100px;
}
.shape-2 {
  width: 400px;
  height: 400px;
  background-color: rgba(255, 204, 0, 0.15); /* Turkcell Sarısı saydam */
  bottom: -50px;
  right: -50px;
}

/* --- YENİ EKLENEN KISIM: KENAR BOŞLUKLARI VE MAVİ GÖLGE --- */
.hero-section {
  z-index: 1;
  width: 90%; /* Kenarlardan tatlı bir boşluk bırakır */
  max-width: 1200px; /* Çok dev ekranlarda sonsuza uzamasını engeller */
  margin: 0 auto; /* Tam ortaya hizalar */
}

.hero-card {
  background: rgba(255, 255, 255, 0.85);
  backdrop-filter: blur(15px);
  
  /* Mavi Kenarlık ve Gölgeler Burada */
  border: 2px solid rgba(40, 85, 172, 0.4); /* Şık mavi bir dış çizgi */
  border-radius: 28px; /* Köşeleri tekrar yumuşattık */
  
  /* Çift gölge efekti: Hem aşağı derinlik, hem etrafa mavi aura/parlama */
  box-shadow: 0 20px 40px rgba(40, 85, 172, 0.15), 
              0 0 25px rgba(40, 85, 172, 0.2); 
              
  padding: 80px 40px; 
  text-align: center;
  width: 100%;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

/* Hafif üzerine gelince havaya kalkma efekti (İsteğe bağlı şov) */
.hero-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 25px 50px rgba(40, 85, 172, 0.2), 
              0 0 35px rgba(40, 85, 172, 0.3); 
}

/* --- LOGO VE BAŞLIK --- */
.brand-area {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 15px;
  margin-bottom: 25px;
}
.logo-svg {
  width: 70px;
  height: 70px;
}
.brand-title {
  font-size: 46px;
  font-weight: 800;
  color: #2855AC; /* Ana Mavi */
  margin: 0;
  letter-spacing: -1px;
}
.force-text {
  color: #1a202c; /* Koyu Gri/Siyah */
}

/* --- METİNLER --- */
.slogan {
  font-size: 28px;
  color: #2d3748;
  font-weight: 700;
  margin-bottom: 15px;
}
.description {
  font-size: 16px;
  color: #4a5568;
  line-height: 1.6;
  max-width: 650px;
  margin: 0 auto 40px auto;
}

/* --- BUTONLAR --- */
.action-buttons {
  display: flex;
  justify-content: center;
}

.btn-primary {
  padding: 14px 36px;
  font-size: 16px;
  font-weight: 700;
  border-radius: 30px;
  cursor: pointer;
  transition: all 0.3s ease;
  display: inline-block;
  background-color: #FFCC00;
  color: #111111;
  border: none;
  box-shadow: 0 4px 15px rgba(255, 204, 0, 0.4);
}
.btn-primary:hover {
  background-color: #e6b800;
  transform: translateY(-2px);
}

/* --- MOBİL UYUM --- */
@media (max-width: 768px) {
  .hero-section { width: 95%; }
  .hero-card { padding: 50px 20px; }
  .brand-title { font-size: 36px; }
  .slogan { font-size: 22px; }
  .btn-primary { width: 100%; max-width: 300px; }
}
</style>