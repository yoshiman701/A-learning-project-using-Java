<script setup lang="ts">
import { reactive, type PropType } from 'vue';
import type { vehicleData } from '../../types/DialogType';

const props = defineProps({
  catchData: { type: Object as PropType<vehicleData | undefined> },
});
const emits = defineEmits<{
  (e: 'deleteData', value?: vehicleData | undefined): void;
}>();
const deleteData = () => {
  emits('deleteData', vehicle);
};

const vehicle = reactive<vehicleData>({
  vehicle_id: props.catchData?.vehicle_id ?? 0,
  vehicle_name: props.catchData?.vehicle_name ?? '',
  maker_name: props.catchData?.maker_name ?? '',
  update_date: props.catchData?.update_date ?? new Date(),
});
</script>
<template>
  <v-card>
    <v-card-text>
      <div>
        <v-text-field
          prepend-icon="mdi-home"
          density="comfortable"
          label="id"
          disabled
          v-model="vehicle.vehicle_id"
          data-testid="vehicle_id"
        ></v-text-field>
      </div>
      <div>
        <v-text-field
          prepend-inner-icon="mdi-home"
          density="compact"
          label="車名"
          disabled
          v-model="vehicle.vehicle_name"
          data-testid="vehicle_name"
        ></v-text-field>
      </div>
      <div>
        <v-text-field
          density="comfortable"
          hide-details
          append-icon="mdi-home"
          label="メーカー"
          disabled
          v-model="vehicle.maker_name"
          data-testid="maker_name"
        ></v-text-field>
      </div>
      <div>
        <v-btn @click="deleteData">削除する</v-btn>
      </div>
    </v-card-text>
  </v-card>
</template>
