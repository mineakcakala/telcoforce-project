<template>
  <div class="custom-modal-overlay">
    <div class="custom-modal-box">
      <div class="modal-icon">🛡️</div>
      <h3 class="modal-title">ADMIN Doğrulaması</h3>
      <p class="modal-subtitle">
        Lütfen yönetici şifrenizi girin:<br>
        <small>(İpucu: user123)</small>
      </p>
      
      <input 
        type="password" 
        v-model="passwordInput" 
        class="custom-input" 
        placeholder="•••••••" 
        @keyup.enter="$emit('confirm', passwordInput)" 
        autofocus
      >
      
      <div class="modal-actions">
        <button @click="$emit('cancel')" class="custom-btn btn-cancel">İptal</button>
        <button @click="$emit('confirm', passwordInput)" class="custom-btn btn-confirm">Doğrula</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
const passwordInput = ref('');
defineEmits(['confirm', 'cancel']);
</script>

<style scoped>
.custom-modal-overlay { position: fixed; top: 0; left: 0; width: 100vw; height: 100vh; background: rgba(15, 23, 42, 0.7); backdrop-filter: blur(8px); display: flex; justify-content: center; align-items: center; z-index: 9999; }
.custom-modal-box { background: white; border-radius: 24px; width: 90%; max-width: 400px; padding: 40px 30px; text-align: center; box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.25); animation: popIn 0.4s cubic-bezier(0.16, 1, 0.3, 1) forwards; }
.modal-icon { font-size: 3.5rem; margin-bottom: 15px; animation: float 3s ease-in-out infinite; }
.modal-title { font-size: 1.5rem; font-weight: 800; color: #1e293b; margin-bottom: 10px; margin-top: 0; }
.modal-subtitle { color: #64748b; font-size: 0.95rem; margin-bottom: 30px; line-height: 1.5; }
.custom-input { width: 100%; padding: 16px; font-size: 1.2rem; border: 2px solid #e2e8f0; border-radius: 12px; margin-bottom: 30px; outline: none; text-align: center; letter-spacing: 5px; transition: all 0.3s ease; background-color: #f8fafc; box-sizing: border-box; }
.custom-input:focus { border-color: #3b82f6; background-color: #ffffff; box-shadow: 0 0 0 4px rgba(59, 130, 246, 0.15); }
.modal-actions { display: flex; gap: 15px; }
.custom-btn { padding: 14px 24px; border-radius: 12px; font-weight: 700; font-size: 1rem; cursor: pointer; transition: all 0.2s ease; flex: 1; border: none; }
.btn-cancel { background: #f1f5f9; color: #64748b; }
.btn-cancel:hover { background: #e2e8f0; color: #0f172a; }
.btn-confirm { background: #3b82f6; color: white; box-shadow: 0 4px 6px -1px rgba(59, 130, 246, 0.3); }
.btn-confirm:hover { background: #2563eb; transform: translateY(-2px); box-shadow: 0 10px 15px -3px rgba(59, 130, 246, 0.4); }
@keyframes popIn { 0% { transform: scale(0.85); opacity: 0; } 100% { transform: scale(1); opacity: 1; } }
@keyframes float { 0% { transform: translateY(0px); } 50% { transform: translateY(-10px); } 100% { transform: translateY(0px); } }
</style>