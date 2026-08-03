<script setup>
defineProps({
  remaining: {
    type: Number,
    required: true
  }
})
</script>
<template>
  <div class="rule-panel">
    <h3>抽奖规则</h3>
    <p>每人每天 3 次机会，当前剩余 <b>{{ remaining }}</b> 次。</p>
    <p>奖品按概率随机抽取，祝你好运！</p>
  </div>
</template>
<style scoped>
.rule-panel {
  margin: 20px 0;
  padding: 16px;
  background: #fff;
  border-radius: 14px;
  box-shadow: 0 5px 20px rgba(123, 58, 22, 0.08);
}
.rule-panel h3 { margin: 0 0 6px; }
.rule-panel p { margin: 4px 0; color: #666; }
</style>