<template>
  <main style="max-width: 900px; margin: 2rem auto; font-family: system-ui, Arial;">
    <h1>Task Manager</h1>
    <task-form @saved="refresh" :editing-task="editingTask" @cancel-edit="cancelEdit" />
    <hr />
    <task-table :tasks="tasks" @edit="startEdit" @deleted="refresh" />
  </main>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { listTasks } from './api'
import TaskTable from './components/TaskTable.vue'
import TaskForm from './components/TaskForm.vue'

const tasks = ref([])
const editingTask = ref(null)

async function refresh () {
  tasks.value = await listTasks()
}
function startEdit (task) {
  editingTask.value = { ...task }
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
function cancelEdit () {
  editingTask.value = null
}
onMounted(refresh)
</script>
