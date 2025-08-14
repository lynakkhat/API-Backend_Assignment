<template>
  <section style="margin: 1rem 0; padding: 1rem; border: 1px solid #ddd; border-radius: 8px;">
    <h2 style="margin-top: 0">{{ form.id ? 'Edit Task' : 'Create Task' }}</h2>
    <form @submit.prevent="submit">
      <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 12px;">
        <label>
          <div>Title</div>
          <input v-model="form.title" required maxlength="200" />
        </label>
        <label>
          <div>Status</div>
          <select v-model="form.status">
            <option value="PENDING">PENDING</option>
            <option value="IN_PROGRESS">IN_PROGRESS</option>
            <option value="COMPLETED">COMPLETED</option>
          </select>
        </label>
        <label style="grid-column: 1 / span 2;">
          <div>Description</div>
          <textarea v-model="form.description" maxlength="1000"></textarea>
        </label>
        <label>
          <div>Assignee (userId)</div>
          <input v-model.number="form.userId" type="number" min="1" placeholder="1 or leave empty" />
        </label>
      </div>
      <div style="margin-top: 12px; display: flex; gap: 8px;">
        <button type="submit">{{ form.id ? 'Update' : 'Create' }}</button>
        <button type="button" v-if="form.id" @click="cancel">Cancel</button>
      </div>
    </form>
  </section>
</template>

<script setup>
import { reactive, watch, toRaw } from 'vue'
import { createTask, updateTask } from '../api'

const props = defineProps({
  editingTask: { type: Object, default: null }
})
const emit = defineEmits(['saved', 'cancel-edit'])

const empty = { title: '', description: '', status: 'PENDING', userId: null }
const form = reactive({ ...empty })

watch(() => props.editingTask, (val) => {
  if (val) Object.assign(form, val)
  else Object.assign(form, empty)
}, { immediate: true })

async function submit () {
  const payload = { title: form.title, description: form.description, status: form.status, userId: form.userId }
  if (form.id) {
    await updateTask(form.id, payload)
  } else {
    await createTask(payload)
  }
  Object.assign(form, empty)
  emit('saved')
}
function cancel () {
  Object.assign(form, empty)
  emit('cancel-edit')
}
</script>
