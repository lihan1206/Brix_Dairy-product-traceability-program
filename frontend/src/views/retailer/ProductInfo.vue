<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>商品信息管理</span>
          <el-button type="primary" @click="openDialog">
            <el-icon><Plus /></el-icon>
            关联商品
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="qrCode" label="二维码" min-width="150" />
        <el-table-column prop="batchNumber" label="批次号" min-width="180" />
        <el-table-column prop="shelfLocation" label="货架位置" width="180" />
        <el-table-column prop="promotionInfo" label="促销活动" />
        <el-table-column prop="imageUrl" label="产品实拍" width="100">
          <template #default="{ row }">
            <el-image v-if="row.imageUrl" :src="row.imageUrl" :preview-src-list="[row.imageUrl]" fit="cover" style="width: 50px; height: 50px; border-radius: 4px;" />
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="180" />
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" title="关联商品信息" width="600px" @closed="resetForm">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="批次号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="如: BATCH-2024-001" />
        </el-form-item>
        <el-form-item label="货架位置" prop="shelfLocation">
          <el-input v-model="form.shelfLocation" placeholder="如: A区3排2号货架" />
        </el-form-item>
        <el-form-item label="促销活动">
          <el-input v-model="form.promotionInfo" type="textarea" :rows="3" placeholder='如: {"活动":"买二送一"}' />
        </el-form-item>
        <el-form-item label="产品实拍">
          <el-input v-model="form.imageUrl" placeholder="如: /images/retail.png" />
        </el-form-item>
        <el-form-item label="二维码">
          <el-input v-model="form.qrCode" placeholder="留空自动生成" />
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
import { getProductInfoList, createProductInfo } from '@/api'

const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const tableData = ref([])
const formRef = ref(null)

const form = ref({
  batchNumber: '',
  shelfLocation: '',
  promotionInfo: '',
  imageUrl: '',
  qrCode: ''
})

const rules = {
  batchNumber: [
    { required: true, message: '请输入批次号', trigger: 'blur' },
    { pattern: /^BATCH-\d{4,12}-\d{3}$/, message: '需符合 BATCH-日期-序号 格式', trigger: 'blur' }
  ],
  shelfLocation: [
    { required: true, message: '请输入货架位置', trigger: 'blur' },
    { min: 2, message: '位置描述过于简单', trigger: 'blur' }
  ]
}

const openDialog = () => {
  dialogVisible.value = true
}

const resetForm = () => {
  form.value = { batchNumber: '', shelfLocation: '', promotionInfo: '', imageUrl: '', qrCode: '' }
  formRef.value?.resetFields()
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getProductInfoList()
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
    await createProductInfo(form.value)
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
