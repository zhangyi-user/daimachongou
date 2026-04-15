import axios from 'axios'

const apiClient = axios.create({
  baseURL: '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

apiClient.interceptors.response.use(
  response => response,
  error => {
    console.error('API Error:', error)
    return Promise.reject(error)
  }
)

export default {
  getAllPersons(params) {
    return apiClient.get('/persons', { params })
  },
  
  getPersonsList() {
    return apiClient.get('/persons/list')
  },
  
  getPersonById(id) {
    return apiClient.get(`/persons/${id}`)
  },
  
  createPerson(person) {
    return apiClient.post('/persons', person)
  },
  
  updatePerson(id, person) {
    return apiClient.put(`/persons/${id}`, person)
  },
  
  deletePerson(id) {
    return apiClient.delete(`/persons/${id}`)
  },
  
  searchPersons(keyword) {
    return apiClient.get('/persons/search', { params: { keyword } })
  }
}
