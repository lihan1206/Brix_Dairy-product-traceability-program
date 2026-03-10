<template>
  <div class="trace-container">
    <el-card class="search-card">
      <h2 style="text-align: center; margin-bottom: 24px;">🔍 产品溯源查询</h2>
      
      <el-form :model="form" label-width="100px">
        <el-form-item label="二维码">
          <el-input v-model="form.qrCode" placeholder="请输入产品二维码，如: QR20240001" size="large">
            <template #append>
              <el-button type="primary" @click="handleSearch" :loading="loading">
                <el-icon><Search /></el-icon>
                查询
              </el-button>
            </template>
          </el-input>
        </el-form-item>
      </el-form>
    </el-card>
    
    <div v-if="traceData" class="trace-result">
      <el-card class="info-card">
        <template #header>
          <div class="card-header">
            <el-icon><ShoppingBag /></el-icon>
            <span>商品信息</span>
          </div>
        </template>
        <div class="card-content-with-img">
          <el-descriptions :column="2" border style="flex: 1;">
            <el-descriptions-item label="二维码">{{ traceData.productInfo.qrCode }}</el-descriptions-item>
            <el-descriptions-item label="批次号">{{ traceData.productInfo.batchNumber }}</el-descriptions-item>
            <el-descriptions-item label="货架位置">{{ traceData.productInfo.shelfLocation }}</el-descriptions-item>
            <el-descriptions-item label="促销活动">{{ traceData.productInfo.promotionInfo }}</el-descriptions-item>
          </el-descriptions>
          <div v-if="traceData.productInfo.imageUrl" class="side-img">
            <el-image :src="traceData.productInfo.imageUrl" fit="cover" :preview-src-list="[traceData.productInfo.imageUrl]" />
            <div class="img-label">上架实拍</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="info-card" v-if="traceData.production">
        <template #header>
          <div class="card-header">
            <el-icon><OfficeBuilding /></el-icon>
            <span>生产信息</span>
          </div>
        </template>
        <div class="card-content-with-img">
          <el-descriptions :column="2" border style="flex: 1;">
            <el-descriptions-item label="产品名称">{{ traceData.production.productName }}</el-descriptions-item>
            <el-descriptions-item label="生产时间">{{ traceData.production.productionTime }}</el-descriptions-item>
            <el-descriptions-item label="添加剂" :span="2">{{ traceData.production.additives }}</el-descriptions-item>
          </el-descriptions>
          <div v-if="traceData.production.imageUrl" class="side-img">
            <el-image :src="traceData.production.imageUrl" fit="cover" :preview-src-list="[traceData.production.imageUrl]" />
            <div class="img-label">生产线实拍</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="info-card" v-if="traceData.qualityReports && traceData.qualityReports.length">
        <template #header>
          <div class="card-header">
            <el-icon><Document /></el-icon>
            <span>质检报告</span>
          </div>
        </template>
        <div v-for="(report, index) in traceData.qualityReports" :key="index" style="margin-bottom: 24px;">
          <el-tag :type="report.passed ? 'success' : 'danger'" style="margin-bottom: 12px;">
            {{ report.passed ? '✓ 检测合格' : '✗ 检测不合格' }}
          </el-tag>
          <div class="card-content-with-img">
            <el-descriptions :column="1" border style="flex: 1;">
              <el-descriptions-item label="微生物指标">{{ report.microbialIndicators }}</el-descriptions-item>
              <el-descriptions-item label="营养成分">{{ report.nutritionInfo }}</el-descriptions-item>
            </el-descriptions>
            <div v-if="report.imageUrl" class="side-img report-img">
              <el-image :src="report.imageUrl" fit="contain" :preview-src-list="[report.imageUrl]" />
              <div class="img-label">质检报告单</div>
            </div>
          </div>
        </div>
      </el-card>
      
      <el-card class="info-card" v-if="traceData.milkSources && traceData.milkSources.length">
        <template #header>
          <div class="card-header">
            <el-icon><Grape /></el-icon>
            <span>奶源信息</span>
          </div>
        </template>
        <div v-for="(source, index) in traceData.milkSources" :key="index">
           <div class="card-content-with-img">
             <el-table :data="[source]" stripe style="flex: 1;">
               <el-table-column prop="cowNumber" label="奶牛编号" width="120" />
               <el-table-column prop="milkingTime" label="挤奶时间" width="180" />
               <el-table-column prop="testData" label="检测数据" />
             </el-table>
             <div v-if="source.imageUrl" class="side-img">
               <el-image :src="source.imageUrl" fit="cover" :preview-src-list="[source.imageUrl]" />
               <div class="img-label">牧场直采</div>
             </div>
           </div>
        </div>
      </el-card>
      
      <el-card class="info-card" v-if="traceData.transports && traceData.transports.length">
        <template #header>
          <div class="card-header">
            <el-icon><Van /></el-icon>
            <span>运输信息</span>
          </div>
        </template>
        <el-table :data="traceData.transports" stripe>
          <el-table-column prop="vehicleNumber" label="车辆编号" width="120" />
          <el-table-column prop="temperature" label="温度" width="100" />
          <el-table-column prop="departureTime" label="出发时间" width="180" />
          <el-table-column prop="arrivalTime" label="到达时间" width="180" />
        </el-table>
      </el-card>
      
      <el-card class="info-card" v-if="traceData.storages && traceData.storages.length">
        <template #header>
          <div class="card-header">
            <el-icon><Box /></el-icon>
            <span>仓储信息</span>
          </div>
        </template>
        <el-table :data="traceData.storages" stripe>
          <el-table-column prop="temperature" label="温度" width="100" />
          <el-table-column prop="humidity" label="湿度" width="100" />
          <el-table-column prop="recordTime" label="记录时间" width="180" />
        </el-table>
      </el-card>
      
      <el-card class="info-card" v-if="traceData.deliveries && traceData.deliveries.length">
        <template #header>
          <div class="card-header">
            <el-icon><Location /></el-icon>
            <span>配送信息</span>
          </div>
        </template>
        <div v-for="(delivery, index) in traceData.deliveries" :key="index">
           <div class="card-content-with-img">
             <el-table :data="[delivery]" stripe style="flex: 1;">
               <el-table-column prop="recipient" label="签收人" width="120" />
               <el-table-column prop="recipientPhone" label="联系电话" width="130" />
               <el-table-column prop="address" label="配送地址" />
               <el-table-column prop="deliveryTime" label="配送时间" width="180" />
             </el-table>
             <div v-if="delivery.imageUrl" class="side-img">
               <el-image :src="delivery.imageUrl" fit="cover" :preview-src-list="[delivery.imageUrl]" />
               <div class="img-label">配送实拍</div>
             </div>
           </div>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { traceProduct } from '@/api'

const loading = ref(false)
const form = ref({ qrCode: '' })
const traceData = ref(null)

const handleSearch = async () => {
  if (!form.value.qrCode) {
    ElMessage.warning('请输入二维码')
    return
  }
  
  loading.value = true
  try {
    const res = await traceProduct(form.value.qrCode)
    traceData.value = res.data
    ElMessage.success('查询成功')
  } catch (error) {
    traceData.value = null
    console.error(error)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.trace-container {
  max-width: 1200px;
  margin: 0 auto;
}

.search-card {
  margin-bottom: 24px;
}

.trace-result {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.info-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 600;
  font-size: 16px;
}

.card-content-with-img {
  display: flex;
  gap: 20px;
  align-items: flex-start;
}

.side-img {
  width: 200px;
  flex-shrink: 0;
  text-align: center;
}

.side-img .el-image {
  width: 100%;
  height: 150px;
  border-radius: 4px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  cursor: pointer;
}

.report-img .el-image {
  height: 200px;
}

.img-label {
  margin-top: 8px;
  font-size: 12px;
  color: #909399;
}

@media (max-width: 768px) {
  .card-content-with-img {
    flex-direction: column;
  }
  .side-img {
    width: 100%;
  }
}
</style>
