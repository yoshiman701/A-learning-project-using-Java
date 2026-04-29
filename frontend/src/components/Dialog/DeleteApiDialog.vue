<script setup lang="ts">
import { ref, type PropType } from 'vue';
import type { userData } from '../../types/DialogType';
import javaTest from '../../service/javaTest';

const props = defineProps({
  cachData: { type: Object as PropType<userData> },
  dialog: { type: Boolean, default: false },
  cachDataType: { type: String, default: '' },
});
const emits = defineEmits<{ (e: 'closeDialog', value?: string): void }>();
const closeDialog = () => {
  emits('closeDialog')
}
const dialog = ref<boolean>(props.dialog);
const deleteData = async () => {
  await javaTest.javadeletedata()
}
</script>
<template>
  <v-dialog v-model="dialog" max-width="500">
    <v-card
      :subtitle="`${isEditing ? 'Update' : 'Create'} your favorite book`"
      :title="`${isEditing ? 'Edit' : 'Add'} a Book`"
    >
      <template v-slot:text>
        <v-row>
          <v-col cols="12">
            <v-text-field
              prepend-icon="mdi-home"
              density="comfortable"
              label="Title"
            ></v-text-field>
          </v-col>

          <v-col cols="12" md="6">
            <v-text-field
              prepend-inner-icon="mdi-home"
              density="compact"
              disabled
              label="Author"
            ></v-text-field>
          </v-col>

          <v-col cols="12" md="6">
            <v-text-field
              density="comfortable"
              hide-details
              append-icon="mdi-home"
              disabled
              label="Author"
            ></v-text-field>
          </v-col>

          <v-col cols="12" md="6">
            <v-text-field
              density="compact"
              append-inner-icon="mdi-home"
              disabled
              label="Author"
            ></v-text-field>
          </v-col>

          <v-col cols="12" md="6">
            <v-number-input
              :max="currentYear"
              :min="1"
              label="Year"
            ></v-number-input>
          </v-col>

          <v-col cols="12" md="6">
            <v-number-input :min="1" label="Pages"></v-number-input>
          </v-col>
        </v-row>
      </template>

      <v-divider></v-divider>

      <v-card-actions class="bg-surface-light">
        <v-btn text="Cancel" variant="plain" @click="closeDialog()"></v-btn>

        <v-spacer></v-spacer>

        <v-btn text="Delete" @click="deleteData"></v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>
<style scoped>
label {
  width: 200px;
}
.login-out * {
  display: block;
  border: 1px solid black;
  margin: 5px;
}
</style>
