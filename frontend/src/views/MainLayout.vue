<template>
  <el-container class="app-shell">
    <el-aside width="220px" class="sidebar">
      <div class="brand">
        <div class="brand-mark">AI</div>
        <div>
          <div class="brand-title">图书馆客服</div>
          <div class="brand-subtitle">智能问答后台</div>
        </div>
      </div>
      <el-menu router :default-active="$route.path" class="nav-menu">
        <el-menu-item index="/chat">智能问答</el-menu-item>
        <el-menu-item index="/knowledge">知识库管理</el-menu-item>
        <el-menu-item index="/logs">调用日志</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="topbar">
        <div class="page-name">{{ pageName }}</div>
        <div class="user-area">
          <span>{{ nickname }}</span>
          <el-button size="small" @click="logout">退出</el-button>
        </div>
      </el-header>
      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
const nickname = localStorage.getItem('nickname') || '读者'

const pageName = computed(() => {
  if (route.path.includes('knowledge')) return '知识库管理'
  if (route.path.includes('logs')) return 'AI 调用日志'
  return '智能问答'
})

function logout() {
  localStorage.clear()
  router.push('/login')
}
</script>
