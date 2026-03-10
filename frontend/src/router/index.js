import { createRouter, createWebHistory } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/',
    component: () => import('@/views/Dashboard.vue'),
    redirect: '/dashboard',
    meta: { requiresAuth: true },
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Home.vue'),
        meta: { requiresAuth: true }
      },
      {
        path: 'farm/milk-source',
        name: 'MilkSource',
        component: () => import('@/views/farm/MilkSource.vue'),
        meta: { requiresAuth: true, role: 'FARM' }
      },
      {
        path: 'farm/transport',
        name: 'Transport',
        component: () => import('@/views/farm/Transport.vue'),
        meta: { requiresAuth: true, role: 'FARM' }
      },
      {
        path: 'factory/production',
        name: 'Production',
        component: () => import('@/views/factory/Production.vue'),
        meta: { requiresAuth: true, role: 'FACTORY' }
      },
      {
        path: 'factory/quality-report',
        name: 'QualityReport',
        component: () => import('@/views/factory/QualityReport.vue'),
        meta: { requiresAuth: true, role: 'FACTORY' }
      },
      {
        path: 'logistics/storage',
        name: 'Storage',
        component: () => import('@/views/logistics/Storage.vue'),
        meta: { requiresAuth: true, role: 'LOGISTICS' }
      },
      {
        path: 'logistics/delivery',
        name: 'Delivery',
        component: () => import('@/views/logistics/Delivery.vue'),
        meta: { requiresAuth: true, role: 'LOGISTICS' }
      },
      {
        path: 'retailer/product',
        name: 'ProductInfo',
        component: () => import('@/views/retailer/ProductInfo.vue'),
        meta: { requiresAuth: true, role: 'RETAILER' }
      },
      {
        path: 'consumer/complaint',
        name: 'Complaint',
        component: () => import('@/views/consumer/Complaint.vue'),
        meta: { requiresAuth: true, role: 'CONSUMER' }
      },
      {
        path: 'admin/complaints',
        name: 'AdminComplaints',
        component: () => import('@/views/admin/Complaints.vue'),
        meta: { requiresAuth: true, role: 'ADMIN' }
      }
    ]
  },
  {
    path: '/consumer/trace',
    name: 'Trace',
    component: () => import('@/views/consumer/Trace.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()

  if (to.meta.requiresAuth && !userStore.token) {
    next('/login')
    return
  }

  // 角色权限校验：如果路由有role要求，且当前用户角色不匹配且不是管理员，则禁止访问
  if (to.meta.role && userStore.role !== to.meta.role && userStore.role !== 'ADMIN') {
    ElMessage.error('权限不足')
    next('/dashboard')
    return
  }

  next()
})

export default router
