<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>质检报告管理</span>
          <el-button type="primary" @click="openDialog">
            <el-icon><Plus /></el-icon>
            上传报告
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="batchNumber" label="批次号" min-width="180" />
        <el-table-column prop="microbialIndicators" label="微生物指标" min-width="200" />
        <el-table-column prop="nutritionInfo" label="营养成分" min-width="200" />
        <el-table-column prop="passed" label="是否合格" width="100">
          <template #default="{ row }">
            <el-tag :type="row.passed ? 'success' : 'danger'">
              {{ row.passed ? '合格' : '不合格' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="imageUrl" label="报告图片" width="100">
          <template #default="{ row }">
            <el-image v-if="row.imageUrl" :src="row.imageUrl" :preview-src-list="[row.imageUrl]" fit="cover" style="width: 50px; height: 50px; border-radius: 4px;" />
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180" />
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" title="上传质检报告" width="600px" @closed="resetForm">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
        <el-form-item label="批次号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="如: BATCH-2024-001" />
        </el-form-item>
        <el-form-item label="微生物指标" prop="microbialIndicators">
          <el-input v-model="form.microbialIndicators" type="textarea" :rows="3" placeholder='如: {"菌落总数":"<10CFU/mL"}' />
        </el-form-item>
        <el-form-item label="营养成分" prop="nutritionInfo">
          <el-input v-model="form.nutritionInfo" type="textarea" :rows="3" placeholder='如: {"蛋白质":"3.2g/100mL"}' />
        </el-form-item>
        <el-form-item label="报告图片">
          <el-input v-model="form.imageUrl" placeholder="如: /images/quality.png" />
        </el-form-item>
        <el-form-item label="是否合格">
          <el-switch v-model="form.passed" />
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
import { getQualityReportList, createQualityReport } from '@/api'

const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const tableData = ref([])
const formRef = ref(null)

const form = ref({
  batchNumber: '',
  microbialIndicators: '',
  nutritionInfo: '',
  imageUrl: '',
  passed: true
})

const rules = {
  batchNumber: [
    { required: true, message: '请输入批次号', trigger: 'blur' },
    { pattern: /^BATCH-\d{4,12}-\d{3}$/, message: '需符合 BATCH-日期-序号 格式', trigger: 'blur' }
  ],
  microbialIndicators: [
    { required: true, message: '请输入微生物指标', trigger: 'blur' },
    { min: 5, message: '信息过短，请如实填写', trigger: 'blur' }
  ],
  nutritionInfo: [
    { required: true, message: '请输入营养成分', trigger: 'blur' },
    { min: 5, message: '信息过短，请如实填写', trigger: 'blur' }
  ],
  passed: [{ required: true, message: '请选择是否合格', trigger: 'change' }]
}

const openDialog = () => {
  dialogVisible.value = true
}

const resetForm = () => {
  form.value = { batchNumber: '', microbialIndicators: '', nutritionInfo: '', imageUrl: '', passed: true }
  formRef.value?.resetFields()
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getQualityReportList()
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
    await createQualityReport(form.value)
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
