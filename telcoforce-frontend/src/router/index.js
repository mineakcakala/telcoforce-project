import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import Login from '../views/Login.vue' 
import AdminDashboard from '../views/AdminDashboard.vue'
import UserProfile from '../views/UserProfile.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView
    },
    {
      path: '/login', // LOGIN ADRESİNİ DEĞİŞTİRDİK
      name: 'login',
      component: Login
    },
    // 2. YENİ ROTAYI EKLE
    {
      path: '/admin',
      name: 'admin',
      component: AdminDashboard
    },
    { path: '/user', name: 'user', component: UserProfile }
  ]
})

export default router