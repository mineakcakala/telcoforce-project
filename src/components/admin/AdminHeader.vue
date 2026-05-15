<template>
  <div class="admin-header-refined">
    <div class="brand-section">
      <div class="logo-container">
        <svg class="refined-logo" viewBox="0 0 100 100" xmlns="http://www.w3.org/2000/svg">
          <circle cx="50" cy="50" r="50" fill="#FFCC00" />
          <path d="M 20 60 Q 50 15 80 60" stroke="#0f172a" stroke-width="8" stroke-linecap="round" fill="none"/>
          <path d="M 35 75 Q 50 45 65 75" stroke="#0f172a" stroke-width="6" stroke-linecap="round" fill="none"/>
        </svg>
      </div>
      <div class="title-stack">
        <h1 class="main-title">TelcoForce</h1>
        <div class="workspace-tag">
          <span class="dot"></span> ADMIN WORKSPACE
        </div>
      </div>
    </div>

    <div class="action-section">
      <div class="operator-profile">
        <div class="profile-text">
          <span class="role-label">OPERATÖR</span>
          <span class="user-name">Mine</span>
        </div>
        <div class="avatar-box">M</div>
      </div>
      
      <div class="divider"></div>

      <button @click="$emit('logout')" class="logout-minimal">
        <i class="fa-solid fa-arrow-right-from-bracket"></i>
        <span>Çıkış</span>
      </button>
    </div>
  </div>
</template>

<script setup>
defineEmits(['logout']);
</script>

<style scoped>
/* Google Fonts Import: Inter (Modern ve Profesyonel) */
@import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;600;800&display=swap');

.admin-header-refined {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: #0f172a; /* Derin Gece Mavisi */
  padding: 12px 28px;
  border-radius: 16px; /* Daha nizami ve modern bir kavis */
  font-family: 'Inter', sans-serif;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
  border: 1px solid rgba(255, 255, 255, 0.05);
  margin-bottom: 30px;
  position: relative;
  overflow: hidden;
}

/* Arka plana çok hafif bir parlaklık hüzmesi */
.admin-header-refined::after {
  content: '';
  position: absolute;
  top: 0; left: 0; right: 0; bottom: 0;
  background: linear-gradient(110deg, rgba(255,255,255,0.05) 0%, transparent 40%);
  pointer-events: none;
}

/* --- SOL TARAF --- */
.brand-section {
  display: flex;
  align-items: center;
  gap: 16px;
  z-index: 1;
}

.logo-container {
  width: 44px;
  height: 44px;
  background: #FFCC00;
  padding: 6px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 4px 12px rgba(255, 204, 0, 0.3);
}

.refined-logo {
  width: 100%;
  height: 100%;
}

.title-stack {
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.main-title {
  color: white;
  margin: 0;
  font-size: 24px;
  font-weight: 800;
  letter-spacing: -0.5px;
  line-height: 1;
}

.workspace-tag {
  color: #38bdf8; /* Soft Mavi */
  font-size: 10px;
  font-weight: 700;
  letter-spacing: 1.5px;
  margin-top: 4px;
  display: flex;
  align-items: center;
  gap: 6px;
}

.workspace-tag .dot {
  width: 6px;
  height: 6px;
  background: #38bdf8;
  border-radius: 50%;
  box-shadow: 0 0 8px #38bdf8;
}

/* --- SAĞ TARAF --- */
.action-section {
  display: flex;
  align-items: center;
  gap: 24px;
  z-index: 1;
}

.operator-profile {
  display: flex;
  align-items: center;
  gap: 14px;
}

.profile-text {
  display: flex;
  flex-direction: column;
  text-align: right;
}

.role-label {
  color: #64748b;
  font-size: 10px;
  font-weight: 700;
  letter-spacing: 1px;
}

.user-name {
  color: white;
  font-size: 15px;
  font-weight: 600;
}

.avatar-box {
  width: 42px;
  height: 42px;
  background: linear-gradient(135deg, #FFCC00 0%, #f59e0b 100%);
  color: #0f172a;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 800;
  font-size: 18px;
  border: 2px solid rgba(255, 255, 255, 0.1);
}

.divider {
  width: 1px;
  height: 32px;
  background: rgba(255, 255, 255, 0.1);
}

.logout-minimal {
  background: rgba(239, 68, 68, 0.1); /* Hafif kırmızı transparan */
  color: #f87171;
  border: 1px solid rgba(239, 68, 68, 0.2);
  padding: 10px 18px;
  border-radius: 10px;
  font-weight: 700;
  font-size: 13px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 10px;
  transition: all 0.2s ease;
}

.logout-minimal:hover {
  background: #ef4444;
  color: white;
  border-color: #ef4444;
  transform: translateY(-2px);
  box-shadow: 0 5px 15px rgba(239, 68, 68, 0.3);
}
</style>