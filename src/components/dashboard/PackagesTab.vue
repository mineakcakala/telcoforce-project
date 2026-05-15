<template>
  <div class="modern-packages-view">
    <div class="packages-header">
      <h2 class="page-title">Paketlerim</h2>
      <p class="subtitle">Hattınıza tanımlı ekstra avantajlar ve içerikler</p>
    </div>
    
    <div class="active-packages-container">
      <h3 class="section-heading">✨ Aktif Ek Paketleriniz</h3>
      
      <div v-if="aggregatedPackages.length > 0" class="package-cards-grid">
        <div v-for="(paketItem, index) in aggregatedPackages" :key="index" class="premium-package-card" :style="{ animationDelay: `${index * 0.15}s` }">
          
          <div v-if="paketItem.count > 1" class="badge-counter">x{{ paketItem.count }}</div>
          
          <div class="card-glow"></div>
          <div class="pkg-header">
            <div class="icon-wrapper">
              <span class="pkg-icon">{{ packageDetailsMapping[paketItem.name]?.icon || '📦' }}</span>
            </div>
            <h4 class="pkg-title">{{ paketItem.name }} <span class="fw-light">Paketi</span></h4>
          </div>
          <div class="pkg-body">
            <p class="pkg-desc">{{ packageDetailsMapping[paketItem.name]?.content || 'Detay bulunamadı.' }}</p>
          </div>
          <div class="pkg-footer">
            <div class="status-badge pulse-animation">
              <svg class="check-svg" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="3" stroke-linecap="round" stroke-linejoin="round"><polyline points="20 6 9 17 4 12"></polyline></svg>
              Aktif <span v-if="paketItem.count > 1" style="margin-left:4px; opacity:0.8;">({{ paketItem.count }} Adet)</span>
            </div>
          </div>
        </div>
      </div>
      
      <div v-else class="empty-state-modern">
        <div class="empty-icon-wrapper"><span class="empty-icon">📂</span></div>
        <h4>Henüz bir paketiniz yok</h4>
        <p>İhtiyacınıza uygun ek paketleri inceleyebilirsiniz.</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue';

// 1. ANA DOSYADAN GELECEK VERİYİ (PROPS) TANIMLIYORUZ
const props = defineProps({
  addonsList: {
    type: Array,
    default: () => []
  }
});

// 2. İÇERİK HARİTALAMASI
const packageDetailsMapping = {
    'SPOTIFY': { icon: '🎧', content: 'Sınırsız Dinleme & İndirme' },
    'SOCIAL':  { icon: '📱', content: '5 GB Sosyal Medya Verisi (Instagram, Facebook, X)' },
    'GAMER':   { icon: '🎮', content: 'Sınırsız Oyun İçi Veri & +10 GB Genel Veri' },
    'ROAMING': { icon: '✈️', content: 'Uluslararası Aramalar ve Günde 100MB Veri' }
};

// 3. GRUPLAMA ZEKASI (Sayacı çalıştıran kısım)
const aggregatedPackages = computed(() => {
  if (!props.addonsList || props.addonsList.length === 0) return [];
  const counts = {};
  props.addonsList.forEach(paket => {
    counts[paket] = (counts[paket] || 0) + 1;
  });
  return Object.keys(counts).map(key => ({ name: key, count: counts[key] }));
});
</script>

<style scoped>
/* =================== 🚀 PAKETLERİM MODERN CSS 🚀 =================== */
.modern-packages-view { padding: 10px; animation: fadeIn 0.4s ease-out; }
.packages-header { margin-bottom: 30px; }
.subtitle { color: #6c757d; font-size: 0.95rem; margin-top: -5px; }
.section-heading { font-size: 1.2rem; color: #2c3e50; margin-bottom: 20px; border-bottom: 2px solid #edf2f7; padding-bottom: 10px; }
.package-cards-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 25px; }
.premium-package-card { background: #ffffff; border-radius: 16px; padding: 24px; box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05); border: 1px solid #f1f5f9; position: relative; overflow: hidden; display: flex; flex-direction: column; transition: all 0.3s cubic-bezier(0.25, 0.8, 0.25, 1); opacity: 0; animation: slideUpFade 0.6s cubic-bezier(0.16, 1, 0.3, 1) forwards; }
.premium-package-card:hover { transform: translateY(-8px); box-shadow: 0 15px 30px rgba(0, 0, 0, 0.1); border-color: #cbd5e1; }
.pkg-header { display: flex; align-items: center; gap: 15px; margin-bottom: 15px; }
.icon-wrapper { background: #f8fafc; width: 48px; height: 48px; border-radius: 12px; display: flex; align-items: center; justify-content: center; font-size: 1.5rem; }
.pkg-title { font-size: 1.15rem; color: #1e293b; margin: 0; font-weight: 700; }
.fw-light { font-weight: 400; color: #64748b; }
.pkg-body { flex-grow: 1; margin-bottom: 20px; }
.pkg-desc { color: #475569; font-size: 0.95rem; line-height: 1.5; margin: 0; }
.pkg-footer { border-top: 1px dashed #e2e8f0; padding-top: 15px; display: flex; align-items: center; justify-content: space-between; }
.status-badge { display: inline-flex; align-items: center; gap: 6px; background: #ecfdf5; color: #059669; padding: 6px 12px; border-radius: 20px; font-size: 0.85rem; font-weight: 600; }
.check-svg { width: 14px; height: 14px; }
.pulse-animation { animation: pulse-green 2s infinite; }
.empty-state-modern { text-align: center; padding: 50px 20px; background: #f8fafc; border-radius: 16px; border: 2px dashed #cbd5e1; }
.empty-icon { font-size: 3rem; opacity: 0.5; }
.badge-counter { position: absolute; top: 15px; right: 15px; background: linear-gradient(135deg, #6366f1, #4f46e5); color: white; font-weight: bold; font-size: 0.9rem; padding: 4px 10px; border-radius: 20px; box-shadow: 0 4px 10px rgba(79, 70, 229, 0.3); z-index: 2; animation: popIn 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275) forwards; }

@keyframes slideUpFade { from { opacity: 0; transform: translateY(30px); } to { opacity: 1; transform: translateY(0); } }
@keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
@keyframes pulse-green { 0% { box-shadow: 0 0 0 0 rgba(16, 185, 129, 0.4); } 70% { box-shadow: 0 0 0 6px rgba(16, 185, 129, 0); } 100% { box-shadow: 0 0 0 0 rgba(16, 185, 129, 0); } }
@keyframes popIn { 0% { transform: scale(0); opacity: 0; } 100% { transform: scale(1); opacity: 1; } }
</style>