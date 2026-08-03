<script setup>
</script>

<template>
  <div class="app-shell">
    <nav class="site-nav">
      <RouterLink to="/" class="nav-link">抽奖首页</RouterLink>
      <RouterLink to="/rules" class="nav-link">抽奖规则</RouterLink>
      <RouterLink to="/prizes" class="nav-link">奖品列表</RouterLink>
    </nav>
    <RouterView />
  </div>
</template>

<style scoped>
.app-shell {
  min-height: 100vh;
}

.site-nav {
  position: sticky;
  top: 0;
  z-index: 10;
  display: flex;
  gap: 8px;
  justify-content: center;
  padding: 14px 16px;
  background: rgba(252, 247, 240, 0.92);
  backdrop-filter: blur(8px);
  border-bottom: 1px solid rgba(30, 30, 36, 0.08);
}

.nav-link {
  padding: 8px 18px;
  border-radius: 999px;
  color: var(--ink);
  text-decoration: none;
  font-weight: 600;
  transition: background 0.15s, color 0.15s;
}

.nav-link:hover {
  background: rgba(214, 40, 40, 0.08);
}

.nav-link.router-link-active {
  background: var(--primary);
  color: #fff;
}
</style>
