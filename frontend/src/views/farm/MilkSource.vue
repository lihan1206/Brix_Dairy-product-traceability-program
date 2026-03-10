<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>奶源信息登记</span>
          <el-button type="primary" @click="openDialog">
            <el-icon><Plus /></el-icon>
            新增奶源
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="cowNumber" label="奶牛编号" min-width="120" />
        <el-table-column prop="milkingTime" label="挤奶时间" min-width="170" />
        <el-table-column prop="testData" label="检测数据" min-width="200" />
        <el-table-column prop="batchNumber" label="批次号" min-width="180" />
        <el-table-column prop="imageUrl" label="图片" width="100">
          <template #default="{ row }">
            <el-image v-if="row.imageUrl" :src="row.imageUrl" :preview-src-list="[row.imageUrl]" fit="cover" style="width: 50px; height: 50px; border-radius: 4px;" />
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180" />
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" title="新增奶源信息" width="600px" @closed="resetForm">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="奶牛编号" prop="cowNumber">
          <el-input v-model="form.cowNumber" placeholder="如: COW-001" />
        </el-form-item>
        <el-form-item label="挤奶时间" prop="milkingTime">
          <el-date-picker v-model="form.milkingTime" type="datetime" placeholder="选择时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
        <el-form-item label="检测数据" prop="testData">
          <el-input v-model="form.testData" type="textarea" :rows="4" placeholder='如: {"蛋白质":"3.2%","脂肪":"3.8%"}' />
        </el-form-item>
        <el-form-item label="图片链接">
          <el-input v-model="form.imageUrl" placeholder="如: /images/farm.png" />
        </el-form-item>
        <el-form-item label="批次号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="如: BATCH-2024-001" />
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
import { getMilkSourceList, createMilkSource } from '@/api'

const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const tableData = ref([])
const formRef = ref(null)

const form = ref({
  cowNumber: '',
  milkingTime: '',
  testData: '',
  imageUrl: '',
  batchNumber: ''
})

const rules = {
  cowNumber: [
    { required: true, message: '请输入奶牛编号', trigger: 'blur' },
    { pattern: /^COW-\d{3,10}$/, message: '格式错误，需以 COW- 开头后跟3-10位数字', trigger: 'blur' }
  ],
  milkingTime: [{ required: true, message: '请选择挤奶时间', trigger: 'change' }],
  testData: [
    { required: true, message: '请输入检测数据', trigger: 'blur' },
    { min: 5, message: '内容过短，请输入详细检测内容', trigger: 'blur' }
  ],
  batchNumber: [
    { required: true, message: '请输入批次号', trigger: 'blur' },
    { pattern: /^BATCH-\d{4,12}-\d{3}$/, message: '格式错误，需符合 BATCH-日期-序号 格式', trigger: 'blur' }
  ]
}

const openDialog = () => {
  dialogVisible.value = true
}

const resetForm = () => {
  form.value = { cowNumber: '', milkingTime: '', testData: '', imageUrl: '', batchNumber: '' }
  formRef.value?.resetFields()
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getMilkSourceList()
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
    await createMilkSource(form.value)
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
