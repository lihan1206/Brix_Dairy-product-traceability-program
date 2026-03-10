<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>配送信息管理</span>
          <el-button type="primary" @click="openDialog">
            <el-icon><Plus /></el-icon>
            新增配送
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column prop="batchNumber" label="批次号" min-width="180" />
        <el-table-column prop="recipient" label="签收人" min-width="150" />
        <el-table-column prop="recipientPhone" label="联系电话" min-width="130" />
        <el-table-column prop="address" label="配送地址" />
        <el-table-column prop="imageUrl" label="现场图片" width="100">
          <template #default="{ row }">
            <el-image v-if="row.imageUrl" :src="row.imageUrl" :preview-src-list="[row.imageUrl]" fit="cover" style="width: 50px; height: 50px; border-radius: 4px;" />
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="deliveryTime" label="配送时间" width="180" />
      </el-table>
    </el-card>
    
    <el-dialog v-model="dialogVisible" title="新增配送信息" width="600px" @closed="resetForm">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="批次号" prop="batchNumber">
          <el-input v-model="form.batchNumber" placeholder="如: BATCH-2024-001" />
        </el-form-item>
        <el-form-item label="签收人" prop="recipient">
          <el-input v-model="form.recipient" placeholder="如: 北京超市A" />
        </el-form-item>
        <el-form-item label="联系电话" prop="recipientPhone">
          <el-input v-model="form.recipientPhone" placeholder="如: 010-12345678" />
        </el-form-item>
        <el-form-item label="配送地址" prop="address">
          <el-input v-model="form.address" type="textarea" :rows="2" placeholder="详细地址" />
        </el-form-item>
        <el-form-item label="现场图片">
          <el-input v-model="form.imageUrl" placeholder="如: /images/delivery.png" />
        </el-form-item>
        <el-form-item label="配送时间" prop="deliveryTime">
          <el-date-picker v-model="form.deliveryTime" type="datetime" placeholder="选择时间" style="width: 100%" value-format="YYYY-MM-DD HH:mm:ss" />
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
import { getDeliveryList, createDelivery } from '@/api'

const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const tableData = ref([])
const formRef = ref(null)

const form = ref({
  batchNumber: '',
  recipient: '',
  recipientPhone: '',
  address: '',
  imageUrl: '',
  deliveryTime: ''
})

const rules = {
  batchNumber: [
    { required: true, message: '请输入批次号', trigger: 'blur' },
    { pattern: /^BATCH-\d{4,12}-\d{3}$/, message: '需符合 BATCH-日期-序号 格式', trigger: 'blur' }
  ],
  recipient: [
    { required: true, message: '请输入签收人', trigger: 'blur' },
    { min: 2, message: '姓名过短', trigger: 'blur' }
  ],
  recipientPhone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  address: [
    { required: true, message: '请输入配送地址', trigger: 'blur' },
    { min: 5, message: '地址信息过短', trigger: 'blur' }
  ],
  deliveryTime: [{ required: true, message: '请选择配送时间', trigger: 'change' }]
}

const openDialog = () => {
  dialogVisible.value = true
}

const resetForm = () => {
  form.value = { batchNumber: '', recipient: '', recipientPhone: '', address: '', imageUrl: '', deliveryTime: '' }
  formRef.value?.resetFields()
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getDeliveryList()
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
    await createDelivery(form.value)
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
