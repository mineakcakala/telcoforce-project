<template>
  <section class="subscriber-list-modern">
    <div class="list-header">
      <div class="title-group">
        <h2 class="table-title">Abone Yönetimi</h2>
        <button @click="$emit('simulate-traffic')" class="btn-subtle">
          <span class="icon">🌐</span> Trafik Simüle Et
        </button>
      </div>

      <div class="actions-group">
        <div class="search-wrapper">
          <span class="search-icon">🔍</span>
          <input :value="searchQuery" @input="$emit('update:searchQuery', $event.target.value)" type="text" class="search-input" placeholder="İsim veya telefon ara...">
        </div>
        <button @click="$emit('open-add-modal')" class="btn-primary-modern">
          <span class="icon">➕</span> Yeni Abone
        </button>
        <button @click="$emit('undo-last-action')" class="btn-warning-modern">
          <span class="icon">↩️</span> Geri Al
        </button>
      </div>
    </div>

    <div class="table-container">
      <table class="premium-table">
        <thead>
          <tr>
            <th>Ad Soyad</th>
            <th>Telefon</th>
            <th>Durum</th>
            <th>Tip</th> 
            <th>Tarife</th>
            <th class="text-right">Hızlı İşlemler</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="sub in filteredSubscribers" :key="sub.id">
            <td>
              <div class="user-cell">
                <div class="user-avatar">{{ sub.fullName ? sub.fullName.charAt(0) : 'U' }}</div>
                <strong>{{ sub.fullName }}</strong>
              </div>
            </td> 
            <td class="font-mono">{{ sub.phoneNumber }}</td>
            <td>
              <span class="status-dot" :class="sub.status ? sub.status.toLowerCase() : ''"></span>
              <span class="status-text">{{ getStatusLabel(sub.status) }}</span>
            </td>
            <td>
              <span class="modern-badge" :class="sub.billingType === 'PREPAID' ? 'prepaid' : 'postpaid'">
                {{ sub.billingType === 'PREPAID' ? 'Faturasız' : 'Faturalı' }}
              </span>
            </td>
            <td class="text-muted">{{ sub.tariffName }}</td>
            <td class="actions-cell">
              <button v-if="sub.status !== 'ACTIVE'" @click="$emit('change-status', sub.id, sub.phoneNumber, 'ACTIVE')" class="action-pill act-green" title="Aktif Et">✔️</button>
              <button v-if="sub.status !== 'SUSPENDED'" @click="$emit('change-status', sub.id, sub.phoneNumber, 'SUSPENDED')" class="action-pill act-orange" title="Askıya Al">⏸️</button>
              <button v-if="sub.status !== 'DEBT_RESTRICTED'" @click="$emit('change-status', sub.id, sub.phoneNumber, 'DEBT_RESTRICTED')" class="action-pill act-red" title="Kısıtla">🚫</button>
              <span class="action-divider"></span>
              <button @click="$emit('edit-subscriber', sub)" class="action-pill act-blue" title="Düzenle">✏️</button>
              <button @click="$emit('delete-subscriber', sub.id, sub.firstName, sub.lastName)" class="action-pill act-dark-red" title="Sil">🗑️</button>
            </td>
          </tr>
          <tr v-if="filteredSubscribers.length === 0">
            <td colspan="6" class="empty-state">
              <div class="empty-content">
                <span class="empty-icon">📭</span>
                <p>Abone kaydı bulunamadı veya arama sonucu boş.</p>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </section>
</template>

<script setup>
defineProps(['filteredSubscribers', 'searchQuery']);
defineEmits(['update:searchQuery', 'simulate-traffic', 'open-add-modal', 'undo-last-action', 'change-status', 'edit-subscriber', 'delete-subscriber']);

const getStatusLabel = (s) => {
  const labels = { ACTIVE: 'Aktif', SUSPENDED: 'Askıda', DEBT_RESTRICTED: 'Borçlu' };
  return labels[s] || s;
};
</script>

<style scoped>
.subscriber-list-modern { background: white; border-radius: 20px; box-shadow: 0 10px 30px -5px rgba(0,0,0,0.05); border: 1px solid #f1f5f9; overflow: hidden; }
.list-header { display: flex; justify-content: space-between; align-items: center; padding: 25px 30px; border-bottom: 1px solid #f1f5f9; background: #fff; }
.title-group { display: flex; align-items: center; gap: 20px; }
.table-title { margin: 0; font-size: 20px; font-weight: 800; color: #1e293b; }

.btn-subtle { background: #f8fafc; color: #475569; border: 1px solid #e2e8f0; padding: 8px 16px; border-radius: 10px; font-size: 13px; font-weight: 600; cursor: pointer; transition: 0.2s; }
.btn-subtle:hover { background: #f1f5f9; color: #0f172a; }

.actions-group { display: flex; align-items: center; gap: 15px; }
.search-wrapper { position: relative; }
.search-icon { position: absolute; left: 14px; top: 50%; transform: translateY(-50%); font-size: 14px; opacity: 0.5; }
.search-input { padding: 10px 15px 10px 40px; border-radius: 12px; border: 1px solid #e2e8f0; font-family: 'Inter', sans-serif; font-size: 14px; width: 260px; background: #f8fafc; transition: 0.3s; }
.search-input:focus { outline: none; border-color: #3b82f6; background: white; box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1); }

.btn-primary-modern { background: #10b981; color: white; border: none; padding: 10px 20px; border-radius: 12px; font-weight: 700; cursor: pointer; transition: 0.3s; box-shadow: 0 4px 10px rgba(16, 185, 129, 0.3); }
.btn-primary-modern:hover { background: #059669; transform: translateY(-2px); }
.btn-warning-modern { background: #f59e0b; color: white; border: none; padding: 10px 20px; border-radius: 12px; font-weight: 700; cursor: pointer; transition: 0.3s; box-shadow: 0 4px 10px rgba(245, 158, 11, 0.3); }
.btn-warning-modern:hover { background: #d97706; transform: translateY(-2px); }

.table-container { width: 100%; overflow-x: auto; }
.premium-table { width: 100%; border-collapse: collapse; text-align: left; }
.premium-table th { background: #f8fafc; padding: 16px 30px; font-size: 12px; font-weight: 700; color: #64748b; text-transform: uppercase; letter-spacing: 0.5px; border-bottom: 1px solid #e2e8f0; }
.premium-table td { padding: 18px 30px; border-bottom: 1px solid #f1f5f9; color: #334155; font-size: 14px; vertical-align: middle; transition: 0.2s; }
.premium-table tbody tr:hover { background: #f8fafc; }

.user-cell { display: flex; align-items: center; gap: 12px; }
.user-avatar { width: 32px; height: 32px; border-radius: 10px; background: #e0e7ff; color: #4f46e5; display: flex; align-items: center; justify-content: center; font-weight: 800; font-size: 14px; }
.font-mono { font-family: 'Courier New', Courier, monospace; font-weight: 600; color: #475569; }
.text-muted { color: #64748b; }
.text-right { text-align: right; }

.status-dot { display: inline-block; width: 8px; height: 8px; border-radius: 50%; margin-right: 8px; }
.status-dot.active { background: #10b981; box-shadow: 0 0 8px rgba(16,185,129,0.5); }
.status-dot.suspended { background: #f59e0b; }
.status-dot.debt_restricted { background: #ef4444; }
.status-text { font-weight: 600; color: #1e293b; }

.modern-badge { padding: 6px 12px; border-radius: 8px; font-size: 12px; font-weight: 700; }
.modern-badge.postpaid { background: #f3e8ff; color: #7e22ce; }
.modern-badge.prepaid { background: #ffedd5; color: #c2410c; }

.actions-cell { display: flex; gap: 6px; justify-content: flex-end; align-items: center; }
.action-divider { width: 1px; height: 20px; background: #e2e8f0; margin: 0 5px; }
.action-pill { width: 34px; height: 34px; border-radius: 10px; border: none; display: flex; align-items: center; justify-content: center; font-size: 14px; cursor: pointer; transition: 0.2s; }
.action-pill.act-green { background: #ecfdf5; color: #10b981; } .action-pill.act-green:hover { background: #10b981; color: white; }
.action-pill.act-orange { background: #fffbeb; color: #f59e0b; } .action-pill.act-orange:hover { background: #f59e0b; color: white; }
.action-pill.act-red { background: #fef2f2; color: #ef4444; } .action-pill.act-red:hover { background: #ef4444; color: white; }
.action-pill.act-blue { background: #eff6ff; color: #3b82f6; } .action-pill.act-blue:hover { background: #3b82f6; color: white; }
.action-pill.act-dark-red { background: #fef2f2; color: #b91c1c; } .action-pill.act-dark-red:hover { background: #b91c1c; color: white; }

.empty-state { text-align: center; padding: 60px 0 !important; }
.empty-content { display: flex; flex-direction: column; align-items: center; color: #94a3b8; }
.empty-icon { font-size: 40px; margin-bottom: 10px; opacity: 0.5; }
</style>