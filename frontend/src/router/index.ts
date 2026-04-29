import {
  createMemoryHistory,
  createRouter,
  type RouteRecordRaw,
} from 'vue-router';
import { isAuthenticated } from '../common/common';
import JavaTestPage from '../pages/JavaTestPage.vue';
import JavaVehiclePage from '../pages/JavaVehiclePage.vue';

const routes: Array<RouteRecordRaw> = [
  { path: '/javatest', component: JavaTestPage },
  { path: '/javavehicle', component: JavaVehiclePage },
];

const router = createRouter({
  history: createMemoryHistory(),
  routes,
});

router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth && !isAuthenticated()) {
    next('/login'); // 認証が必要だが未ログインの場合
  } else {
    next(); // それ以外は通常遷移
  }
});

export default router;
