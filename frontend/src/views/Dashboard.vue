<template>
  <div class="dashboard-container">
    <el-container>
      <el-header class="header">
        <div class="header-left">
          <h2>🥛 乳制品溯源系统</h2>
        </div>
        <div class="header-right">
          <el-tag type="success">{{ userStore.realName }}</el-tag>
          <el-button type="danger" size="small" @click="handleLogout">退出登录</el-button>
        </div>
      </el-header>
      
      <el-container>
        <el-aside width="220px" class="sidebar">
          <el-menu :default-active="activeMenu" router>
            <el-menu-item index="/dashboard">
              <el-icon><HomeFilled /></el-icon>
              <span>首页</span>
            </el-menu-item>
            
            <el-sub-menu index="farm" v-if="userStore.role === 'FARM' || userStore.role === 'ADMIN'">
              <template #title>
                <el-icon><Grape /></el-icon>
                <span>牧场管理</span>
              </template>
              <el-menu-item index="/farm/milk-source">奶源登记</el-menu-item>
              <el-menu-item index="/farm/transport">运输批次</el-menu-item>
            </el-sub-menu>
            
            <el-sub-menu index="factory" v-if="userStore.role === 'FACTORY' || userStore.role === 'ADMIN'">
              <template #title>
                <el-icon><OfficeBuilding /></el-icon>
                <span>加工厂管理</span>
              </template>
              <el-menu-item index="/factory/production">生产记录</el-menu-item>
              <el-menu-item index="/factory/quality-report">质检报告</el-menu-item>
            </el-sub-menu>
            
            <el-sub-menu index="logistics" v-if="userStore.role === 'LOGISTICS' || userStore.role === 'ADMIN'">
              <template #title>
                <el-icon><Van /></el-icon>
                <span>物流管理</span>
              </template>
              <el-menu-item index="/logistics/storage">仓储监测</el-menu-item>
              <el-menu-item index="/logistics/delivery">配送信息</el-menu-item>
            </el-sub-menu>
            
            <el-menu-item index="/retailer/product" v-if="userStore.role === 'RETAILER' || userStore.role === 'ADMIN'">
              <el-icon><ShoppingCart /></el-icon>
              <span>商品管理</span>
            </el-menu-item>
            
            <el-sub-menu index="consumer" v-if="userStore.role === 'CONSUMER' || userStore.role === 'ADMIN'">
              <template #title>
                <el-icon><User /></el-icon>
                <span>消费者</span>
              </template>
              <el-menu-item index="/consumer/trace">扫码溯源</el-menu-item>
              <el-menu-item index="/consumer/complaint">我的投诉</el-menu-item>
            </el-sub-menu>
            
            <el-menu-item index="/admin/complaints" v-if="userStore.role === 'ADMIN'">
              <el-icon><ChatDotRound /></el-icon>
              <span>投诉管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        
        <el-main class="main-content">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessageBox } from 'element-plus'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const activeMenu = computed(() => route.path)

const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    userStore.clearUserInfo()
    router.push('/login')
  }).catch(() => {})
}
</script>

<style scoped>
.dashboard-container {
  min-height: 100vh;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 0 24px;
}

.header-left h2 {
  margin: 0;
  color: #333;
  font-size: 20px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.sidebar {
  background: #fff;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.05);
  min-height: calc(100vh - 60px);
}

.main-content {
  background: #f5f7fa;
  padding: 24px;
  min-height: calc(100vh - 60px);
}
</style>
