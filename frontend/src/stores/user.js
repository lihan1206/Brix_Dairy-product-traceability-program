import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userId = ref(localStorage.getItem('userId') || '')
  const username = ref(localStorage.getItem('username') || '')
  const role = ref(localStorage.getItem('role') || '')
  const realName = ref(localStorage.getItem('realName') || '')

  const setUserInfo = (userInfo) => {
    token.value = userInfo.token
    userId.value = userInfo.userId
    username.value = userInfo.username
    role.value = userInfo.role
    realName.value = userInfo.realName

    localStorage.setItem('token', userInfo.token)
    localStorage.setItem('userId', userInfo.userId)
    localStorage.setItem('username', userInfo.username)
    localStorage.setItem('role', userInfo.role)
    localStorage.setItem('realName', userInfo.realName)
  }

  const clearUserInfo = () => {
    token.value = ''
    userId.value = ''
    username.value = ''
    role.value = ''
    realName.value = ''

    localStorage.removeItem('token')
    localStorage.removeItem('userId')
    localStorage.removeItem('username')
    localStorage.removeItem('role')
    localStorage.removeItem('realName')
  }

  return {
    token,
    userId,
    username,
    role,
    realName,
    setUserInfo,
    clearUserInfo
  }
})
