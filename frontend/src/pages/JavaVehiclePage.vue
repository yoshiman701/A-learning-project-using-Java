<script setup lang="ts">
import { reactive, ref } from 'vue';
import javaTest from '../service/javaTest';
import TableVue from '../components/TableVue.vue';
import DialogVue from '../components/Dialog/DialogVue.vue';
import DeleteApiVue from '../components/Dialog/DeleteApiVue.vue';
import UpdateApiVue from '../components/Dialog/UpdateApiVue.vue';
import type { vehicleData } from '../types/DialogType';

// variable
const dialogVehicleData = reactive({
  vehicle_id: 0,
  vehicle_name: '',
  maker_name: '',
  update_date: new Date(),
});
const deleteDialog = ref<boolean>(false);
const updateDialog = ref<boolean>(false);
const datatype = ref<string>("");

const vehicleHeaders = [
  { title: 'maker_name', key: 'maker_name', align: 'start', sortable: false },
  { title: 'vehicle_name', key: 'vehicle_name', align: 'center', sortable: false },
  { title: 'vehicle_id', key: 'vehicle_id', align: 'center', sortable: false },
  { title: 'update_date', key: 'update_date', align: 'end', sortable: false },
  { title: 'Actions', key: 'actions', align: 'end', sortable: false },
];
let VehicleResult = ref<vehicleData[]>([])

// function
const getUpdateData = (data: vehicleData | undefined) => {
  if(data === undefined) return;
  dialogVehicleData.vehicle_id = data?.vehicle_id;
  dialogVehicleData.vehicle_name = data?.vehicle_name;
  dialogVehicleData.maker_name = data?.maker_name;
  dialogVehicleData.update_date = data?.update_date;
  datatype.value = "B"
  updateDialog.value = true;
};
const getDeleteData = (data: vehicleData | undefined) => {
  if(data === undefined) return;
  dialogVehicleData.vehicle_id = data?.vehicle_id;
  dialogVehicleData.vehicle_name = data?.vehicle_name;
  dialogVehicleData.maker_name = data?.maker_name;
  dialogVehicleData.update_date = data?.update_date;
  datatype.value = "B"
  deleteDialog.value = true;
};
const closeDeleteDialog = () => {
    deleteDialog.value = false;
}
const closeUpdateDialog = () => {
    updateDialog.value = false;
}   
const getVheicleData = async () => {
    VehicleResult.value = await javaTest.javaGetVheicleData();
} 
</script>
<template>
  <TableVue
    @getUpdateData="getUpdateData"
    @getDeleteData="getDeleteData"
    :result="VehicleResult"
    :headers="vehicleHeaders"
  />
  
  <dialog-vue v-model="deleteDialog" @close-dialog="closeDeleteDialog">
    <delete-api-vue :catchDataType="datatype" :catchData="dialogVehicleData"></delete-api-vue>
  </dialog-vue>
  <dialog-vue v-model="updateDialog" @close-dialog="closeUpdateDialog">
    <UpdateApiVue :catchDataType="datatype" :catchData="dialogVehicleData"></UpdateApiVue>
  </dialog-vue>
  
  <v-btn @click="getVheicleData()">車両情報取得</v-btn>
  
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
