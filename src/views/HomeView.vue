<template>
  <div class="home-wrapper">
    
    <div class="aurora-container">
      <div class="glow glow-blue"></div>
      <div class="glow glow-yellow"></div>
      <div class="glow glow-cyan"></div>
    </div>

    <div class="home-container">
      
      <main class="hero-section">
        <div class="hero-content">
          <div class="badge-pill">
            <span class="icon">🚀</span> Yeni Nesil 5G+ Altyapısı Aktif
          </div>
          
          <h1 class="hero-title">
            Telekomünikasyonda <br />
            <span class="gradient-text">Yeni Güç Sizinle.</span>
          </h1>
          
          <p class="hero-subtitle">
            Geleceğin bağlantısını deneyimleyin. Hız, güven ve teknoloji TelcoForce altyapısında birleşiyor. Bireysel ve kurumsal çözümlerimizle sınırları kaldırın.
          </p>

          <div class="hero-buttons">
            <button class="btn-primary">
              Paketleri İncele <span class="arrow">→</span>
            </button>
            <button class="btn-secondary">
              Altyapı Sorgula
            </button>
          </div>
        </div>
        
        <div class="hero-visual">
          <div class="spatial-card network-card">
            <div class="card-dots">
              <span class="dot red"></span><span class="dot yellow"></span><span class="dot green"></span>
            </div>
            <div class="network-mockup">
              <div class="connection-line l1"></div>
              <div class="connection-line l2"></div>
              <div class="connection-line l3"></div>
              <div class="pulse-node">
                <span class="node-inner">5G</span>
              </div>
              <p class="mockup-label">Altyapı Durumu: Harika</p>
            </div>
          </div>
        </div>
      </main>

      <section class="stats-section">
        <div class="spatial-card stats-card">
          <div class="stat-item">
            <strong>10M+</strong>
            <span>Mutlu Abone</span>
          </div>
          <div class="divider"></div>
          <div class="stat-item">
            <strong>1000 Mbps</strong>
            <span>Fiber Hızı</span>
          </div>
          <div class="divider"></div>
          <div class="stat-item">
            <strong>%99.9</strong>
            <span>Kesintisiz Bağlantı</span>
          </div>
        </div>
      </section>

    </div> </div>
</template>

<script setup>
// Yönlendirmeler template içinde halledildi.
</script>

<style scoped>
/* GENEL VE ARKA PLAN (Aura Effect) */
.home-wrapper {
  background-color: #0f172a; /* Derin Gece Mavisi */
  color: white;
  font-family: 'Inter', sans-serif;
  height: 100%; /* App.vue'nin flex yapısına tam oturur */
  position: relative;
  overflow: hidden; /* Taşmaları engeller */
}

/* AURORA KAFESİ VE ORGANİK IŞIKLAR */
.aurora-container {
  position: absolute;
  top: 0; left: 0; right: 0; bottom: 0;
  z-index: 0;
  pointer-events: none; /* Metin seçimini engellemez */
  filter: blur(120px); /* Işıkları yumuşatır */
  opacity: 0.6;
}

.glow {
  position: absolute;
  border-radius: 50%;
  animation: auraFloat 15s ease-in-out infinite alternate;
}
.glow-blue { width: 800px; height: 800px; background: #2855AC; top: -300px; left: -300px; }
.glow-yellow { width: 600px; height: 600px; background: #FFCC00; bottom: -200px; right: -200px; animation-delay: -7s; opacity: 0.3; }
.glow-cyan { width: 500px; height: 500px; background: #06b6d4; top: 40%; left: 50%; transform: translate(-50%, -50%); opacity: 0.2; animation-delay: -11s; }

/* ORANTILI ANA KONTEYNER (Nizamın Merkezi) */
.home-container {
  max-width: 1300px; /* image_6.png'deki nizamı koruyan nizami genişlik */
  margin: 0 auto;
  padding: 0 40px;
  position: relative;
  z-index: 1;
}

/* HERO BÖLÜMÜ NİZAMI (Çift Scroll Kökten Çözüldü) */
.hero-section {
  display: flex; align-items: center; justify-content: space-between;
  padding: 80px 0 60px; /* Üstten ve alttan nizami boşluk */
  min-height: auto; /* 100vh iptal edildi! */
  box-sizing: border-box;
}

/* HERO İÇERİK (Metinler) */
.hero-content { max-width: 700px; animation: slideUp 0.8s cubic-bezier(0.16, 1, 0.3, 1) forwards; }

.badge-pill {
  display: inline-flex; align-items: center; gap: 8px;
  padding: 8px 16px; background: rgba(255, 204, 0, 0.1);
  border: 1px solid rgba(255, 204, 0, 0.2); color: #FFCC00; border-radius: 50px;
  font-size: 13px; font-weight: 700; margin-bottom: 25px;
  backdrop-filter: blur(10px);
}

/* DEVASE VE PREMIUM BAŞLIK (Tipografi Şovu) */
.hero-title { font-size: 5rem; font-weight: 800; line-height: 1; margin: 0 0 25px 0; letter-spacing: -2px; }
.gradient-text {
  background: linear-gradient(to right, #FFCC00, #4ade80, #06b6d4);
  -webkit-background-clip: text; -webkit-text-fill-color: transparent;
  filter: drop-shadow(0 0 5px rgba(255, 204, 0, 0.3));
}

.hero-subtitle { font-size: 1.25rem; color: #94a3b8; line-height: 1.6; margin-bottom: 45px; max-width: 600px; font-weight: 500; }

.hero-buttons { display: flex; gap: 20px; margin-bottom: 40px; }
.btn-primary {
  background: #FFCC00; color: #111; border: none; padding: 18px 36px; border-radius: 14px;
  font-size: 16px; font-weight: 800; cursor: pointer; transition: 0.3s;
  display: flex; align-items: center; gap: 10px;
  box-shadow: 0 4px 15px rgba(255, 204, 0, 0.3);
}
.btn-primary:hover { box-shadow: 0 10px 30px rgba(255, 204, 0, 0.4); transform: translateY(-3px); }
.btn-primary .arrow { transition: 0.3s; }
.btn-primary:hover .arrow { transform: translateX(5px); }

.btn-secondary {
  background: rgba(255, 255, 255, 0.03); color: white; border: 1px solid rgba(255, 255, 255, 0.15);
  padding: 18px 36px; border-radius: 14px; font-size: 16px; font-weight: 700; cursor: pointer;
  backdrop-filter: blur(10px); transition: 0.3s;
}
.btn-secondary:hover { background: rgba(255, 255, 255, 0.08); border-color: rgba(255, 255, 255, 0.3); }

/* UZAMSAL GÖRSEL (Nizami Kart ve Soyut Ağ) */
.hero-visual { flex: 1; display: flex; justify-content: flex-end; padding-left: 50px; animation: fadeIn 1.2s ease forwards; }

.spatial-card {
  width: 100%; max-width: 480px; height: 380px;
  background: rgba(255, 255, 255, 0.03);
  border: 1px solid rgba(255, 255, 255, 0.1); border-radius: 28px; backdrop-filter: blur(25px);
  box-shadow: 0 30px 60px rgba(0,0,0,0.4), 0 0 0 1px rgba(255,255,255,0.05) inset;
  padding: 25px;
  transform: perspective(1200px) rotateY(-18deg) rotateX(6deg); /* Daha uzamsal açı */
  transition: transform 0.5s cubic-bezier(0.16, 1, 0.3, 1);
  box-sizing: border-box;
  overflow: hidden; /* İçerideki çizgileri keser */
}
.spatial-card:hover { transform: perspective(1200px) rotateY(-5deg) rotateX(2deg) translateY(-15px); }

.card-dots { display: flex; gap: 8px; margin-bottom: 25px; }
.dot { width: 12px; height: 12px; border-radius: 50%; }
.dot.red { background: #ef4444; } .dot.yellow { background: #eab308; } .dot.green { background: #22c55e; }

/* Soyut Ağ Mockup */
.network-mockup { position: relative; height: 250px; }
.connection-line { position: absolute; background: rgba(255,255,255,0.05); border-radius: 2px; }
.l1 { width: 80%; height: 4px; top: 20%; left: 10%; transform: rotate(10deg); }
.l2 { width: 60%; height: 4px; top: 50%; left: 30%; transform: rotate(-15deg); }
.l3 { width: 90%; height: 4px; bottom: 30%; left: 5%; }
.mockup-label { position: absolute; bottom: 0; left: 0; margin: 0; color: #a0aec0; font-size: 13px; font-weight: 500;}

.pulse-node {
  position: absolute; right: 30px; top: 10px; width: 90px; height: 90px;
  background: rgba(40, 85, 172, 0.4); border-radius: 50%;
  display: flex; align-items: center; justify-content: center;
  border: 2px solid #FFCC00; animation: pulseNode 2s infinite;
  box-shadow: 0 0 15px rgba(255, 204, 0, 0.4);
}
.node-inner { color: #FFCC00; font-weight: 800; font-size: 22px; }

/* İSTATİSTİKLER NİZAMI (Lüks Yüzer Kart) */
.stats-section {
  padding: 40px 0 100px 0; /* Sayfanın sonu ve Footer arası boşluk */
  display: flex; justify-content: center;
}
.stats-card {
  display: flex; align-items: center; gap: 30px;
  max-width: 900px; width: 100%; height: auto;
  transform: none; /* Hero'daki gibi açılı değil, düz */
  padding: 40px 50px;
  border-radius: 20px;
}
.stats-card:hover { transform: translateY(-8px); box-shadow: 0 20px 40px rgba(0,0,0,0.5); }
.stat-item { display: flex; flex-direction: column; text-align: center; flex: 1;}
.stat-item strong { font-size: 32px; color: white; font-weight: 800; }
.stat-item span { font-size: 13px; color: #94a3b8; text-transform: uppercase; letter-spacing: 1.5px; margin-top: 8px; font-weight: 600;}
.divider { width: 1px; height: 60px; background: rgba(255,255,255,0.1); }

/* KEYFRAMES VE ANIMASYONLAR */
@keyframes auraFloat {
  0% { transform: translate(0, 0) rotate(0deg) scale(1); }
  33% { transform: translate(100px, 50px) rotate(5deg) scale(1.05); }
  66% { transform: translate(-50px, 100px) rotate(-5deg) scale(0.95); }
  100% { transform: translate(0, 0) rotate(0deg) scale(1); }
}
@keyframes slideUp { from { opacity: 0; transform: translateY(60px); } to { opacity: 1; transform: translateY(0); } }
@keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
@keyframes pulseNode { 0% { box-shadow: 0 0 0 0 rgba(255, 204, 0, 0.4); } 70% { box-shadow: 0 0 0 25px rgba(255, 204, 0, 0); } 100% { box-shadow: 0 0 0 0 rgba(255, 204, 0, 0); } }
</style>