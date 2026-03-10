<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>生产加工记录</span>
          <el-button type="primary" @click="openDialog">
            <el-icon><Plus /></el-icon>
            新增生产
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="batchNumber" label="批次号" min-width="180" />
        <el-table-column prop="productName" label="产品名称" min-width="150" />
        <el-table-column prop="additives" label="添加剂" />
        <el-table-column prop="productionTime" label="生产时间" width="180" />
        <el-table-column prop="imageUrl" label="图片" width="100">
          <template #default="{ row }">
            <el-image v-if="row.imageUrl" :src="row.imageUrl" :preview-src-list="[row.imageUrl]" fit="cover" style="width: 50px; height: 50px; border-radius: 4px;" />
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180" />
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" title="新增生产记录" width="600px" @closed="resetForm">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="批次号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="如: BATCH-2024-001" />
        </el-form-item>
        <el-form-item label="产品名称" prop="productName">
          <el-input v-model="form.productName" placeholder="如: 纯牛奶250mL" />
        </el-form-item>
        <el-form-item label="添加剂" prop="additives">
          <el-input v-model="form.additives" type="textarea" :rows="3" placeholder='如: {"维生素D":"适量"}' />
        </el-form-item>
        <el-form-item label="图片链接">
          <el-input v-model="form.imageUrl" placeholder="如: /images/factory.png" />
        </el-form-item>
        <el-form-item label="生产时间" prop="productionTime">
          <el-date-picker v-model="form.productionTime" type="datetime" placeholder="选择时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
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
import { getProductionList, createProduction } from '@/api'

const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const tableData = ref([])
const formRef = ref(null)

const form = ref({
  batchNumber: '',
  productName: '',
  additives: '',
  imageUrl: '',
  productionTime: ''
})

const rules = {
  batchNumber: [
    { required: true, message: '请输入批次号', trigger: 'blur' },
    { pattern: /^BATCH-\d{4,12}-\d{3}$/, message: '需符合 BATCH-日期-序号 格式', trigger: 'blur' }
  ],
  additives: [
    { required: true, message: '请输入添加剂信息', trigger: 'blur' },
    { min: 5, message: '信息过短，请如实填写', trigger: 'blur' }
  ],
  productionTime: [{ required: true, message: '请选择生产时间', trigger: 'change' }],
  productName: [
    { required: true, message: '请输入产品名称', trigger: 'blur' },
    { min: 2, max: 50, message: '长度在 2 到 50 个字符', trigger: 'blur' }
  ]
}

const openDialog = () => {
  dialogVisible.value = true
}

const resetForm = () => {
  form.value = { batchNumber: '', productName: '', additives: '', imageUrl: '', productionTime: '' }
  formRef.value?.resetFields()
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getProductionList()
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
    await createProduction(form.value)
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
