<script setup lang="ts">
import { ref } from 'vue';
import UserMasterMaintenance from './UserMasterMaintenance.vue';
import userDataService from '../service/userDataService';
import { type UserDataType } from '../types/UserMasterMaintenanceType';
const props = defineProps({
  dialog: Boolean,
  carryUserData: Object
})
const emit = defineEmits<{(e: 'dialogOpen'): void}>()
const openDialog = ref<boolean>(false)
const signUpUserData: UserDataType = {
  id : props.carryUserData?.id,
  name: props.carryUserData?.name,
  sex: props.carryUserData?.sex,
  address: props.carryUserData?.address,
  mail: props.carryUserData?.mail,
  updated_at: props.carryUserData?.updated_at
}
openDialog.value = props.dialog
const toggleStatus = ref(false);
if(props.carryUserData?.name === '') {
  toggleStatus.value = true;
}
const updateData  = async() => {
  // 更新処理
  console.log("更新処理",signUpUserData)
  await userDataService.updateUserData(signUpUserData)
  emit("dialogOpen")
}
const signUpData = async() => {
  // 新規登録
  await userDataService.signUpUserData(signUpUserData)
  emit("dialogOpen")
}
const deleteData = async() => {
  console.log(signUpUserData.id)
  await userDataService.deleteUserData(signUpUserData.id)
  emit("dialogOpen")
}
const returnPage = () => {
  console.log("戻るで閉じたよ")
  emit("dialogOpen")
}
const changeData = (returnUserData: UserDataType) => {
  signUpUserData.id = returnUserData.id
  signUpUserData.name = returnUserData.name
  signUpUserData.sex = returnUserData.sex
  signUpUserData.address = returnUserData.address
  signUpUserData.mail = returnUserData.mail
  console.log("データの書き換え", returnUserData)
}
</script>
<template>
  <div class="text-center pa-4">
    <v-dialog
      v-model="openDialog"
      width="800"
      height="600"
      @click:outside="returnPage()"
    >
      <v-card
        max-width="800"
        prepend-icon="mdi-update"
        title="ユーザー情報"
      >
      
      <user-master-maintenance :carryUserData="carryUserData" @changeData="changeData">
      </user-master-maintenance>
        <div class="button-group">
          <v-btn v-if="toggleStatus"
            class="ms-auto"
            text="新規更新"
            @click="signUpData()"
          ></v-btn>
          <v-btn v-else
            class="ms-auto"
            text="登録更新"
            @click="updateData()"
          ></v-btn>
          <v-btn v-if="!toggleStatus"
            class="ms-auto"
            text="削除"
            @click="deleteData()"
          ></v-btn>
          <v-btn
            class="ms-auto"
            text="戻る"
            @click="returnPage()"
          ></v-btn>
        </div>
      </v-card>
    </v-dialog>
  </div>
</template>
<style>
.button-group {
  display: flex;
  justify-content: right;
}
</style>
