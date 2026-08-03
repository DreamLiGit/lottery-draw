<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRoute } from 'vue-router'
import axios from 'axios'
import PrizeCard from '../components/PrizeCard.vue'

const route = useRoute()
const prizes = ref([])
const loading = ref(true)
const error = ref('')

const prize = computed(() =>
  prizes.value.find(p => p.id === Number(route.params.id))
)

async function loadPrizes() {
  try {
    const { data } = await axios.get('/api/lottery/activity')
    prizes.value = data.prizes
  } catch {
    error.value = '无法连接后端，请先启动 Spring Boot 服务。'
  } finally {
    loading.value = false
  }
}

onMounted(loadPrizes)
</script>

<template>
  <main class="page">
    <section class="hero">
      <p class="eyebrow">PRIZE DETAIL</p>
      <h1>奖品详情</h1>
      <p>当前奖品 ID：{{ route.params.id }}</p>
    </section>

    <p v-if="loading" class="tips">加载中...</p>
    <p v-if="error" class="error">{{ error }}</p>
    <p v-if="!loading && !prize" class="error">没有找到这个奖品。</p>

    <div v-if="prize" class="prize-list detail-card">
      <PrizeCard :prize="prize" />
    </div>

    <RouterLink class="back-link" to="/prizes">返回奖品列表</RouterLink>
  </main>
</template>

<style scoped>
.prize-list.detail-card {
  display: block;
  max-width: 460px;
}

.back-link {
  display: inline-block;
  margin-top: 24px;
  padding: 10px 18px;
  border-radius: 999px;
  background: var(--primary);
  color: #fff;
  text-decoration: none;
  font-weight: 600;
}
</style>
