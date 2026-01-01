import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
// 引入 Element Plus
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
 
// 创建应用并挂载
createApp(App)
.use(router)
.use(ElementPlus) // 使用 Element Plus
.mount('#app')