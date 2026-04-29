import { createApp } from 'vue';
import { createPinia } from 'pinia';
import './style.css';
import App from './App.vue';
import ToastPlugin from 'vue-toast-notification';
import 'vue-toast-notification/dist/theme-bootstrap.css';
import { vuetify } from './plugin/vuetify';
import router from './router';

createApp(App)
  .use(router)
  .use(ToastPlugin)
  .use(vuetify)
  .use(createPinia())
  .mount('#app');
