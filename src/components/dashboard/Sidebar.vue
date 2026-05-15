<template>
  <aside class="sidebar">
    <div class="profile-card">
      <div class="avatar">
        <span>{{ aboneData.fullName ? aboneData.fullName.charAt(0) : '?' }}</span>
      </div>
      <div class="profile-info">
        <h3 class="name">{{ aboneData.fullName }}</h3>
        <div class="status-container">
          <span class="state-badge" :class="aboneData.status ? aboneData.status.toLowerCase() : ''">
            {{ getStatusLabel(aboneData.status) }}
          </span>
        </div>
        <p class="phone">{{ aboneData.phoneNumber }}</p>
        <p class="line-type">{{ aboneData.lineType }}</p>
      </div>
      <div class="tariff-info-bar">
        <small>Tarife Paketi:</small>
        <span class="tariff-name">{{ aboneData.tariffName }}</span>
      </div>
    </div>

    <nav class="side-menu">
      <a href="#" :class="{ active: activeTab === 'ozet' }" @click.prevent="$emit('change-tab', 'ozet')">
        <span class="icon">🔄</span> Hat Özetim
      </a>
      <a href="#" :class="{ active: activeTab === 'fatura' }" @click.prevent="$emit('change-tab', 'fatura')">
        <span class="icon">📄</span> Faturalarım
      </a>
      <a href="#" :class="{ active: activeTab === 'paketler' }" @click.prevent="$emit('change-tab', 'paketler')">
        <span class="icon">📦</span> Paketlerim
      </a>
      <a href="#" @click.prevent="$emit('logout')" class="logout-link"><span class="icon">🚪</span> Güvenli Çıkış</a>
    </nav>
  </aside>
</template>

<script setup>
// Ana patrondan gelecek veriler
defineProps(['aboneData', 'activeTab']);
// Ana patrona göndereceğimiz emirler
defineEmits(['change-tab', 'logout']);

// Sadece menüyü ilgilendiren ufak fonksiyonu buraya aldık
const getStatusLabel = (s) => {
  if (!s) return 'Yükleniyor...'; 
  const labels = { ACTIVE: 'Aktif Kullanıcı', SUSPENDED: 'Hat Askıda', DEBT_RESTRICTED: 'Borç Kısıtlı' };
  return labels[s.toUpperCase()] || s; 
};
</script>
<style scoped>
.sidebar { width: 300px; flex-shrink: 0; }
.profile-card { background: white; border-radius: 15px; padding: 25px; text-align: center; box-shadow: 0 4px 15px rgba(0,0,0,0.05); margin-bottom: 20px; }
.avatar { width: 80px; height: 80px; background: #2855AC; color: white; border-radius: 50%; display: flex; align-items: center; justify-content: center; margin: 0 auto 15px; font-size: 32px; font-weight: bold; }
.name { font-size: 19px; color: #1a202c; margin-bottom: 5px; }
.status-container { margin-bottom: 12px; }
.state-badge { display: inline-block; padding: 4px 14px; border-radius: 20px; font-size: 11px; font-weight: 700; text-transform: uppercase; letter-spacing: 0.5px; }
.state-badge.active { background: #e6fffa; color: #2c7a7b; border: 1px solid #b2f5ea; }
.state-badge.suspended { background: #fffaf0; color: #9c4221; border: 1px solid #feebc8; }
.state-badge.debt_restricted { background: #fff5f5; color: #c53030; border: 1px solid #fed7d7; }
.phone { color: #718096; font-size: 14px; }
.line-type { font-size: 12px; font-weight: 800; color: #2855AC; text-transform: uppercase; margin-top: 4px; }
.tariff-info-bar { border-top: 1px solid #edf2f7; padding-top: 15px; margin-top: 15px; font-size: 13px; }
.tariff-name { display: block; font-weight: bold; color: #2d3748; }
.side-menu a { display: block; padding: 14px 20px; background: white; margin-bottom: 8px; border-radius: 12px; text-decoration: none; color: #4a5568; font-weight: 600; box-shadow: 0 2px 4px rgba(0,0,0,0.02); transition: 0.3s; }
.side-menu a.active { background: #2855AC; color: white; }
.logout-link { color: #e53e3e !important; }
.disabled-menu { opacity: 0.6; cursor: not-allowed; }
</style>