<script setup lang="ts">
import { toRefs, type PropType } from 'vue';
import type { userDataType, vehicleData } from '../../types/DialogType';
import javaTest from '../../service/javaTest';
import UpdateVehiclePageStyle from './UpdateVehiclePageStyle.vue';
import UpdateUserPageStyle from './UpdateUserPageStyle.vue';
import { isUserData, isVehicleData } from '../../common/common';

const props = defineProps({
  catchData: {
    type: Object as PropType<userDataType | vehicleData | undefined>,
    default: undefined,
  },
  catchDataType: { type: String },
});
const { catchData, catchDataType } = toRefs(props);

const updateData = async (data: userDataType | vehicleData | undefined) => {
  if (!data) return;
  if(isUserData(data)) await javaTest.javaupdatedata(data);
  else if(isVehicleData(data)) await javaTest.javaUpdateVehicleData(data);
};

</script>
<template>
  <UpdateUserPageStyle
    v-if="catchDataType === 'A'"
    @updateData="updateData"
    :catchData="catchData"
  />
  <UpdateVehiclePageStyle
    v-if="catchDataType === 'B'"
    @updateData="updateData"
    :catchData="catchData"
  />
</template>

