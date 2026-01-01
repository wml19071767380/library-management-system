<template>
  <div class="operation-log-container">
    <h2>操作日志</h2>

    <!-- 筛选表单 -->
    <el-form 
      :model="filterForm" 
      inline 
      class="filter-form" 
      label-width="80px"
    >
      <el-form-item label="操作人">
        <el-input 
          v-model="filterForm.operator" 
          placeholder="请输入操作人姓名" 
          clearable
        ></el-input>
      </el-form-item>
      <el-form-item label="操作类型">
        <el-select 
          v-model="filterForm.type" 
          placeholder="请选择操作类型" 
          clearable
        >
          <el-option label="登录" value="login"></el-option>
          <el-option label="借书" value="borrow"></el-option>
          <el-option label="还书" value="return"></el-option>
          <el-option label="续借" value="renew"></el-option>
          <el-option label="审核" value="review"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="操作时间">
        <el-date-picker
          v-model="filterForm.dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          value-format="YYYY-MM-DD"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleFilter">查询</el-button>
        <el-button @click="resetFilter">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 日志列表 -->
    <el-table 
      :data="logList" 
      border 
      style="width: 100%; margin-top: 20px;"
      v-loading="loading"
      empty-text="暂无操作日志"
    >
      <el-table-column 
        prop="operator" 
        label="操作人" 
        align="center" 
        width="120"
      ></el-table-column>
      <el-table-column 
        prop="type" 
        label="操作类型" 
        align="center" 
        width="120"
      >
        <template #default="scope">
          <el-tag 
            :type="getTagType(scope.row.type)"
          >{{ getTagLabel(scope.row.type) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column 
        prop="description" 
        label="操作描述" 
        align="center" 
        min-width="200"
      ></el-table-column>
      <el-table-column 
        prop="result" 
        label="操作结果" 
        align="center" 
        width="120"
      >
        <template #default="scope">
          <el-tag 
            :type="scope.row.result === 'success' ? 'success' : 'danger'"
          >{{ scope.row.result === 'success' ? '成功' : '失败' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column 
        prop="timestamp" 
        label="操作时间" 
        align="center" 
        width="180"
      ></el-table-column>
    </el-table>

    <!-- 分页组件 -->
    <el-pagination
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
      :current-page="currentPage"
      :page-sizes="[10, 20, 50]"
      :page-size="pageSize"
      layout="total, sizes, prev, pager, next, jumper"
      :total="total"
      style="margin-top: 20px; text-align: right;"
    >
    </el-pagination>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'

// 加载状态
const loading = ref(false)
// 分页参数
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
// 筛选表单数据
const filterForm = reactive({
  operator: '',
  type: '',
  dateRange: []
})
// 日志列表数据
const logList = ref([])

// 模拟的操作日志数据库
const mockLogDatabase = [
  { id: 1, operator: '张三', type: 'login', description: '用户登录系统', result: 'success', timestamp: '2023-10-01 09:30:25' },
  { id: 2, operator: '李四', type: 'borrow', description: '借阅《深入理解计算机系统》', result: 'success', timestamp: '2023-10-01 10:15:42' },
  { id: 3, operator: '王五', type: 'return', description: '归还《算法导论》', result: 'success', timestamp: '2023-10-01 11:20:15' },
  { id: 4, operator: '管理员', type: 'review', description: '审核用户李四的续借申请', result: 'success', timestamp: '2023-10-01 14:05:33' },
  { id: 5, operator: '赵六', type: 'renew', description: '申请续借《Vue.js设计与实现》', result: 'success', timestamp: '2023-10-01 15:40:50' },
  { id: 6, operator: '李四', type: 'borrow', description: '尝试借阅《代码大全》', result: 'failure', timestamp: '2023-10-01 16:10:12' },
  { id: 7, operator: '张三', type: 'login', description: '用户登录系统', result: 'success', timestamp: '2023-10-02 09:05:17' },
  { id: 8, operator: '管理员', type: 'review', description: '审核用户赵六的续借申请', result: 'failure', timestamp: '2023-10-02 10:30:45' },
  { id: 9, operator: '王五', type: 'borrow', description: '借阅《Java编程思想》', result: 'success', timestamp: '2023-10-02 11:15:28' },
  { id: 10, operator: '赵六', type: 'return', description: '归还《Vue.js设计与实现》', result: 'success', timestamp: '2023-10-02 14:55:39' }
 ]
 // 页面加载时获取日志列表
 const fetchLogList = () => {
   loading.value = true
   
   // 根据筛选条件过滤模拟数据
   let filteredLogs = [...mockLogDatabase]
   
   // 应用筛选条件
   if (filterForm.operator) {
     filteredLogs = filteredLogs.filter(log => log.operator.includes(filterForm.operator))
   }
   if (filterForm.type) {
     filteredLogs = filteredLogs.filter(log => log.type === filterForm.type)
   }
   if (filterForm.dateRange && filterForm.dateRange.length === 2) {
     const [startDate, endDate] = filterForm.dateRange
     filteredLogs = filteredLogs.filter(log => {
       const logDate = log.timestamp.split(' ')[0]
       return logDate >= startDate && logDate <= endDate
     })
   }
   // 模拟分页
   total.value = filteredLogs.length
   const startIndex = (currentPage.value - 1) * pageSize.value
   const endIndex = startIndex + pageSize.value
   logList.value = filteredLogs.slice(startIndex, endIndex)
   loading.value = false
   ElMessage.success(`查询成功，找到 ${total.value} 条日志`)
 }
 // 处理查询
 const handleFilter = () => {
   currentPage.value = 1 // 重置到第一页
   fetchLogList()
 }
 // 重置查询表单
 const resetFilter = () => {
   Object.assign(filterForm, { operator: '', type: '', dateRange: [] })
   currentPage.value = 1 // 重置到第一页
   fetchLogList()
 }
 // 分页大小改变
 const handleSizeChange = (val) => {
   pageSize.value = val
   fetchLogList()
 }
 // 当前页改变
 const handleCurrentChange = (val) => {
   currentPage.value = val
   fetchLogList()
 }
 // 根据操作类型获取标签类型
 const getTagType = (type) => {
   const typeMap = {
     'login': 'info',
     'borrow': 'primary',
     'return': 'success',
     'renew': 'warning',
     'review': 'danger'
   }
   return typeMap[type] || 'info'
 }
 // 根据操作类型获取标签显示文字
 const getTagLabel = (type) => {
   const labelMap = {
     'login': '登录',
     'borrow': '借书',
     'return': '还书',
     'renew': '续借',
     'review': '审核'
   }
   return labelMap[type] || '未知'
 }
 </script>
 <style scoped>
 .operation-log-container {
   padding: 20px;
   background-color: #ffffff;
   min-height: calc(100vh - 40px);
 }
 .filter-form {
   padding: 15px;
   background-color: #f5f7fa;
   border-radius: 8px;
   margin-bottom: 10px;
 }
 h2 {
   color: #303133;
   margin-bottom: 20px;
   font-size: 18px;
 }
 </style>