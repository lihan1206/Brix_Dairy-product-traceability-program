<template>
  <router-view />
</template>

<script setup>
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
  background: linear-gradient(135deg, #f5f7fa 0%, #e8eef5 100%);
  min-height: 100vh;
}

#app {
  min-height: 100vh;
}

/* Global table styles to prevent text wrapping */
.el-table .cell {
  white-space: nowrap !important;
}

.el-table {
  overflow-x: auto;
}
</style>
