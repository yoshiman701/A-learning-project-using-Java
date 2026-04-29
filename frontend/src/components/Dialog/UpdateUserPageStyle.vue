<script setup lang="ts">
import { reactive, type PropType } from 'vue';
import type { userDataType } from '../../types/DialogType';

const props = defineProps({
  catchData: { type: Object as PropType<userDataType| undefined> },
});

const user = reactive<userDataType>({
  id: props.catchData?.id ?? 0,
  name: props.catchData?.name ?? "",
  password: props.catchData?.password ?? "",
  auth: props.catchData?.auth ?? "",
});

const emits = defineEmits<{ (e: 'updateData', value?: userDataType | undefined): void }>();
const updateData = () => {
  emits('updateData', user)
}

</script> 
<template>
  <v-card>
    <v-card-text>
      <div>
        <v-text-field
          density="comfortable"
          label="id"
          disabled
          v-model="user.id"
        ></v-text-field>
      </div>
      <div>
        <v-text-field
          density="compact"
          label="name"
          v-model="user.name"
        ></v-text-field>
      </div>
      <div>
        <v-text-field
          density="comfortable"
          hide-details
          label="password"
          v-model="user.password"
        ></v-text-field>
      </div>
      <div>
        <v-text-field
          density="compact"
          disabled
          label="auth"
          v-model="user.auth"
        ></v-text-field>
      </div>
      <div>
        <v-btn @click="updateData">更新する</v-btn>
      </div>
    </v-card-text>
  </v-card>
</template>
