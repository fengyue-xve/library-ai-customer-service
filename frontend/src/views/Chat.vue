<template>
  <div class="chat-page">
    <section class="conversation-panel">
      <el-button type="primary" class="full-btn" @click="handleCreate">新建会话</el-button>
      <div class="conversation-list">
        <button
          v-for="item in conversations"
          :key="item.id"
          class="conversation-item"
          :class="{ active: item.id === currentConversationId }"
          @click="selectConversation(item.id)"
        >
          <span>{{ item.title || '新对话' }}</span>
          <small>{{ formatTime(item.updateTime || item.createTime) }}</small>
        </button>
      </div>
    </section>

    <section class="chat-panel">
      <div class="message-list" ref="messageBox">
        <div v-if="!currentConversationId" class="empty-state">创建或选择一个会话开始咨询</div>
        <div
          v-for="message in messages"
          :key="message.id || message.createTime"
          class="message-row"
          :class="message.role === 'USER' ? 'from-user' : 'from-ai'"
        >
          <div class="message-bubble">
            <div class="message-role">{{ message.role === 'USER' ? '我' : '图书馆客服' }}</div>
            <div class="message-content">{{ message.content }}</div>
          </div>
        </div>
      </div>
      <div class="input-bar">
        <el-input
          v-model="question"
          type="textarea"
          :rows="3"
          resize="none"
          placeholder="请输入图书馆相关问题，例如：图书逾期了怎么办？"
          @keydown.enter.exact.prevent="handleSend"
        />
        <el-button type="primary" :loading="sending" @click="handleSend">发送</el-button>
      </div>
    </section>
  </div>
</template>

<script setup>
import { nextTick, onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { createConversation, getConversationList, getMessages } from '../api/conversation'
import { sendMessage } from '../api/chat'

const conversations = ref([])
const messages = ref([])
const currentConversationId = ref(null)
const question = ref('')
const sending = ref(false)
const messageBox = ref(null)

onMounted(async () => {
  await loadConversations()
  if (conversations.value.length > 0) {
    await selectConversation(conversations.value[0].id)
  }
})

async function loadConversations() {
  const res = await getConversationList()
  conversations.value = res.data || []
}

async function handleCreate() {
  const res = await createConversation()
  currentConversationId.value = res.data.id
  messages.value = []
  await loadConversations()
}

async function selectConversation(id) {
  currentConversationId.value = id
  const res = await getMessages(id)
  messages.value = res.data || []
  scrollToBottom()
}

async function handleSend() {
  if (!currentConversationId.value) {
    ElMessage.warning('请先创建会话')
    return
  }
  if (!question.value.trim()) {
    ElMessage.warning('请输入问题')
    return
  }

  const content = question.value.trim()
  question.value = ''
  messages.value.push({
    role: 'USER',
    content,
    createTime: new Date().toISOString()
  })
  scrollToBottom()

  sending.value = true
  try {
    const res = await sendMessage({
      conversationId: currentConversationId.value,
      content
    })
    messages.value.push({
      role: 'ASSISTANT',
      content: res.data.answer,
      createTime: new Date().toISOString()
    })
    await loadConversations()
    scrollToBottom()
  } finally {
    sending.value = false
  }
}

function scrollToBottom() {
  nextTick(() => {
    if (messageBox.value) {
      messageBox.value.scrollTop = messageBox.value.scrollHeight
    }
  })
}

function formatTime(value) {
  if (!value) return ''
  return String(value).replace('T', ' ').slice(0, 16)
}
</script>
