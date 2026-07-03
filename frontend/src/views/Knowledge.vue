<template>
  <div class="page-block">
    <div class="toolbar">
      <div>
        <h2>知识库文档</h2>
        <p>维护图书馆客服回答所依据的业务资料</p>
      </div>
      <el-button type="primary" @click="openCreate">新增文档</el-button>
    </div>

    <el-table :data="documents" border stripe v-loading="loading">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="title" label="标题" min-width="180" />
      <el-table-column prop="keywords" label="关键词" min-width="180" />
      <el-table-column prop="status" label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="updateTime" label="更新时间" width="180" />
      <el-table-column label="操作" width="170" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑文档' : '新增文档'" width="680px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="分类ID">
          <el-input-number v-model="form.categoryId" :min="0" />
        </el-form-item>
        <el-form-item label="标题">
          <el-input v-model="form.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="关键词">
          <el-input v-model="form.keywords" placeholder="多个关键词用逗号分隔" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio-button :label="1">启用</el-radio-button>
            <el-radio-button :label="0">禁用</el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="form.content" type="textarea" :rows="8" placeholder="请输入知识库内容" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="handleSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { addDocument, deleteDocument, getDocumentList, updateDocument } from '../api/kbDocument'

const documents = ref([])
const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)

const form = reactive({
  id: null,
  categoryId: 0,
  title: '',
  content: '',
  keywords: '',
  status: 1
})

onMounted(loadDocuments)

async function loadDocuments() {
  loading.value = true
  try {
    const res = await getDocumentList()
    documents.value = res.data || []
  } finally {
    loading.value = false
  }
}

function resetForm() {
  form.id = null
  form.categoryId = 0
  form.title = ''
  form.content = ''
  form.keywords = ''
  form.status = 1
}

function openCreate() {
  resetForm()
  dialogVisible.value = true
}

function openEdit(row) {
  form.id = row.id
  form.categoryId = row.categoryId || 0
  form.title = row.title || ''
  form.content = row.content || ''
  form.keywords = row.keywords || ''
  form.status = row.status ?? 1
  dialogVisible.value = true
}

async function handleSave() {
  if (!form.title || !form.content) {
    ElMessage.warning('标题和内容不能为空')
    return
  }
  saving.value = true
  try {
    const payload = {
      categoryId: form.categoryId,
      title: form.title,
      content: form.content,
      keywords: form.keywords,
      status: form.status
    }
    if (form.id) {
      await updateDocument(form.id, payload)
    } else {
      await addDocument(payload)
    }
    ElMessage.success('保存成功')
    dialogVisible.value = false
    await loadDocuments()
  } finally {
    saving.value = false
  }
}

async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除该知识库文档？', '提示', { type: 'warning' })
  await deleteDocument(id)
  ElMessage.success('删除成功')
  await loadDocuments()
}
</script>
