<template>
  <section style="margin: 1rem 0;">
    <h2 style="margin-top: 0">Tasks</h2>
    <table border="1" cellpadding="6" cellspacing="0" style="width:100%; border-collapse: collapse;">
      <thead>
        <tr>
          <th>ID</th>
          <th>Title</th>
          <th>Status</th>
          <th>Assignee</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="t in tasks" :key="t.id">
          <td>{{ t.id }}</td>
          <td>{{ t.title }}</td>
          <td>{{ t.status }}</td>
          <td>{{ t.userId ?? '-' }}</td>
          <td>
            <button @click="$emit('edit', t)">Edit</button>
            <button @click="remove(t.id)">Delete</button>
          </td>
        </tr>
      </tbody>
    </table>
  </section>
</template>

<script setup>
import { deleteTask } from '../api'
const props = defineProps({ tasks: { type: Array, default: () => [] } })
const emit = defineEmits(['deleted', 'edit'])

async function remove (id) {
  if (confirm('Delete task #' + id + '?')) {
    await deleteTask(id)
    emit('deleted')
  }
}
</script>
