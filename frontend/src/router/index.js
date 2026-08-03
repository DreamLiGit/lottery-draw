import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import RulesView from '../views/RulesView.vue'
import PrizesView from '../views/PrizesView.vue'
import PrizeDetailView from '../views/PrizeDetailView.vue'

const routes = [
  { path: '/', name: 'home', component: HomeView },
  { path: '/rules', name: 'rules', component: RulesView },
  { path: '/prizes', name: 'prizes', component: PrizesView },
  { path: '/prizes/:id', name: 'prize-detail', component: PrizeDetailView }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
