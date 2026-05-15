<template>
  <section class="stats-grid-modern">
    <div class="stat-card">
      <div class="stat-icon-box blue">👥</div>
      <div class="stat-info">
        <span class="stat-label">Toplam Abone</span>
        <span class="stat-value">{{ total }}</span>
      </div>
    </div>
    
    <div class="stat-card">
      <div class="stat-icon-box green">🟢</div>
      <div class="stat-info">
        <span class="stat-label">Aktif Hatlar</span>
        <span class="stat-value text-green">{{ active }}</span>
      </div>
    </div>
    
    <div class="stat-card">
      <div class="stat-icon-box red">🔴</div>
      <div class="stat-info">
        <span class="stat-label">Borçlu/Kısıtlı</span>
        <span class="stat-value text-red">{{ debt }}</span>
      </div>
    </div>
  </section>
</template>

<script setup>
defineProps(['total', 'active', 'debt']);
</script>

<style scoped>
.stats-grid-modern { display: grid; grid-template-columns: repeat(3, 1fr); gap: 25px; margin-bottom: 35px; }
.stat-card {
  background: white; padding: 25px; border-radius: 20px; border: 1px solid #f1f5f9;
  box-shadow: 0 10px 25px -5px rgba(0,0,0,0.03); display: flex; align-items: center; gap: 20px;
  transition: transform 0.3s, box-shadow 0.3s;
}
.stat-card:hover { transform: translateY(-5px); box-shadow: 0 20px 30px -10px rgba(0,0,0,0.08); }
.stat-icon-box { width: 55px; height: 55px; border-radius: 16px; display: flex; align-items: center; justify-content: center; font-size: 24px; }
.stat-icon-box.blue { background: #eff6ff; color: #3b82f6; }
.stat-icon-box.green { background: #f0fdf4; color: #22c55e; }
.stat-icon-box.red { background: #fef2f2; color: #ef4444; }
.stat-info { display: flex; flex-direction: column; }
.stat-label { color: #64748b; font-size: 13px; font-weight: 600; text-transform: uppercase; letter-spacing: 0.5px; margin-bottom: 4px; }
.stat-value { font-size: 28px; font-weight: 800; color: #1e293b; line-height: 1; }
.text-green { color: #10b981; }
.text-red { color: #ef4444; }
</style>