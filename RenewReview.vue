<template>
  <div class="renew-review-container">
    <h2>续借审核</h2>

    <!-- 审核列表 -->
    <el-table 
      :data="reviewList" 
      border 
      style="width: 100%;"
      v-loading="loading"
      empty-text="暂无待审核的续借申请"
    >
      <el-table-column 
        prop="bookName" 
        label="图书名称" 
        align="center" 
        min-width="180"
      ></el-table-column>
      <el-table-column 
        prop="username" 
        label="用户" 
        align="center" 
        width="120"
      ></el-table-column>
      <el-table-column 
        prop="remainingDays" 
        label="剩余时间" 
        align="center" 
        width="120"
      ></el-table-column>
      <el-table-column 
        label="操作" 
        align="center" 
        width="300"
      >
        <template #default="scope">
          <el-button 
            type="success" 
            @click="handleApprove(scope.row)"
            :disabled="scope.row.status !== 'pending'"
          >
            通过
          </el-button>
          <el-button 
            type="danger" 
            @click="handleReject(scope.row)"
            :disabled="scope.row.status !== 'pending'"
          >
            拒绝
          </el-button>
          <el-tag 
            :type="scope.row.status === 'approved' ? 'success' : 'danger'"
            v-if="scope.row.status !== 'pending'"
            style="margin-left: 10px;"
          >
            {{ scope.row.status === 'approved' ? '已通过' : '已拒绝' }}
          </el-tag>
        </template>
      </el-table-column>
    </el-table>

    <!-- 拒绝原因弹窗 -->
    <el-dialog 
      title="拒绝原因" 
      v-model="dialogVisible" 
      width="30%"
      center
    >
      <el-form :model="rejectForm" label-width="80px">
        <el-form-item label="拒绝原因">
          <el-input 
            v-model="rejectForm.reason" 
            type="textarea" 
            placeholder="请输入拒绝原因"
            :rows="3"
          ></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmReject()">确认拒绝</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

// 加载状态
const loading = ref(false)
// 弹窗显示状态
const dialogVisible = ref(false)
// 当前选中的审核项
const currentRow = ref(null)
// 拒绝原因表单
const rejectForm = reactive({
  reason: ''
})
// 审核列表数据
const reviewList = ref([])

// 页面加载时获取审核列表
onMounted(() => {
  fetchReviewList()
})

// 获取审核列表
const fetchReviewList = () => {
  loading.value = true
  // 模拟后端返回数据
  reviewList.value = [
    { id: 1, bookName: '深入理解计算机系统', username: '张三', remainingDays: 3, status: 'pending' },
    { id: 2, bookName: '算法导论', username: '李四', remainingDays: 1, status: 'pending' },
    { id: 3, bookName: 'Vue.js设计与实现', username: '王五', remainingDays: 5, status: 'approved' }
  ]
  loading.value = false
}

// 处理通过审核
const handleApprove = (row) => {
  row.status = 'approved'
  ElMessage.success('审核已通过，已通知用户')
  fetchReviewList()
}

// 处理拒绝审核
const handleReject = (row) => {
  currentRow.value = row
  rejectForm.reason = ''
  dialogVisible.value = true
}

// 确认拒绝
const confirmReject = () => {
  if (!rejectForm.reason) {
    ElMessage.error('请输入拒绝原因')
    return
  }
  currentRow.value.status = 'rejected'
  currentRow.value.rejectReason = rejectForm.reason
  dialogVisible.value = false
  ElMessage.success('已拒绝该续借申请，原因已通知用户')
  fetchReviewList()
}
</script>

<style scoped>
.renew-review-container {
  padding: 20px;
  background-color: #ffffff;
  min-height: calc(100vh - 40px);
}
h2 {
  color: #303133;
  margin-bottom: 20px;
  font-size: 18px;
}
</style>