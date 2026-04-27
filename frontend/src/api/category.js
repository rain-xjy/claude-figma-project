import request from './index'

export function getAllCategories() {
  return request.get('/categories')
}

export function getCategoryById(id) {
  return request.get(`/categories/${id}`)
}
