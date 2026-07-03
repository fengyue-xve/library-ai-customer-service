import request from './request'

export function sendMessage(data) {
  return request.post('/chat/send', data)
}
