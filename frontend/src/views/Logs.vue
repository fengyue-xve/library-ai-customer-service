<template>
  <div class="page-block">
    <div class="toolbar">
      <div>
        <h2>AI 调用日志</h2>
        <p>查看智能客服调用记录、知识库命中数和耗时</p>
      </div>
      <el-button @click="loadLogs">刷新</el-button>
    </div>

    <el-table :data="logs" border stripe v-loading="loading">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="question" label="用户问题" min-width="220" show-overflow-tooltip />
      <el-table-column prop="answer" label="AI 回答" min-width="320" show-overflow-tooltip />
      <el-table-column prop="knowledgeCount" label="知识命中" width="100" />
      <el-table-column prop="costTimeMs" label="耗时(ms)" width="100" />
      <el-table-column prop="status" label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'">
            {{ row.status === 1 ? '成功' : '失败' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="时间" width="180" />
    </el-table>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { getAiLogList } from '../api/aiLog'

const logs = ref([])
const loading = ref(false)

onMounted(loadLogs)

async function loadLogs() {
  loading.value = true
  try {
    const res = await getAiLogList()
    logs.value = res.data || []
  } finally {
    loading.value = false
  }
}
</script>
