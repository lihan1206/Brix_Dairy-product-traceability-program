<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>仓储环境监测</span>
          <el-button type="primary" @click="openDialog">
            <el-icon><Plus /></el-icon>
            新增监测
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="batchNumber" label="批次号" min-width="180" />
        <el-table-column prop="temperature" label="温度" width="100" />
        <el-table-column prop="humidity" label="湿度" width="100" />
        <el-table-column prop="recordTime" label="记录时间" width="180" />
        <el-table-column prop="createdAt" label="创建时间" width="180" />
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" title="新增监测数据" width="600px" @closed="resetForm">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="批次号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="如: BATCH-2024-001" />
        </el-form-item>
        <el-form-item label="温度" prop="temperature">
          <el-input v-model="form.temperature" placeholder="如: 4°C" />
        </el-form-item>
        <el-form-item label="湿度" prop="humidity">
          <el-input v-model="form.humidity" placeholder="如: 60%" />
        </el-form-item>
        <el-form-item label="记录时间" prop="recordTime">
          <el-date-picker v-model="form.recordTime" type="datetime" placeholder="选择时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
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
import { getStorageList, createStorage } from '@/api'

const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const tableData = ref([])
const formRef = ref(null)

const form = ref({
  batchNumber: '',
  temperature: '',
  humidity: '',
  recordTime: ''
})

const rules = {
  batchNumber: [
    { required: true, message: '请输入批次号', trigger: 'blur' },
    { pattern: /^BATCH-\d{4,12}-\d{3}$/, message: '需符合 BATCH-日期-序号 格式', trigger: 'blur' }
  ],
  temperature: [
    { required: true, message: '请输入温度', trigger: 'blur' },
    { pattern: /^-?\d+(\.\d+)?(℃|C)$/, message: '如: 4℃', trigger: 'blur' }
  ],
  humidity: [
    { required: true, message: '请输入湿度', trigger: 'blur' },
    { pattern: /^\d+(\.\d+)?%$/, message: '如: 85%', trigger: 'blur' }
  ],
  recordTime: [{ required: true, message: '请选择记录时间', trigger: 'change' }]
}

const openDialog = () => {
  dialogVisible.value = true
}

const resetForm = () => {
  form.value = { batchNumber: '', temperature: '', humidity: '', recordTime: '' }
  formRef.value?.resetFields()
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getStorageList()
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
    await createStorage(form.value)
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
