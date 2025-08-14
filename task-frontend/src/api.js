import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080'
})

export const listTasks = () => api.get('/tasks').then(r => r.data)
export const getTask = (id) => api.get(`/tasks/${id}`).then(r => r.data)
export const createTask = (payload) => api.post('/tasks', payload).then(r => r.data)
export const updateTask = (id, payload) => api.put(`/tasks/${id}`, payload).then(r => r.data)
export const deleteTask = (id) => api.delete(`/tasks/${id}`)

export default api
