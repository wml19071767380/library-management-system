import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import BookQuery from '../views/BookQuery.vue'
import Borrow from '../views/Borrow.vue'
import RenewReview from '../views/RenewReview.vue'
import Statistics from '../views/Statistics.vue'
import OperationLog from '../views/OperationLog.vue'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/book-query',
    name: 'BookQuery',
    component: BookQuery,
    meta: { requiresAuth: true }
  },
  {
    path: '/borrow',
    name: 'Borrow',
    component: Borrow,
    meta: { requiresAuth: true }
  },
  {
    path: '/RenewReview',
    name: 'RenewReview',
    component: RenewReview,
    meta: { requiresAuth: true }
  },
  {
    path: '/Statistics',
    name: 'Statistics',
    component: Statistics,
    meta: { requiresAuth: true }
  },
  {
    path: '/OperationLog',
    name: 'OperationLog',
    component: OperationLog,
    meta: { requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

// 路由守卫，验证登录状态
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token');
  if (to.meta.requiresAuth && !token) {
    next('/login');
  } else {
    next();
  }
});

export default router