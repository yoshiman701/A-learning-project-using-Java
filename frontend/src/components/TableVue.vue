<script setup lang="ts">
import type { PropType } from 'vue';
import { ref } from 'vue';
import type { titleData, userDataType, vehicleData } from '../types/DialogType';
import { isTemplateSpan } from 'typescript';

const selectedVehicle = ref<vehicleData>({
  vehicle_id: 0,
  vehicle_name: '',
  maker_name: '',
  update_date: new Date(),
});
const selectedItem = ref({ id: 0, name: '', password: '', auth: '' });

const props = defineProps({
  result: {
    type: Array as PropType<
      Array<userDataType> | Array<titleData> | Array<vehicleData>
    >,
    default: () => [{ id: '', name: '', password: '', auth: '' }],
  },
  headers: {
    type: Array as PropType<Array<titleData>>,
    default: () => [{ title: '', key: '', align: '', sortable: false }],
  },
  action: { type: Boolean, def1ault: true },
});

const emits = defineEmits(['getUpdateData', 'getDeleteData']);
const upToData = (item: userDataType | titleData | vehicleData): void => {
  if ('id' in item && 'name' in item && 'password' in item && 'auth' in item) {
    selectedItem.value.id = item.id;
    selectedItem.value.name = item.name;
    selectedItem.value.password = item.password;
    selectedItem.value.auth = item.auth;
    emits('getUpdateData', selectedItem.value);
  } else if (
    'vehicle_id' in item &&
    'vehicle_name' in item &&
    'maker_name' in item &&
    'update_date' in item
  ) {
    selectedVehicle.value.vehicle_id = item.vehicle_id;
    selectedVehicle.value.vehicle_name = item.vehicle_name;
    selectedVehicle.value.maker_name = item.maker_name;
    selectedVehicle.value.update_date = item.update_date;
    emits('getUpdateData', selectedVehicle.value);
  }
};
const upToDeleteData = (item: userDataType | titleData | vehicleData): void => {
  if ('id' in item && 'name' in item && 'password' in item && 'auth' in item) {
    selectedItem.value.id = item.id;
    selectedItem.value.name = item.name;
    selectedItem.value.password = item.password;
    selectedItem.value.auth = item.auth;
    emits('getDeleteData', selectedItem.value);
  } else if (
    'vehicle_id' in item &&
    'vehicle_name' in item &&
    'maker_name' in item &&
    'update_date' in item
  ) {
    selectedVehicle.value.vehicle_id = item.vehicle_id;
    selectedVehicle.value.vehicle_name = item.vehicle_name;
    selectedVehicle.value.maker_name = item.maker_name;
    selectedVehicle.value.update_date = item.update_date;
    emits('getDeleteData', selectedVehicle.value);
  }
};
</script>
<template>
  <v-sheet border rounded>
    <v-data-table
      :headers="props.headers"
      :hide-default-footer="props.result.length < 11"
      :items="props.result"
    >
      <template v-slot:top>
        <v-toolbar flat>
          <v-toolbar-title>
            <v-icon
              color="medium-emphasis"
              icon="mdi-book-multiple"
              size="x-small"
              start
            ></v-icon>

            User Infomation
          </v-toolbar-title>

          <v-btn
            class="me-2"
            prepend-icon="mdi-plus"
            rounded="lg"
            text="Add a Book"
            border
          ></v-btn>
        </v-toolbar>
      </template>

      <template v-slot:item.title="{ value }">
        <v-chip
          :text="value"
          border="thin opacity-25"
          prepend-icon="mdi-book"
          label
        >
          <template v-slot:prepend>
            <v-icon color="medium-emphasis"></v-icon>
          </template>
        </v-chip>
      </template>

      <template v-slot:item.actions="{ item }">
        <div class="d-flex ga-2 justify-end">
          <v-icon
            color="medium-emphasis"
            icon="mdi-pencil"
            size="small"
            @click="upToData(item)"
          ></v-icon>
          <v-icon
            color="medium-emphasis"
            icon="mdi-delete"
            size="small"
            @click="upToDeleteData(item)"
          ></v-icon>
        </div>
      </template>

      <template v-slot:no-data>
        <v-btn
          prepend-icon="mdi-backup-restore"
          rounded="lg"
          text="Reset data"
          variant="text"
          border
        ></v-btn>
      </template>
    </v-data-table>
  </v-sheet>
</template>
<style scoped></style>
