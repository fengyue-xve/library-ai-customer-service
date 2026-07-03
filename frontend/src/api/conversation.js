import request from './request'

export function createConversation() {
  return request.post('/conversation')
}

export function getConversationList() {
  return request.get('/conversation/list')
}

export function updateConversationTitle(id, title) {
  return request.put(`/conversation/${id}`, null, { params: { title } })
}

export function deleteConversation(id) {
  return request.delete(`/conversation/${id}`)
}

export function getMessages(conversationId) {
  return request.get(`/conversation/${conversationId}/messages`)
}
