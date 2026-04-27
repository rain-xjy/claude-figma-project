import request from './index'

export function getFeaturedArticles(page = 0, size = 10) {
  return request.get('/articles/featured', { params: { page, size } })
}

export function getLatestArticles(limit = 10) {
  return request.get('/articles/latest', { params: { limit } })
}

export function getTrendingArticles(limit = 5) {
  return request.get('/articles/trending', { params: { limit } })
}

export function getArticlesByCategory(categoryId, page = 0, size = 10) {
  return request.get(`/articles/category/${categoryId}`, { params: { page, size } })
}

export function getArticleById(id) {
  return request.get(`/articles/${id}`)
}
