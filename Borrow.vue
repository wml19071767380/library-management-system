<template>
  <div class="borrow-container">
    <h2>图书借阅</h2>
    <el-form 
      :model="borrowForm" 
      :rules="borrowRules" 
      ref="borrowFormRef" 
      label-width="100px" 
      class="borrow-form"
    >
      <!-- 图书条码 -->
      <el-form-item label="图书条码" prop="barcode">
        <el-input 
          v-model="borrowForm.barcode" 
          placeholder="请扫描或输入图书条码" 
          clearable
        ></el-input>
      </el-form-item>
      <!-- 用户信息 -->
      <el-form-item label="当前用户">
        <el-input 
          v-model="userInfo" 
          disabled 
          placeholder="用户信息未获取"
        ></el-input>
      </el-form-item>
      <!-- 借阅期限 -->
      <el-form-item label="借阅期限">
        <el-select v-model="borrowForm.days" placeholder="请选择借阅时长">
          <el-option label="7天" value="7"></el-option>
          <el-option label="15天" value="15"></el-option>
          <el-option label="30天" value="30"></el-option>
        </el-select>
      </el-form-item>
      <!-- 操作按钮 -->
      <el-form-item>
        <el-button type="primary" @click="handleBorrow">确认借阅</el-button>
        <el-button @click="resetForm">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 借阅成功提示 -->
    <el-dialog 
      title="借阅成功" 
      v-model="dialogVisible" 
      width="30%"
      center
    >
      <span>图书借阅成功！请在借阅期限内归还。</span>
      <template #footer>
        <el-button type="primary" @click="dialogVisible = false">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

// 表单ref
const borrowFormRef = ref(null)
// 弹窗显示状态
const dialogVisible = ref(false)
// 用户信息
const userInfo = ref('')
// 借阅表单数据
const borrowForm = reactive({
  barcode: '',
  days: '7'
})
// 表单校验规则
const borrowRules = {
  barcode: [
    { required: true, message: '图书条码不能为空', trigger: 'blur' }
  ]
}

// 页面加载时获取用户信息
onMounted(() => {
  const role = localStorage.getItem('role')
  userInfo.value = role === 'admin' ? '管理员账户' : '普通用户账户'
})

// 处理借阅
const handleBorrow = () => {
  borrowFormRef.value.validate((valid) => {
    if (valid) {
      // 模拟借阅接口调用
      dialogVisible.value = true
      ElMessage.success('借阅请求已提交')
    } else {
      ElMessage.error('请填写完整的借阅信息')
      return false
    }
  })
}

// 重置表单
const resetForm = () => {
  borrowFormRef.value.resetFields()
}
</script>

<style scoped>
.borrow-container {
  padding: 20px;
  background-color: #ffffff;
  min-height: calc(100vh - 40px);
}
.borrow-form {
  max-width: 600px;
  padding: 20px;
  background-color: #f5f7fa;
  border-radius: 8px;
  margin: 0 auto;
}
h2 {
  color: #303133;
  margin-bottom: 20px;
  text-align: center;
  font-size: 18px;
}
</style>