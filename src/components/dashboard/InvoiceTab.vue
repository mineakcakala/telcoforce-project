<template>
  <div>
    <h2 class="page-title">Faturalarım</h2>
    
    <transition name="slide-fade">
      <div v-if="siparisSonucu" class="strategy-result-card">
        <div class="result-header">
          <span class="icon">🤖</span> Sistem Yanıtı (Strategy & Decorator)
        </div>
        <pre class="result-body">{{ siparisSonucu }}</pre>
      </div>
    </transition>

    <div class="invoice-card">
      <div class="inv-header"><span>Dönem: Güncel</span> <span class="unpaid-badge">Ödenmedi</span></div>
      <div class="inv-body">
        <div class="row"><span>Ana Tarife ({{ aboneData.lineType }})</span> <span>{{ baseTariffPrice }}.00 TL</span></div>
        <div v-for="code in savedAddons" :key="code" class="row extra-row">
          <span>{{ getAddonName(code) }}</span> <span>{{ getAddonPrice(code) }}.00 TL</span>
        </div>
        
        <div class="row strategy-row" v-if="savedAddons.length > 0 || true">
          <span>{{ aboneData.lineType === 'Faturalı Hat' ? 'Vergiler (KDV+ÖİV %30)' : 'Peşin Ödeme İndirimi (%5)' }}</span>
          <span :class="aboneData.lineType === 'Faturalı Hat' ? 'text-red' : 'text-green'">
            {{ aboneData.lineType === 'Faturalı Hat' ? '+' : '-' }}
            {{ aboneData.lineType === 'Faturalı Hat' ? (calculateRawSavedTotal() * 0.30).toFixed(2) : (calculateRawSavedTotal() * 0.05).toFixed(2) }} TL
          </span>
        </div>

        <h3>Mevcut Faturanız: {{ dbFaturaTutari }} TL</h3>
      </div>
      <button class="pay-btn">Hemen Ödeme Yap</button>
    </div>
  </div>
</template>

<script setup>
const props = defineProps(['aboneData', 'savedAddons', 'baseTariffPrice', 'dbFaturaTutari', 'siparisSonucu', 'availablePackages']);

// Fatura hesaplamaları için gereken ufak fonksiyonlar
const getAddonName = (code) => {
  const pkg = props.availablePackages.find(p => p.code === code);
  return pkg ? pkg.name : code;
}
const getAddonPrice = (code) => {
  const pkg = props.availablePackages.find(p => p.code === code);
  return pkg ? pkg.price : 0;
}
const calculateRawSavedTotal = () => {
  return props.savedAddons.reduce((acc, code) => acc + getAddonPrice(code), props.baseTariffPrice);
};
</script>
<style scoped>
.invoice-card { background: white; padding: 35px; border-radius: 18px; max-width: 500px; box-shadow: 0 15px 30px rgba(0,0,0,0.06); }
.inv-header { display: flex; justify-content: space-between; margin-bottom: 25px; padding-bottom: 15px; border-bottom: 2px solid #f7fafc; }
.unpaid-badge { background: #fff5f5; color: #c53030; padding: 4px 10px; border-radius: 8px; font-size: 12px; font-weight: bold; }
.row { display: flex; justify-content: space-between; margin-bottom: 15px; font-size: 15px; }
.total-row { border-top: 2px dashed #edf2f7; padding-top: 18px; font-weight: 800; font-size: 22px; color: #2d3748; }
.pay-btn { width: 100%; background: #2855AC; color: white; border: none; padding: 16px; border-radius: 12px; margin-top: 25px; font-weight: bold; cursor: pointer; font-size: 16px; }
.strategy-result-card { background: #ebf8ff; border: 1px solid #90cdf4; border-left: 5px solid #3182ce; padding: 20px; border-radius: 12px; margin-bottom: 25px; max-width: 500px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.result-header { font-weight: bold; color: #2b6cb0; margin-bottom: 10px; display: flex; align-items: center; gap: 8px; }
.result-body { margin: 0; color: #2d3748; font-family: 'Courier New', Courier, monospace; font-size: 14px; line-height: 1.6; white-space: pre-wrap; background: rgba(255,255,255,0.5); padding: 10px; border-radius: 8px; }
.strategy-row { font-size: 14px; color: #718096; font-style: italic; border-top: 1px solid #edf2f7; padding-top: 10px; margin-top: 10px; }
.text-red { color: #e53e3e; font-weight: bold; }
.text-green { color: #38a169; font-weight: bold; }
.slide-fade-enter-active { transition: all 0.3s ease-out; }
.slide-fade-enter-from { transform: translateY(-20px); opacity: 0; }
</style>