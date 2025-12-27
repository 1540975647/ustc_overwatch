<template>
  <div class="app-layout">
    <header class="header">
      <div class="logo">Overwatch Monitor</div>
      <el-menu mode="horizontal" :router="true" :default-active="$route.path">
        <el-menu-item index="/">Dashboard</el-menu-item>
      </el-menu>
    </header>
    <main class="main-container">
      <router-view></router-view>
    </main>
  </div>
</template>

<script setup>
</script>

<style scoped>
</style>
