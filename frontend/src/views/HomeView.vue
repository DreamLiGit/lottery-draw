<script setup>
import { onMounted, ref } from 'vue'
import axios from 'axios'
import PrizeCard from '../components/PrizeCard.vue'
import ResultModal from '../components/ResultModal.vue'
import RulePanel from '../components/RulePanel.vue'

const showRule = ref(false)

const title = ref('我的第一个Vue应用')
const prizes = ref([])
const remainingDraws = ref(0)
const loading = ref(false)
const result = ref(null)
const error = ref('')

async function loadActivity() {
  try {
    error.value = ''
    const { data } = await axios.get('/api/lottery/activity')
    title.value = data.title
    prizes.value = data.prizes
    remainingDraws.value = data.remainingDraws
  } catch {
    error.value = '无法连接后端，请先启动 Spring Boot 服务。'
  }
}

async function draw() {
  if (loading.value || remainingDraws.value <= 0) return
  loading.value = true
  result.value = null
  try {
    const [response] = await Promise.all([
      axios.post('/api/lottery/draw'),
      new Promise(resolve => setTimeout(resolve, 900))
    ])
    const { data } = response
    console.log('中奖奖品：', data.prize)
    remainingDraws.value = data.remainingDraws
    result.value = data
  } catch {
    error.value = '抽奖失败，请稍后再试。'
  } finally {
    loading.value = false
  }
}

async function reset() {
  await axios.post('/api/lottery/reset')
  result.value = null
  await loadActivity()
}

onMounted(loadActivity)
</script>

<template>
  <main class="page">
    <section class="hero">
      <p class="eyebrow">LUCKY DRAW</p>
      <h1>{{ title }}</h1>
      <p>每人每天有 3 次机会，好运就在下一次点击！</p>
    </section>

    <RulePanel :remaining="remainingDraws" />
    <section class="draw-panel" :class="{ 'is-drawing': loading }">
      <button class="reset-button" @click="showRule = !showRule">
        {{ showRule ? '收起规则' : '查看抽奖规则' }}
      </button>
      <p v-if="showRule" class="tips">
        每抽必中！中奖后次数自动减 1，剩余 0 次时按钮不可用。
      </p>
      <div class="draw-count"><span>剩余抽奖次数</span><strong>{{ remainingDraws }}</strong><em>次</em></div>
      <button class="draw-button" :disabled="loading || remainingDraws <= 0" @click="draw">
        {{ loading ? '抽奖中...' : remainingDraws > 0 ? '立即抽奖' : '次数已用完' }}
      </button>
      <p v-if="remainingDraws <= 0" class="tips">
        今日次数已用完，明天再试试吧！
      </p>
      <button class="reset-button" @click="reset">重置示例次数</button>
    </section>

    <p v-if="error" class="error">{{ error }}</p>
    <ResultModal v-if="result" :result="result" @close="result = null" />

    <section class="prize-section" :class="{ 'is-drawing': loading }">
      <h2>奖品列表</h2>
      <p>奖品按概率随机抽取，祝你好运！</p>
      <div class="prize-list">
        <PrizeCard v-for="prize in prizes" :key="prize.id" :prize="prize" />
      </div>
    </section>
  </main>
</template>
