<script setup lang="ts">
import { ref } from 'vue';

const props = defineProps({
  dialog: { type: Boolean, default: false },
  dialogTitle: { type: String, default: '詳細データ' },
});
const emits = defineEmits<{ (e: 'closeDialog', value?: string): void }>();
const closeDialog = () => {
  emits('closeDialog');
};
const dialog = ref<boolean>(props.dialog);
</script>
<template>
  <v-dialog v-model="dialog" max-width="500" @click:outside="closeDialog()">
    <v-card :subtitle="``" :title="props.dialogTitle"></v-card>
    <v-card>
      <div class="slot-size">
        <slot></slot>
      </div>
      <v-divider></v-divider>
      <v-card-actions class="bg-surface-light">
        <v-btn text="Cancel" variant="plain" @click="closeDialog()"></v-btn>

        <v-spacer></v-spacer>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>
<style scoped>
.slot-size {
  height: 400px;
}
</style>
