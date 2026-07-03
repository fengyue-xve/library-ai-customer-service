import request from './request'

export function getAiLogList() {
  return request.get('/ai/log/list')
}
