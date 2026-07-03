import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Register from '../views/Register.vue'
import MainLayout from '../views/MainLayout.vue'
import Chat from '../views/Chat.vue'
import Knowledge from '../views/Knowledge.vue'
import Logs from '../views/Logs.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/login', component: Login },
    { path: '/register', component: Register },
    {
      path: '/',
      component: MainLayout,
      redirect: '/chat',
      children: [
        { path: 'chat', component: Chat },
        { path: 'knowledge', component: Knowledge },
        { path: 'logs', component: Logs }
      ]
    }
  ]
})

router.beforeEach((to) => {
  const publicPages = ['/login', '/register']
  const token = localStorage.getItem('token')
  if (!publicPages.includes(to.path) && !token) {
    return '/login'
  }
})

export default router
