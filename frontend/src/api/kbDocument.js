import request from './request'

export function getDocumentList() {
  return request.get('/kb/document/list')
}

export function addDocument(data) {
  return request.post('/kb/document', data)
}

export function updateDocument(id, data) {
  return request.put(`/kb/document/${id}`, data)
}

export function deleteDocument(id) {
  return request.delete(`/kb/document/${id}`)
}
