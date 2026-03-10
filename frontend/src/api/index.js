import request from '@/utils/request'

export const login = (data) => {
  return request.post('/auth/login', data)
}

export const getMilkSourceList = () => {
  return request.get('/farm/milk-source')
}

export const createMilkSource = (data) => {
  return request.post('/farm/milk-source', data)
}

export const getTransportList = () => {
  return request.get('/farm/transport')
}

export const createTransport = (data) => {
  return request.post('/farm/transport', data)
}

export const getProductionList = () => {
  return request.get('/factory/production')
}

export const createProduction = (data) => {
  return request.post('/factory/production', data)
}

export const getQualityReportList = () => {
  return request.get('/factory/quality-report')
}

export const createQualityReport = (data) => {
  return request.post('/factory/quality-report', data)
}

export const getStorageList = () => {
  return request.get('/logistics/storage')
}

export const createStorage = (data) => {
  return request.post('/logistics/storage', data)
}

export const getDeliveryList = () => {
  return request.get('/logistics/delivery')
}

export const createDelivery = (data) => {
  return request.post('/logistics/delivery', data)
}

export const getProductInfoList = () => {
  return request.get('/retailer/product')
}

export const createProductInfo = (data) => {
  return request.post('/retailer/product', data)
}

export const getComplaintList = () => {
  return request.get('/consumer/complaint')
}

export const createComplaint = (data) => {
  return request.post('/consumer/complaint', data)
}

export const getAllComplaints = () => {
  return request.get('/consumer/complaint/all')
}

export const replyComplaint = (id, reply) => {
  return request.put(`/consumer/complaint/${id}/reply`, { reply })
}

export const traceProduct = (qrCode) => {
  return request.get(`/trace/${qrCode}`)
}
