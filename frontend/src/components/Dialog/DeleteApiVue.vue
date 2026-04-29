<script setup lang="ts">
import { toRefs, type PropType } from 'vue';
import DeletePageStyle from './DeletePageStyle.vue';
import type { userDataType, vehicleData } from '../../types/DialogType';
import javaTest from '../../service/javaTest';
import DeleteVehiclePageStyle from './DeleteVehiclePageStyle.vue';
import { isUserData, isVehicleData } from '../../common/common';

const props = defineProps({
  catchData: {
    type: Object as PropType<userDataType | vehicleData | undefined>,
    default: undefined,
  },
  catchDataType: { type: String },
});
const { catchData, catchDataType } = toRefs(props);

const deleteData = async (data: userDataType | vehicleData | undefined) => {
  if (!data) return;
  if(isUserData(data)) await javaTest.javadeletedata(data.id);
  else if(isVehicleData(data)) await javaTest.javaDeleteVehicleData(data.vehicle_id);
};
</script>
<template>
  <DeletePageStyle
    v-if="catchDataType === 'A'"
    @delete-data="() => deleteData(catchData)"
    :catchData="catchData"
  />
  <DeleteVehiclePageStyle
    v-if="catchDataType === 'B'"
    @delete-data="() => deleteData(catchData)"
    :catchData="catchData"
  />
</template>
