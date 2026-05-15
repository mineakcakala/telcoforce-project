<template>
  <div class="header-section">
    <div class="title-area">
      <button @click="goBack" class="back-btn">
        <span class="icon">🔙</span> Geri Dön
      </button>
      <h2 class="page-title">📊 Detaylı Kullanım Geçmişi</h2>
    </div>

    <div class="custom-role-selector">
      <div class="role-badge">PROXY TESTİ</div>
      <div class="role-label">Aktif Yetki:</div>
      <div class="select-wrapper">
        <select :value="currentUserRole" @change="$emit('role-change', $event.target.value)" class="custom-select">
          <option value="USER">👤 USER</option>
          <option value="ADMIN">🛡️ ADMIN</option>
        </select>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router';
defineProps(['currentUserRole']);
defineEmits(['role-change']);

const router = useRouter();
const goBack = () => router.back();
</script>

<style scoped>
.header-section { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; }
.title-area { display: flex; align-items: center; gap: 20px; }
.back-btn { background-color: #fff; border: 1px solid #d1d5db; padding: 10px 20px; border-radius: 8px; cursor: pointer; font-weight: 600; color: #374151; transition: all 0.2s ease; box-shadow: 0 2px 4px rgba(0,0,0,0.05); }
.back-btn:hover { background-color: #f3f4f6; transform: translateX(-4px); }
.page-title { margin: 0; color: #1e293b; font-size: 1.8rem; font-weight: 700; }
.custom-role-selector { display: flex; align-items: center; gap: 12px; background: #ffffff; padding: 8px 16px; border-radius: 50px; border: 1px solid #e2e8f0; box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.05); transition: all 0.3s ease; }
.custom-role-selector:hover { box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1); border-color: #cbd5e1; transform: translateY(-2px); }
.role-badge { background: linear-gradient(135deg, #ef4444, #dc2626); color: white; font-size: 0.7rem; font-weight: 800; text-transform: uppercase; padding: 4px 10px; border-radius: 20px; letter-spacing: 0.5px; box-shadow: 0 2px 4px rgba(239, 68, 68, 0.3); }
.role-label { font-size: 0.85rem; font-weight: 600; color: #64748b; }
.select-wrapper { position: relative; }
.custom-select { appearance: none; -webkit-appearance: none; background: #f8fafc; border: 1px solid #e2e8f0; color: #1e293b; font-weight: 700; font-size: 0.9rem; padding: 6px 36px 6px 14px; border-radius: 10px; cursor: pointer; outline: none; transition: all 0.2s ease; background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' fill='none' viewBox='0 0 24 24' stroke='%2364748b'%3E%3Cpath stroke-linecap='round' stroke-linejoin='round' stroke-width='2.5' d='M19 9l-7 7-7-7'%3E%3C/path%3E%3C/svg%3E"); background-repeat: no-repeat; background-position: right 10px center; background-size: 16px; }
.custom-select:hover, .custom-select:focus { background-color: #ffffff; border-color: #3b82f6; box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.15); }
</style>