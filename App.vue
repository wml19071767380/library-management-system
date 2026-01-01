<script setup>
// 无需引入 HelloWorld 组件，删除默认代码
</script>

<template>
  <!-- 路由出口：所有页面组件都会在这里渲染 -->
  <router-view />
</template>

<style scoped>
/* 可以添加全局通用样式，比如页面背景色 */
body {
  margin: 0;
  padding: 0;
  background-color: #f5f7fa;
}
</style>