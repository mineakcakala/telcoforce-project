<template>
  <div class="table-card">
    <table class="history-table">
      <thead>
        <tr>
          <th>İŞLEM TARİHİ</th>
          <th>TİP</th>
          <th>HEDEF / UYGULAMA</th>
          <th class="text-right">MİKTAR</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="log in cdrLogs" :key="log.id">
          <td class="date-cell">{{ formatDate(log.callTime) }}</td>
          <td>
            <span :class="['type-badge', log.callType ? log.callType.toLowerCase() : '']">
              {{ log.callType }}
            </span>
          </td>
          <td class="target-cell">{{ log.targetNumber }}</td>
          <td class="amount-cell text-right">
            <strong>{{ log.amount }}</strong> 
            <span class="unit">{{ log.callType === 'DATA' ? 'MB' : (log.callType === 'VOICE' ? 'Dk' : 'Adet') }}</span>
          </td>
        </tr>
        <tr v-if="cdrLogs.length === 0">
          <td colspan="4" class="empty-state">Henüz kullanım kaydı bulunmamaktadır.</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
defineProps(['cdrLogs']);

const formatDate = (dateStr) => {
  return new Date(dateStr).toLocaleString('tr-TR', {
    day: '2-digit', month: '2-digit', year: 'numeric', 
    hour: '2-digit', minute: '2-digit'
  });
};
</script>

<style scoped>
.table-card { background: white; border-radius: 12px; box-shadow: 0 10px 25px rgba(0,0,0,0.08); overflow: hidden; border: 1px solid #e2e8f0; }
.history-table { width: 100%; border-collapse: collapse; text-align: left; }
.history-table th { background-color: #f8fafc; color: #64748b; font-weight: 700; padding: 18px 24px; font-size: 0.85rem; border-bottom: 2px solid #e2e8f0; }
.history-table td { padding: 16px 24px; border-bottom: 1px solid #f1f5f9; color: #334155; vertical-align: middle; }
.history-table tbody tr:hover { background-color: #f8fafc; }
.date-cell { color: #64748b; font-size: 0.95rem; font-weight: 500; }
.target-cell { font-weight: 600; color: #0f172a; }
.text-right { text-align: right; }
.unit { font-size: 0.85rem; color: #64748b; }
.type-badge { padding: 6px 14px; border-radius: 20px; font-size: 0.75rem; font-weight: 700; display: inline-block; text-align: center; min-width: 75px; }
.type-badge.data { background-color: #eff6ff; color: #2563eb; border: 1px solid #bfdbfe; }
.type-badge.voice { background-color: #f0fdf4; color: #16a34a; border: 1px solid #bbf7d0; }
.type-badge.sms { background-color: #fefce8; color: #ca8a04; border: 1px solid #fef08a; }
.empty-state { text-align: center; padding: 50px !important; color: #94a3b8; font-size: 1.1rem; }
</style>