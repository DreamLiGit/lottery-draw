<script setup>
import { onMounted, ref } from 'vue'
import axios from 'axios'
import PrizeCard from '../components/PrizeCard.vue'

const prizes = ref([])
const loading = ref(true)
const error = ref('')

async function loadPrizes() {

    try {
        error.value=''
        const { data } = await axios.get('/api/lottery/activity')
        prizes.value = data.prizes
        
    } catch {
        error.value = '无法连接后端，请先启动 Spring Boot 服务。'
        
    }finally{
        loading.value=false;
    }
}

onMounted(loadPrizes)
</script>

<template>
    <main class="page">
         <section class="hero">
            <p class="eyebrow">PRIZE LIST</p>
            <h1>奖品列表</h1>
            <p>所有奖品都在这，概率越大越容易抽到。</p>
         </section>

          <p v-if="error" class="error">{{ error }}</p>
          <p v-if="loading" class="tips">加载中...</p>
         <section class="prize-section">
            <div class="prize-list">
                <RouterLink
                    v-for="prize in prizes"
                    :key="prize.id"
                    :to="`/prizes/${prize.id}`"
                    class="prize-link"
                >
                    <PrizeCard :prize="prize" />
                </RouterLink>
            </div>
         </section>
    </main>

</template>

<style scoped>
.prize-link {
  display: block;
  text-decoration: none;
  color: inherit;
}
</style>
