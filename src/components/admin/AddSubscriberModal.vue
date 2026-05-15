<template>
  <div class="modal-overlay">
    <div class="modal-content large-modal">
      <h3>Yeni Abone Ekle</h3>
      <div class="form-grid">
        <div class="form-group"><label>Ad:</label><input v-model="newSub.firstName" type="text" class="form-control"/></div>
        <div class="form-group"><label>Soyad:</label><input v-model="newSub.lastName" type="text" class="form-control"/></div>
        <div class="form-group"><label>TC Kimlik No:</label><input v-model="newSub.tcNo" type="text" class="form-control"/></div>
        <div class="form-group"><label>Email:</label><input v-model="newSub.email" type="email" class="form-control"/></div>
        <div class="form-group"><label>Telefon:</label><input v-model="newSub.phoneNumber" type="text" class="form-control"/></div>
        <div class="form-group">
          <label>Fatura Tipi:</label>
          <select v-model="newSub.billingType" class="form-control">
            <option value="POSTPAID">Faturalı</option><option value="PREPAID">Faturasız</option>
          </select>
        </div>
      </div>
      <div class="modal-actions">
        <button @click="$emit('close')" class="btn-cancel">İptal</button>
        <button @click="$emit('save', newSub)" class="btn-save" style="background: #38a169;">Kaydet</button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
defineEmits(['close', 'save']);
const newSub = ref({ firstName: '', lastName: '', tcNo: '', email: '', phoneNumber: '', status: 'ACTIVE', billingType: 'POSTPAID' });
</script>

<style scoped>
/* Modal CSS ortak */
.modal-overlay { position: fixed; top: 0; left: 0; right: 0; bottom: 0; background-color: rgba(0, 0, 0, 0.6); display: flex; justify-content: center; align-items: center; z-index: 1000; backdrop-filter: blur(4px); }
.modal-content { background: white; padding: 30px; border-radius: 12px; width: 100%; max-width: 400px; box-shadow: 0 20px 40px rgba(0,0,0,0.2); }
.modal-content h3 { margin-top: 0; color: #2d3748; margin-bottom: 20px; font-weight: 800; }
.form-group { display: flex; flex-direction: column; gap: 8px; }
.form-group label { font-weight: 600; color: #4a5568; font-size: 14px; }
.form-control { width: 100%; padding: 12px; border: 1px solid #e2e8f0; border-radius: 8px; box-sizing: border-box; font-family: 'Inter', sans-serif; font-size: 14px; height: 42px; }
.form-control:focus { outline: none; border-color: #3182CE; box-shadow: 0 0 0 3px rgba(49, 130, 206, 0.1); }
.modal-actions { display: flex; justify-content: flex-end; gap: 12px; margin-top: 25px; }
.btn-cancel { background: transparent; border: 1px solid #cbd5e0; padding: 10px 20px; border-radius: 8px; cursor: pointer; color: #4a5568; font-weight: 600; transition: 0.2s; }
.btn-cancel:hover { background: #f7fafc; }
.btn-save { background: #3182CE; color: white; border: none; padding: 10px 20px; border-radius: 8px; cursor: pointer; font-weight: 600; transition: 0.2s; }
.btn-save:hover { background: #2b6cb0; }
.large-modal { max-width: 600px !important; }
.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 15px; }
</style>