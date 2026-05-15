<template>
  <div class="proxy-alert-card">
    <div class="alert-icon-wrapper">
      <span class="alert-icon">🛑</span>
    </div>
    <div class="alert-content">
      <h4 class="alert-title">PROXY: ERİŞİM REDDEDİLDİ!</h4>
      <p class="alert-message">{{ proxyError }}</p>
      <div class="system-note">
        <span class="note-badge">Sistem Notu</span>
        <span>
          <b>CdrAccessProxy</b> sınıfı, <strong>'{{ currentUserRole }}'</strong> yetkisine sahip olduğunuz için gerçek veritabanı nesnesini (RealCdrService) oluşturmayı reddetti.
        </span>
      </div>
    </div>
  </div>
</template>

<script setup>
defineProps(['proxyError', 'currentUserRole']);
</script>

<style scoped>
.proxy-alert-card { display: flex; align-items: flex-start; gap: 24px; background: linear-gradient(to right, #fef2f2, #ffffff); border: 1px solid #fee2e2; border-left: 6px solid #ef4444; border-radius: 12px; padding: 24px 30px; margin-bottom: 30px; box-shadow: 0 10px 20px -5px rgba(239, 68, 68, 0.15); animation: slideInDown 0.4s cubic-bezier(0.16, 1, 0.3, 1) forwards; }
.alert-icon-wrapper { background: #fee2e2; width: 65px; height: 65px; border-radius: 50%; display: flex; justify-content: center; align-items: center; flex-shrink: 0; box-shadow: 0 0 0 rgba(239, 68, 68, 0.4); animation: pulseRed 2s infinite; }
.alert-icon { font-size: 2.2rem; }
.alert-content { flex: 1; }
.alert-title { color: #991b1b; font-size: 1.4rem; font-weight: 800; margin: 0 0 8px 0; letter-spacing: 0.5px; }
.alert-message { color: #7f1d1d; font-size: 1rem; margin: 0 0 20px 0; font-weight: 500; }
.system-note { background: #fff5f5; border: 1px dashed #fca5a5; padding: 14px 18px; border-radius: 8px; font-size: 0.9rem; color: #991b1b; display: flex; align-items: center; gap: 15px; }
.note-badge { background: #ef4444; color: white; padding: 5px 10px; border-radius: 6px; font-weight: 800; font-size: 0.75rem; text-transform: uppercase; letter-spacing: 0.5px; white-space: nowrap; }
@keyframes slideInDown { 0% { opacity: 0; transform: translateY(-15px); } 100% { opacity: 1; transform: translateY(0); } }
@keyframes pulseRed { 0% { box-shadow: 0 0 0 0 rgba(239, 68, 68, 0.5); } 70% { box-shadow: 0 0 0 15px rgba(239, 68, 68, 0); } 100% { box-shadow: 0 0 0 0 rgba(239, 68, 68, 0); } }
</style>