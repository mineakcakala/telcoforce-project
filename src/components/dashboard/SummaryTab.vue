<template>
  <div>
    <h2 class="page-title">İşlem Merkezi</h2>
    
    <section class="quick-actions">
      <div class="action-cards">
        <div class="action-card highlight" @click="showDecorator = !showDecorator" :class="{ 'active-card': showDecorator }">
          <div class="card-icon">➕</div><div class="card-text">Ek Paket Al <br><small>Decorator</small></div>
        </div>
        <div class="action-card" @click="$emit('go-to-history')" style="cursor: pointer;">
          <div class="card-icon">📜</div><div class="card-text">Kullanım Geçmişi <br><small>CDR Kayıtları</small></div>
        </div>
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
            <label v-for="pkg in availablePackages" :key="pkg.code" class="addon-item" :class="{ selected: localSelectedAddons.includes(pkg.code) }">
              <div class="addon-left">
                <input type="checkbox" v-model="localSelectedAddons" :value="pkg.code">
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
              <p v-for="code in localSelectedAddons" :key="code" class="addon-small">+ {{ getAddonName(code) }}</p>
              <hr>
              <p class="total">Toplam: <strong>{{ calculateTotalCost() }} TL</strong></p>
            </div>
            <button class="confirm-btn" @click="handleSave" :disabled="isLoading">
              {{ isLoading ? 'İşleniyor...' : 'Onayla ve Faturaya Ekle' }}
            </button>
          </div>
        </div>
      </section>
    </transition>

    <section class="usage-section">
      <div class="usage-header">
        <h3 class="section-title">Kalan Kullanımlarım</h3>
        <button @click="$emit('simulate-usage')" class="sim-btn">🌐 Veri Kullanımı Simüle Et</button>
      </div>

      <div v-if="bildirimler.length > 0" class="notifications">
        <div v-for="(b, i) in bildirimler" :key="i" :class="['alert-box', b.type]">{{ b.mesaj }}</div>
      </div>

      <div class="usage-cards-grid">
        <div class="usage-card">
          <div class="card-head"><span>İnternet</span> 📶</div>
          <div class="usage-val"><strong>{{ aboneData.remainingInternet }}</strong> / {{ aboneData.totalInternet }} GB</div>
          <div class="progress-container"><div class="progress-bar" :style="{ width: yuzdeHesapla(aboneData.remainingInternet, aboneData.totalInternet) + '%', background: barRengi(aboneData.remainingInternet, aboneData.totalInternet) }"></div></div>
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
</template>

<script setup>
import { ref, watch } from 'vue';

const props = defineProps(['aboneData', 'bildirimler', 'availablePackages', 'baseTariffPrice', 'isLoading', 'selectedAddons']);
const emit = defineEmits(['save-packages', 'simulate-usage', 'go-to-history', 'update:selectedAddons']);

// Bileşen içi durumlar
const showDecorator = ref(false);
const localSelectedAddons = ref([...props.selectedAddons]);

// Ana bileşendeki diziyi güncellemek için
watch(localSelectedAddons, (newVal) => {
  emit('update:selectedAddons', newVal);
});

// Yardımcı fonksiyonlar
const getAddonName = (code) => {
  const pkg = props.availablePackages.find(p => p.code === code);
  return pkg ? pkg.name : code;
}
const calculateTotalCost = () => {
  let raw = localSelectedAddons.value.reduce((acc, code) => acc + (props.availablePackages.find(p => p.code === code)?.price || 0), props.baseTariffPrice);
  return props.aboneData.lineType === 'Faturalı Hat' ? (raw * 1.30).toFixed(2) : (raw * 0.95).toFixed(2);
}
const yuzdeHesapla = (k, t) => t > 0 ? Math.round((k / t) * 100) : 0
const barRengi = (k, t) => yuzdeHesapla(k, t) <= 20 ? '#e74c3c' : '#2855AC'

const handleSave = () => {
  emit('save-packages');
}
</script>
<style scoped>
.action-cards { display: grid; grid-template-columns: repeat(4, 1fr); gap: 15px; margin-bottom: 35px; }
.action-card { background: white; border-radius: 12px; display: flex; overflow: hidden; box-shadow: 0 4px 6px rgba(0,0,0,0.03); cursor: pointer; transition: transform 0.2s; }
.action-card:hover { transform: translateY(-3px); }
.card-icon { background: #2855AC; color: white; padding: 18px; font-size: 22px; width: 60px; text-align: center; display: flex; align-items: center; justify-content: center; }
.card-text { padding: 12px; font-size: 13px; font-weight: 700; color: #2d3748; line-height: 1.3; }
.decorator-section { background: white; border-radius: 15px; padding: 25px; margin-bottom: 30px; border-left: 6px solid #2855AC; box-shadow: 0 10px 25px rgba(0,0,0,0.08); }
.panel-header { display: flex; justify-content: space-between; align-items: center; }
.close-btn { background: none; border: none; font-size: 18px; cursor: pointer; color: #a0aec0; }
.decorator-grid { display: grid; grid-template-columns: 1fr 280px; gap: 25px; margin-top: 20px; }
.addon-item { display: flex; justify-content: space-between; align-items: center; padding: 15px; border: 1px solid #edf2f7; border-radius: 12px; margin-bottom: 10px; cursor: pointer; transition: 0.2s; }
.addon-item.selected { border-color: #2855AC; background: #ebf4ff; }
.addon-left { display: flex; align-items: center; gap: 12px; }
.addon-texts { display: flex; flex-direction: column; gap: 4px; }
.addon-name { font-weight: 600; color: #2d3748; }
.addon-badges { display: flex; gap: 6px; }
.benefit-badge { font-size: 11px; font-weight: 800; padding: 2px 8px; border-radius: 6px; letter-spacing: 0.5px; }
.gb-badge { background-color: #e6fffa; color: #2c7a7b; border: 1px solid #b2f5ea; }
.min-badge { background-color: #fffaf0; color: #c05621; border: 1px solid #feebc8; }
.addon-price { font-weight: 700; color: #2855AC; }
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
.alert-box { padding: 14px; border-radius: 10px; margin-bottom: 20px; font-weight: bold; font-size: 14px; }
.alert-box.warning { background: #fffaf0; color: #9c4221; border-left: 5px solid #ed8936; }
.alert-box.danger { background: #fff5f5; color: #c53030; border-left: 5px solid #f56565; }
.slide-fade-enter-active { transition: all 0.3s ease-out; }
.slide-fade-enter-from { transform: translateY(-20px); opacity: 0; }
</style>