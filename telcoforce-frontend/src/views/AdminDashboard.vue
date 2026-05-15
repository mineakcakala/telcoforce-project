<template>
  <div class="admin-wrapper">
    <div class="admin-container">
      
      <div class="admin-header">
        <div class="header-left">
          <svg class="admin-logo-svg" viewBox="0 0 100 100" xmlns="http://www.w3.org/2000/svg">
            <defs>
              <linearGradient id="admin-yellow-grad" x1="0%" y1="0%" x2="100%" y2="100%">
                <stop offset="0%" stop-color="#FFE000" />
                <stop offset="100%" stop-color="#FFA000" />
              </linearGradient>
            </defs>
            <circle cx="50" cy="50" r="45" fill="url(#admin-yellow-grad)" />
            <path d="M 15 50 Q 50 10 85 50" stroke="#FFFFFF" stroke-width="8" stroke-linecap="round" fill="none" opacity="0.9"/>
            <path d="M 25 70 Q 50 40 75 70" stroke="#FFFFFF" stroke-width="6" stroke-linecap="round" fill="none" opacity="0.7"/>
            <circle cx="85" cy="50" r="6" fill="#2855AC" />
          </svg>
          <h2>TelcoForce <span class="admin-badge">Admin Panel</span></h2>
        </div>

        <div class="header-right">
          <span>Operatör: <strong>Mine</strong></span>
          <button @click="cikisYap" class="btn-logout">Çıkış</button> 
        </div>
      </div>

      <div class="admin-content">
        <section class="stats-grid">
          <div class="stat-card">
            <span class="stat-label">Toplam Abone</span>
            <span class="stat-value">{{ subscribers.length }}</span>
          </div>
          <div class="stat-card">
            <span class="stat-label">Aktif Hatlar</span>
            <span class="stat-value green">{{ activeCount }}</span>
          </div>
          <div class="stat-card">
            <span class="stat-label">Borçlu/Kısıtlı</span>
            <span class="stat-value red">{{ debtCount }}</span>
          </div>
        </section>

        <section class="subscriber-list">
         <div class="list-header">
            <div class="title-group">
              <h2>Abone Yönetimi</h2>
              <button @click="trafikSimuleEt" class="sim-btn">🌐 Trafik Simüle Et</button>
            </div>


            <div class="search-box" style="display: flex; gap: 10px;">
              <input type="text" v-model="searchQuery" placeholder="Telefon veya isim ara...">
              <button @click="aboneEkleModalAc" class="btn-add">➕ Yeni Abone</button>
            </div>

            <div class="flex justify-end gap-2 mb-4"> 
  <button @click="sonIslemiGeriAl" class="btn btn-warning" style="background-color: #f39c12; color: white; padding: 8px 16px; border-radius: 4px; font-weight: bold; border: none; cursor: pointer;">
    ↩️ Son İşlemi Geri Al
  </button>
</div>
          </div>


          <div v-if="isAddModalOpen" class="modal-overlay">
        <div class="modal-content large-modal">
          <h3>Yeni Abone Ekle</h3>
          
          <div class="form-grid">
            <div class="form-group"><label>Ad:</label><input v-model="newSubscriber.firstName" type="text" class="form-control"/></div>
            <div class="form-group"><label>Soyad:</label><input v-model="newSubscriber.lastName" type="text" class="form-control"/></div>
            <div class="form-group"><label>TC Kimlik No:</label><input v-model="newSubscriber.tcNo" type="text" class="form-control"/></div>
            <div class="form-group"><label>Email:</label><input v-model="newSubscriber.email" type="email" class="form-control"/></div>
            <div class="form-group"><label>Telefon:</label><input v-model="newSubscriber.phoneNumber" type="text" class="form-control"/></div>
            <div class="form-group">
              <label>Fatura Tipi:</label>
              <select v-model="newSubscriber.billingType" class="form-control">
                <option value="POSTPAID">Faturalı</option><option value="PREPAID">Faturasız</option>
              </select>
            </div>
          </div>

          <div class="modal-actions">
            <button @click="isAddModalOpen = false" class="btn-cancel">İptal</button>
            <button @click="kaydetYeniAbone" class="btn-save" style="background: #38a169;">Kaydet</button>
          </div>
        </div>
      </div>

          <table class="admin-table">
            <thead>
              <tr>
                <th>Ad Soyad</th>
                <th>Telefon</th>
                <th>Durum</th>
                <th>Tip (Strategy)</th> 
                <th>Tarife</th>
                <th>İşlemler</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="sub in filteredSubscribers" :key="sub.id">
                <td><strong>{{ sub.fullName }}</strong></td> 
                <td>{{ sub.phoneNumber }}</td>
                <td>
                  <span class="state-badge" :class="sub.status ? sub.status.toLowerCase() : ''">
                    {{ getStatusLabel(sub.status) }}
                  </span>
                </td>
                <td>
                  <span class="strategy-badge" :class="sub.billingType === 'PREPAID' ? 'prepaid' : 'postpaid'">
                    {{ sub.billingType === 'PREPAID' ? 'Faturasız' : 'Faturalı' }}
                  </span>
                </td>
                <td>{{ sub.tariffName }}</td>
                
                <td class="actions">
                  <button v-if="sub.status !== 'ACTIVE'" @click="durumDegistir(sub.id, sub.phoneNumber, 'ACTIVE')" class="btn-action active">Aktif Et</button>
                  <button v-if="sub.status !== 'SUSPENDED'" @click="durumDegistir(sub.id, sub.phoneNumber, 'SUSPENDED')" class="btn-action suspend">Askıya Al</button>
                  <button v-if="sub.status !== 'DEBT_RESTRICTED'" @click="durumDegistir(sub.id, sub.phoneNumber, 'DEBT_RESTRICTED')" class="btn-action restrict">Kısıtla</button>
                  
                  <button @click="aboneDuzenle(sub)" class="btn-action edit">✏️ Düzenle</button>
                  <button @click="aboneSil(sub.id, sub.firstName, sub.lastName)" class="btn-action delete">🗑️ Sil</button>
                </td>

              </tr>
              <tr v-if="filteredSubscribers.length === 0">
                <td colspan="6" style="text-align: center; padding: 20px; color: #718096;">
                  Abone kaydı bulunamadı.
                </td>
              </tr>
            </tbody>
          </table>
        </section>
      </div>

      <div v-if="isEditModalOpen" class="modal-overlay">
        <div class="modal-content large-modal">
          <h3>Abone Bilgilerini Düzenle</h3>
          
          <div class="form-grid">
            <div class="form-group">
              <label>Ad:</label>
              <input v-model="editingSubscriber.firstName" type="text" class="form-control" />
            </div>
            <div class="form-group">
              <label>Soyad:</label>
              <input v-model="editingSubscriber.lastName" type="text" class="form-control" />
            </div>
            <div class="form-group">
              <label>TC Kimlik No:</label>
              <input v-model="editingSubscriber.tcNo" type="text" class="form-control" />
            </div>
            <div class="form-group">
              <label>Email:</label>
              <input v-model="editingSubscriber.email" type="email" class="form-control" />
            </div>
            <div class="form-group">
              <label>Telefon:</label>
              <input v-model="editingSubscriber.phoneNumber" type="text" class="form-control" />
            </div>
            <div class="form-group">
              <label>Hat Durumu:</label>
              <select v-model="editingSubscriber.status" class="form-control">
                <option value="ACTIVE">Aktif</option>
                <option value="SUSPENDED">Askıda</option>
                <option value="DEBT_RESTRICTED">Borçlu/Kısıtlı</option>
              </select>
            </div>
            <div class="form-group" style="grid-column: span 2;">
              <label>Fatura Tipi (Strategy):</label>
              <select v-model="editingSubscriber.billingType" class="form-control">
                <option value="POSTPAID">Faturalı</option>
                <option value="PREPAID">Faturasız</option>
              </select>
            </div>
          </div>

          <div class="modal-actions">
            <button @click="isEditModalOpen = false" class="btn-cancel">İptal</button>
            <button @click="kaydetDuzenleme" class="btn-save">Tümünü Kaydet</button>
          </div>
        </div>
      </div>

    </div>
  </div>

  
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'

const router = useRouter()
const subscribers = ref([])
const searchQuery = ref('')

// İSTATİSTİKLER
const activeCount = computed(() => subscribers.value.filter(s => s.status === 'ACTIVE').length)
const debtCount = computed(() => subscribers.value.filter(s => s.status === 'DEBT_RESTRICTED' || s.status === 'SUSPENDED').length)

// ARAMA FİLTRESİ
const filteredSubscribers = computed(() => {
  if (!searchQuery.value) return subscribers.value
  return subscribers.value.filter(s => 
    (s.fullName && s.fullName.toLowerCase().includes(searchQuery.value.toLowerCase())) ||
    (s.phoneNumber && s.phoneNumber.includes(searchQuery.value))
  )
})

const fetchSubscribers = async () => {
  try {
    const res = await axios.get('http://localhost:8081/api/admin/lines/subscribers');
    subscribers.value = res.data; 
  } catch (e) {
    console.error("Bağlantı Hatası:", e);
  }
};

const durumDegistir = async (id, phoneNumber, newStatus) => {
  if (confirm(`Hattı ${newStatus} yapmak istediğinize emin misiniz?`)) {
    try {
      await axios.put(`http://localhost:8081/api/admin/lines/update-status/${id}?newStatus=${newStatus}`);
      await fetchSubscribers();
    } catch (e) {
      alert("Hata oluştu! Backend'i kontrol edin.");
    }
  }
}

const getStatusLabel = (s) => {
  const labels = { ACTIVE: 'Aktif', SUSPENDED: 'Askıda', DEBT_RESTRICTED: 'Borçlu' }
  return labels[s] || s
}


// Eğer axios import edilmediyse en üste ekle: import axios from 'axios';

const sonIslemiGeriAl = async () => {
  try {
    // 1. Java'daki CommandManager'ın Undo metodunu tetikle
    const response = await axios.post('http://localhost:8081/api/admin/lines/undo');
    
    // 2. Başarılıysa ekrana bilgi ver
    alert("✅ " + response.data); 
    
    // 3. 🚀 ÇOK ÖNEMLİ: Tabloyu güncellemek için aboneleri yeniden çek!
    // (Aboneleri listelediğin metodun adı neyse onu çağır, örn: fetchSubscribers() veya getAboneler())
    await fetchSubscribers()

  } catch (error) {
    // Hafızada geri alınacak işlem kalmadıysa uyarı ver
    if (error.response && error.response.status === 400) {
      alert("ℹ️ " + error.response.data);
    } else {
      console.error("Geri alma hatası:", error);
      alert("❌ İşlem geri alınırken bir hata oluştu.");
    }
  }
};

onMounted(() => {
  fetchSubscribers()
})

const cikisYap = () => {
  localStorage.clear(); // Hafızayı temizle
  window.dispatchEvent(new Event('auth-changed')); // Header'a "Eski haline dön" sinyali gönder!
  router.push('/'); // Ana sayfaya yolla
}


// --- 🚀 YENİ DÜZENLEME MODALI (AÇILIR PENCERE) MANTIĞI 🚀 ---

const isEditModalOpen = ref(false); // Modalın açık/kapalı durumu
const editingSubscriber = ref({}); // Düzenlenen abonenin kopyası

// 1. Tablodaki 'Düzenle' butonuna basınca çalışır (SADECE MODALI AÇAR)
const aboneDuzenle = (abone) => {
  // Tabloda 'fullName' var ama bize form için 'firstName' ve 'lastName' lazım.
  // Eğer backend'den firstName gelmemişse, fullName'i parçalayarak form kutularına dolduruyoruz:
  let ad = abone.firstName || "";
  let soyad = abone.lastName || "";
  
  if (!ad && abone.fullName) {
    const dizi = abone.fullName.trim().split(" ");
    ad = dizi[0];
    soyad = dizi.slice(1).join(" ");
  }

  // Tüm verileri modal'a kopyala
  editingSubscriber.value = { 
    ...abone,
    firstName: ad,
    lastName: soyad
  };
  isEditModalOpen.value = true; 
}

const kaydetDuzenleme = async () => {
  try {
    // Formdaki TÜM BİLGİLERİ (Ad, Soyad, TC, Email, Tip vs.) tek pakette gönderiyoruz
    await axios.put(`http://localhost:8081/api/subscribers/update/${editingSubscriber.value.id}`, editingSubscriber.value);

    alert("Tüm abone bilgileri başarıyla güncellendi!");
    isEditModalOpen.value = false;
    
    // Tabloyu veritabanındaki en güncel haliyle taze çek!
    await fetchSubscribers(); 

  } catch (error) {
    console.error("Güncelleme hatası:", error);
    alert("Sunucuya bağlanırken bir hata oluştu.");
  }
}

// --- SİLME (DELETE) İŞLEMİ ---
const aboneSil = async (id, ad, soyad) => {
  // Kullanıcıya son bir kez emin misin diye soruyoruz
  if (confirm(`${ad} ${soyad} isimli aboneyi tamamen silmek istediğinize emin misiniz? Bu işlem geri alınamaz!`)) {
    try {
      await axios.delete(`http://localhost:8081/api/subscribers/delete/${id}`);
      alert("Abone veritabanından silindi.");
      await fetchSubscribers(); // Tabloyu tazele
    } catch (error) {
      console.error("Silme hatası:", error);
      alert("Silme işlemi başarısız oldu.");
    }
  }
}

// --- YENİ ABONE EKLEME (CREATE) İŞLEMİ ---
const isAddModalOpen = ref(false); // Ekleme modalı açık/kapalı durumu
const newSubscriber = ref({
  firstName: '', lastName: '', tcNo: '', email: '', phoneNumber: '', status: 'ACTIVE', billingType: 'POSTPAID'
});

// Yeni Ekle butonuna basınca formu temizleyip açar
const aboneEkleModalAc = () => {
  newSubscriber.value = { firstName: '', lastName: '', tcNo: '', email: '', phoneNumber: '', status: 'ACTIVE', billingType: 'POSTPAID' };
  isAddModalOpen.value = true;
}

// Formdaki Kaydet butonuna basınca veritabanına yollar
const kaydetYeniAbone = async () => {
  try {
    await axios.post(`http://localhost:8081/api/subscribers/create`, newSubscriber.value);
    alert("Yeni abone başarıyla oluşturuldu!");
    isAddModalOpen.value = false;
    await fetchSubscribers(); // Tabloyu tazele
  } catch (error) {
    console.error("Ekleme hatası:", error);
    alert("Abone eklenirken bir hata oluştu.");
  }
}
</script>

<style scoped>
.btn-action.edit { background: #3182CE; color: white; }
.admin-wrapper { background: #f0f2f5; min-height: 100vh; padding: 20px; font-family: 'Inter', sans-serif; }
.admin-container { max-width: 1200px; margin: 0 auto; }

/* 🚀 YENİ MAVİ HEADER VE LOGO STİLLERİ 🚀 */
.admin-header { 
  display: flex; 
  justify-content: space-between; 
  align-items: center; 
  background: #3182CE; 
  color: white; 
  padding: 20px 30px; 
  border-radius: 12px; 
  margin-bottom: 30px; 
  box-shadow: 0 4px 15px rgba(49, 130, 206, 0.2); 
}

.logo-area {
  display: flex;
  align-items: center;
  gap: 15px; 
}

.admin-logo-svg {
  width: 35px;
  height: 35px;
  filter: drop-shadow(0 2px 4px rgba(0,0,0,0.1));
}

.logo-area h1 { 
  font-size: 22px; 
  margin: 0; 
  display: flex;
  align-items: center;
  font-weight: 800;
}

.admin-badge {
  font-size: 13px;
  font-weight: 700;
  color: #3182CE;
  background-color: white;
  padding: 4px 10px;
  border-radius: 20px;
  letter-spacing: 0.5px;
  margin-left: 12px;
}

/* --- YENİ ÇIKIŞ BUTONU STİLİ --- */
.btn-logout { 
  background-color: #FFCC00; 
  color: #111111; 
  border: none; 
  padding: 8px 20px; 
  border-radius: 8px; 
  cursor: pointer; 
  font-weight: 800;
  transition: all 0.3s ease; 
  margin-left: 25px; 
  box-shadow: 0 4px 10px rgba(255, 204, 0, 0.3); 
}

.btn-logout:hover { 
  background-color: #e6b800; 
  transform: translateY(-2px); 
}

/* --- MEVCUT DİĞER STİLLERİN --- */
.stats-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; margin-bottom: 30px; }
.stat-card { background: white; padding: 20px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); text-align: center; }
.stat-label { display: block; color: #718096; font-size: 14px; margin-bottom: 5px; }
.stat-value { font-size: 28px; font-weight: 800; color: #2d3748; }
.stat-value.green { color: #38a169; }
.stat-value.red { color: #e53e3e; }
.subscriber-list { background: white; border-radius: 12px; padding: 25px; box-shadow: 0 4px 6px rgba(0, 0, 0, 0.05); }
.list-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.title-group { display: flex; align-items: center; gap: 20px; }
.sim-btn { background: #4a5568; color: white; border: none; padding: 8px 15px; border-radius: 8px; cursor: pointer; font-size: 12px; }
.search-box input { padding: 10px 15px; border-radius: 8px; border: 1px solid #e2e8f0; width: 250px; }
.admin-table { width: 100%; border-collapse: collapse; }
.admin-table th { text-align: left; padding: 12px; border-bottom: 2px solid #edf2f7; color: #4a5568; font-weight: 700; }
.admin-table td { padding: 15px 12px; border-bottom: 1px solid #edf2f7; font-size: 14px; }
.state-badge { padding: 4px 10px; border-radius: 20px; font-size: 11px; font-weight: bold; text-transform: uppercase; }
.state-badge.active { background: #c6f6d5; color: #22543d; }
.state-badge.suspended { background: #feebc8; color: #744210; }
.state-badge.debt_restricted { background: #fed7d7; color: #822727; }
.actions { display: flex; gap: 8px; flex-wrap: wrap; }
.btn-action { border: none; padding: 6px 12px; border-radius: 6px; font-size: 11px; cursor: pointer; font-weight: bold; transition: 0.2s; }
.btn-action.active { background: #38a169; color: white; }
.btn-action.suspend { background: #ed8936; color: white; }
.btn-action.restrict { background: #e53e3e; color: white; }
.strategy-badge { padding: 4px 10px; border-radius: 6px; font-size: 11px; font-weight: bold; border: 1px solid; }
.strategy-badge.postpaid { background: #faf5ff; color: #6b46c1; border-color: #d6bcfa; }
.strategy-badge.prepaid { background: #fffaf0; color: #dd6b20; border-color: #fbd38d; }

/* 🚀 YENİ EKLENEN MODAL (AÇILIR PENCERE) STİLLERİ 🚀 */
.modal-overlay {
  position: fixed;
  top: 0; left: 0; right: 0; bottom: 0;
  background-color: rgba(0, 0, 0, 0.6);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
  backdrop-filter: blur(4px); /* Arka planı hafif buzlu cam yapar */
}

.modal-content {
  background: white;
  padding: 30px;
  border-radius: 12px;
  width: 100%;
  max-width: 400px;
  box-shadow: 0 20px 40px rgba(0,0,0,0.2);
}

.modal-content h3 {
  margin-top: 0;
  color: #2d3748;
  margin-bottom: 20px;
  font-weight: 800;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-group label {
  font-weight: 600;
  color: #4a5568;
  font-size: 14px;
}

.form-control {
  width: 100%;
  padding: 12px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  box-sizing: border-box;
  font-family: 'Inter', sans-serif;
  font-size: 14px;
}

.form-control:focus { 
  outline: none; 
  border-color: #3182CE; 
  box-shadow: 0 0 0 3px rgba(49, 130, 206, 0.1);
}

.modal-actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 25px;
}

.btn-cancel {
  background: transparent;
  border: 1px solid #cbd5e0;
  padding: 10px 20px;
  border-radius: 8px;
  cursor: pointer;
  color: #4a5568;
  font-weight: 600;
  transition: 0.2s;
}
.btn-cancel:hover { background: #f7fafc; }

.btn-save {
  background: #3182CE;
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 8px;
  cursor: pointer;
  font-weight: 600;
  transition: 0.2s;
}
.btn-save:hover { background: #2b6cb0; }

.large-modal { max-width: 600px !important; }
.form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 15px; }
.form-control { height: 42px; } /* Seçim kutuları ve yazılar aynı boyda olsun */
.btn-action.delete { background: #e53e3e; color: white; }
.btn-action.delete:hover { background: #c53030; }
.btn-add { background: #38a169; color: white; border: none; padding: 10px 15px; border-radius: 8px; font-weight: bold; cursor: pointer; transition: 0.2s;}
.btn-add:hover { background: #2f855a; }
</style>