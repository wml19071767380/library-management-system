<template>
  <div class="login-container">
    <el-form 
      :model="loginForm" 
      :rules="loginRules" 
      ref="loginFormRef" 
      label-width="80px" 
      class="login-form"
    >
      <h2>系统登录</h2>
      <!-- 手机号输入 -->
      <el-form-item label="手机号" prop="phone">
        <el-input 
          v-model="loginForm.phone" 
          placeholder="请输入11位手机号" 
          clearable
        ></el-input>
      </el-form-item>
      <!-- 验证码输入 -->
      <el-form-item label="验证码" prop="code">
        <el-input 
          v-model="loginForm.code" 
          placeholder="请输入6位验证码" 
          style="width: 60%; margin-right: 10px;"
          clearable
        ></el-input>
        <el-button 
          @click="sendCode" 
          :disabled="countDown > 0"
          type="primary"
        >
          {{ countDown > 0 ? `${countDown}s 后重发` : '发送验证码' }}
        </el-button>
      </el-form-item>
      <!-- 角色选择 -->
      <el-form-item label="用户角色">
        <el-radio-group v-model="loginForm.role">
          <el-radio label="user">普通用户</el-radio>
          <el-radio label="admin">管理员</el-radio>
        </el-radio-group>
      </el-form-item>
      <!-- 登录按钮 -->
      <el-form-item>
        <el-button type="primary" @click="handleLogin" style="width: 100%;">登录</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'

// 路由实例
const router = useRouter()
// 表单ref
const loginFormRef = ref(null)

// 表单数据
const loginForm = reactive({
  phone: '',
  code: '',
  role: 'user'
})

// 表单校验规则
const loginRules = {
  phone: [
    { required: true, message: '手机号不能为空', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号格式', trigger: 'blur' }
  ],
  code: [
    { required: true, message: '验证码不能为空', trigger: 'blur' },
    { pattern: /^\d{6}$/, message: '请输入6位数字验证码', trigger: 'blur' }
  ]
}

// 验证码倒计时
const countDown = ref(0)

// 发送验证码
const sendCode = () => {
  if (!loginForm.phone) {
    ElMessage.error('请先输入手机号')
    return
  }
  countDown.value = 60
  const timer = setInterval(() => {
    countDown.value--
    if (countDown.value === 0) clearInterval(timer)
  }, 1000)
  ElMessage.success('验证码已发送至手机')
}

// 处理登录逻辑
const handleLogin = () => {
  loginFormRef.value.validate((valid) => {
    if (valid) {
      // 模拟生成token并存储
      const token = `mock_token_${Date.now()}`
      localStorage.setItem('token', token)
      localStorage.setItem('role', loginForm.role)
      ElMessage.success('登录成功')
      router.push('/book-query')
    } else {
      ElMessage.error('请填写正确的表单信息')
      return false
    }
  })
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #f5f7fa;
}
.login-form {
  width: 420px;
  padding: 30px;
  background-color: #ffffff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}
h2 {
  text-align: center;
  margin-bottom: 30px;
  color: #303133;
  font-size: 20px;
}
</style>