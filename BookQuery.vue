<template>
  <div class="book-query-container">
    <h2>图书查询</h2>

    <!-- 查询表单 -->
    <el-form 
      :model="queryForm" 
      inline 
      class="query-form" 
      label-width="60px"
    >
      <el-form-item label="ISBN">
        <el-input 
          v-model="queryForm.isbn" 
          placeholder="请输入ISBN号" 
          clearable
        ></el-input>
      </el-form-item>
      <el-form-item label="书名">
        <el-input 
          v-model="queryForm.bookName" 
          placeholder="请输入图书名称" 
          clearable
        ></el-input>
      </el-form-item>
      <el-form-item label="作者">
        <el-input 
          v-model="queryForm.author" 
          placeholder="请输入作者姓名" 
          clearable
        ></el-input>
      </el-form-item>
      <el-form-item label="馆藏状态">
        <el-select 
          v-model="queryForm.status" 
          placeholder="全部状态" 
          clearable
        >
          <el-option label="可借阅" value="available"></el-option>
          <el-option label="已借出" value="borrowed"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 图书列表 -->
    <el-table 
      :data="bookList" 
      border 
      style="width: 100%; margin-top: 20px;"
      v-loading="loading"
      empty-text="暂无符合条件的图书数据"
    >
      <el-table-column 
        prop="id" 
        label="图书ID" 
        align="center" 
        width="80"
      ></el-table-column>
      <el-table-column 
        prop="isbn" 
        label="ISBN" 
        align="center" 
        width="180"
      ></el-table-column>
      <el-table-column 
        prop="bookName" 
        label="书名" 
        align="center" 
        min-width="200"
      ></el-table-column>
      <el-table-column 
        prop="author" 
        label="作者" 
        align="center" 
        width="120"
      ></el-table-column>
      <el-table-column 
        prop="availableCount" 
        label="可借数量" 
        align="center" 
        width="100"
      ></el-table-column>
      <el-table-column 
        prop="location" 
        label="馆藏位置" 
        align="center" 
        width="120"
      ></el-table-column>
      <el-table-column 
        prop="status" 
        label="状态" 
        align="center" 
        width="100"
      >
        <template #default="scope">
          <el-tag 
            type="success" 
            v-if="scope.row.status === 'available'"
          >可借阅</el-tag>
          <el-tag 
            type="warning" 
            v-else
          >已借出</el-tag>
        </template>
      </el-table-column>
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

// 查询表单数据
const queryForm = reactive({
  isbn: '',
  bookName: '',
  author: '',
  status: ''
})

// 分页参数
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

// 图书列表数据
const bookList = ref([])

// 模拟的图书数据库
const mockBookDatabase = [
  { id: 1, isbn: '9787111534273', bookName: '深入理解计算机系统', author: '布莱恩特', availableCount: 5, location: 'A区1架', status: 'available' },
  { id: 2, isbn: '9787111602030', bookName: '算法导论', author: '科尔曼', availableCount: 0, location: 'B区2架', status: 'borrowed' },
  { id: 3, isbn: '9787115546081', bookName: 'Vue.js设计与实现', author: '霍春阳', availableCount: 3, location: 'C区3架', status: 'available' },
  { id: 4, isbn: '9787111421900', bookName: 'Java编程思想', author: '埃克尔', availableCount: 2, location: 'D区4架', status: 'available' },
  { id: 5, isbn: '9787111534280', bookName: '代码大全', author: '麦克康奈尔', availableCount: 0, location: 'E区5架', status: 'borrowed' }
]

// 处理查询
const handleQuery = () => {
  loading.value = true
  
  // 根据查询条件过滤模拟数据
  let filteredBooks = [...mockBookDatabase]
  
  // 应用筛选条件
  if (queryForm.isbn) {
    filteredBooks = filteredBooks.filter(book => book.isbn.includes(queryForm.isbn))
   }
   if (queryForm.bookName) {
     filteredBooks = filteredBooks.filter(book => book.bookName.includes(queryForm.bookName))
   }
   if (queryForm.author) {
     filteredBooks = filteredBooks.filter(book => book.author.includes(queryForm.author))
   }
   if (queryForm.status) {
     filteredBooks = filteredBooks.filter(book => book.status === queryForm.status)
   }
   // 模拟分页
   total.value = filteredBooks.length
   const startIndex = (currentPage.value - 1) * pageSize.value
   const endIndex = startIndex + pageSize.value
   bookList.value = filteredBooks.slice(startIndex, endIndex)
   loading.value = false
   ElMessage.success(`查询成功，找到 ${total.value} 本图书`)
 }
 // 重置查询表单
 const resetQuery = () => {
   Object.assign(queryForm, { isbn: '', bookName: '', author: '', status: '' })
   handleQuery()
 }
 // 分页大小改变
 const handleSizeChange = (val) => {
   pageSize.value = val
   handleQuery()
 }
 // 当前页改变
 const handleCurrentChange = (val) => {
   currentPage.value = val
   handleQuery()
 }
 </script>
 <style scoped>
 .book-query-container {
   padding: 20px;
   background-color: #ffffff;
   min-height: calc(100vh - 40px);
 }
 .query-form {
   padding: 15px;
   background-color: #f5f7fa;
   border-radius: 8px;
   margin-bottom: 10px;
 }
 h2 {
   color: #303133;
   margin-bottom: 15px;
   font-size: 18px;
 }
</style>