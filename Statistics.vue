<template>
  <div class="statistics-container">
    <h2>图书统计报表</h2>

    <!-- 图表展示 -->
    <div class="chart-wrapper">
      <h3>图书分类库存统计</h3>
      <div id="book-category-chart" style="width: 100%; height: 400px;"></div>
    </div>

    <!-- 数据表格 -->
    <div class="table-wrapper">
      <h3>分类库存明细</h3>
      <el-table 
        :data="categoryData" 
        border 
        style="width: 100%; margin-top: 10px;"
      >
        <el-table-column 
          prop="category" 
          label="图书分类" 
          align="center" 
          min-width="150"
        ></el-table-column>
        <el-table-column 
          prop="total" 
          label="总数量" 
          align="center" 
          width="120"
        ></el-table-column>
        <el-table-column 
          prop="available" 
          label="可借数量" 
          align="center" 
          width="120"
        ></el-table-column>
        <el-table-column 
          prop="borrowed" 
          label="已借数量" 
          align="center" 
          width="120"
        ></el-table-column>
      </el-table>
    </div>

    <!-- 导出按钮 -->
    <div class="export-btn-wrapper">
      <el-button 
        type="primary" 
        icon="el-icon-download" 
        @click="exportToExcel"
      >
        导出为Excel
      </el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'
import * as XLSX from 'xlsx'

// 图书分类数据
const categoryData = ref([
  { category: '计算机科学', total: 50, available: 35, borrowed: 15 },
  { category: '文学', total: 120, available: 80, borrowed: 40 },
  { category: '历史', total: 75, available: 45, borrowed: 30 },
  { category: '艺术', total: 60, available: 30, borrowed: 30 },
  { category: '经济', total: 80, available: 50, borrowed: 30 }
])

// 页面加载后初始化图表
onMounted(() => {
  initChart()
})

// 初始化图表
const initChart = () => {
  const chartDom = document.getElementById('book-category-chart')
  const myChart = echarts.init(chartDom)
  
  // 图表配置
  const option = {
    title: {
      text: '图书分类库存统计'
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    legend: {
      data: ['总数量', '可借数量', '已借数量']
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: categoryData.value.map(item => item.category)
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        name: '总数量',
        type: 'bar',
        data: categoryData.value.map(item => item.total)
      },
      {
        name: '可借数量',
        type: 'bar',
        data: categoryData.value.map(item => item.available)
      },
      {
        name: '已借数量',
        type: 'bar',
        data: categoryData.value.map(item => item.borrowed)
      }
    ]
  }
  
  myChart.setOption(option)
}

// 导出为Excel
const exportToExcel = () => {
  // 创建工作簿
  const wb = XLSX.utils.book_new()
  
  // 将数据转换为工作表
  const ws = XLSX.utils.json_to_sheet(categoryData.value)
  
  // 添加工作表到工作簿
  XLSX.utils.book_append_sheet(wb, ws, '图书分类统计')
  
  // 生成Excel文件并下载
  XLSX.writeFile(wb, '图书分类统计报表.xlsx')
}
</script>

<style scoped>
.statistics-container {
  padding: 20px;
  background-color: #ffffff;
  min-height: calc(100vh - 40px);
}
.chart-wrapper {
  margin-bottom: 30px;
  padding: 15px;
  background-color: #f5f7fa;
  border-radius: 8px;
}
.table-wrapper {
  margin-bottom: 30px;
}
.export-btn-wrapper {
  text-align: right;
}
h2 {
  color: #303133;
  margin-bottom: 20px;
  font-size: 18px;
}
h3 {
  color: #303133;
  margin-bottom: 15px;
  font-size: 16px;
}
</style>