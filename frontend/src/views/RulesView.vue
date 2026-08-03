<script setup>
import { onMounted, ref } from 'vue'
import axios from 'axios'
import RulePanel from '../components/RulePanel.vue'

const remaining = ref(0)

async function loadActivity() {
  try {
    const { data } = await axios.get('/api/lottery/activity')
    remaining.value = data.remainingDraws
  } catch {
    remaining.value = 0
  }
}

onMounted(loadActivity)
</script>

<template>
  <main class="page">
    <section class="hero">
      <p class="eyebrow">HOW IT WORKS</p>
      <h1>抽奖规则</h1>
      <p>先了解规则，再回首页碰碰运气。</p>
    </section>

    <RulePanel :remaining="remaining" />

    <RouterLink class="back-link" to="/">返回抽奖首页</RouterLink>
  </main>
</template>

<style scoped>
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
