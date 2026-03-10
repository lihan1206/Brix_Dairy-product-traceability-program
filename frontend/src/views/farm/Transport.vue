<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>运输批次信息</span>
          <el-button type="primary" @click="openDialog">
            <el-icon><Plus /></el-icon>
            新增运输
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="batchNumber" label="批次号" min-width="180" />
        <el-table-column prop="vehicleNumber" label="车辆编号" min-width="120" />
        <el-table-column prop="temperature" label="冷链温度" width="100" />
        <el-table-column prop="departureTime" label="出发时间" width="180" />
        <el-table-column prop="arrivalTime" label="到达时间" width="180" />
        <el-table-column prop="createdAt" label="创建时间" width="180" />
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" title="新增运输信息" width="600px" @closed="resetForm">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="批次号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="如: BATCH-2024-001" />
        </el-form-item>
        <el-form-item label="车辆编号" prop="vehicleNumber">
          <el-input v-model="form.vehicleNumber" placeholder="如: 京A-12345" />
        </el-form-item>
        <el-form-item label="冷链温度" prop="temperature">
          <el-input v-model="form.temperature" placeholder="如: 4°C" />
        </el-form-item>
        <el-form-item label="出发时间" prop="departureTime">
          <el-date-picker v-model="form.departureTime" type="datetime" placeholder="选择时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
        <el-form-item label="到达时间" prop="arrivalTime">
          <el-date-picker v-model="form.arrivalTime" type="datetime" placeholder="选择时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">提交</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getTransportList, createTransport } from '@/api'

const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const tableData = ref([])
const formRef = ref(null)

const form = ref({
  batchNumber: '',
  vehicleNumber: '',
  temperature: '',
  departureTime: '',
  arrivalTime: ''
})

const rules = {
  batchNumber: [
    { required: true, message: '请输入批次号', trigger: 'blur' },
    { pattern: /^BATCH-\d{4,12}-\d{3}$/, message: '需符合 BATCH-日期-序号 格式', trigger: 'blur' }
  ],
  vehicleNumber: [
    { required: true, message: '请输入车辆编号', trigger: 'blur' },
    { pattern: /^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁使领][A-Z][A-HJ-NP-Z0-9]{4,5}[A-HJ-NP-Z0-9挂学警港澳]$/, message: '请输入有效的车牌号', trigger: 'blur' }
  ],
  temperature: [
    { required: true, message: '请输入冷链温度', trigger: 'blur' },
    { pattern: /^-?\d+(\.\d+)?(℃|C)$/, message: '格式错误，如: -18.5℃', trigger: 'blur' }
  ],
  departureTime: [{ required: true, message: '请选择出发时间', trigger: 'change' }],
  arrivalTime: [{ required: true, message: '请选择到达时间', trigger: 'change' }]
}

const openDialog = () => {
  dialogVisible.value = true
}

const resetForm = () => {
  form.value = { batchNumber: '', vehicleNumber: '', temperature: '', departureTime: '', arrivalTime: '' }
  formRef.value?.resetFields()
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getTransportList()
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  submitting.value = true
  try {
    await createTransport(form.value)
    ElMessage.success('添加成功')
    dialogVisible.value = false
    fetchData()
  } catch (error) {
    console.error(error)
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.page-container {
  max-width: 1200px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
