<script setup lang="ts">
import { reactive, ref } from 'vue';
import javaTest from '../service/javaTest';
import TableVue from '../components/TableVue.vue';
import DialogVue from '../components/Dialog/DialogVue.vue';
import DeleteApiVue from '../components/Dialog/DeleteApiVue.vue';
import UpdateApiVue from '../components/Dialog/UpdateApiVue.vue';
import type { userDataType } from '../types/DialogType';

// variable
const dialogUserData = reactive({
  id: 0,
  name: '',
  password: '',
  auth: '',
});

const headers = [
  { title: 'id', key: 'id', align: 'start', sortable: false },
  { title: 'name', key: 'name', align: '', sortable: false },
  { title: 'password', key: 'password', align: '', sortable: false },
  { title: 'auth', key: 'auth', align: 'end', sortable: false },
  { title: 'Actions', key: 'actions', align: 'end', sortable: false },
];

const result = ref<userDataType[]>([]);
const dialog = ref<boolean>(false);
const updateDialog = ref<boolean>(false);
const datatype = ref<string>("");
const userData = reactive({ name: 'AAAAE', password: 'd;dskjfhasdkjl' });
const newUserData = reactive({ name: 'AAAAE', password: 'd;dskjfhasdkjl' });

// function
const posttest = async () => {
  const result = await javaTest.javapostdata(newUserData);
};
const gettest = async () => {
  result.value = await javaTest.javagetdata();
};
const authlogin = async () => {
  await javaTest.javaLogin(userData);
};

const authlogout = async () => {
  await javaTest.javaLogout();
};
const getUpdateData = (data: userDataType | undefined) => {
  if(data === undefined) return;
  dialogUserData.id = data?.id;
  dialogUserData.name = data?.name;
  dialogUserData.password = data?.password;
  dialogUserData.auth = data?.auth;
  datatype.value = "A";
  updateDialog.value = true;
};

const getDeleteData = (data: userDataType | undefined) => {
  if(data === undefined) return; 
  dialogUserData.id = data?.id;
  dialogUserData.name = data?.name;
  dialogUserData.password = data?.password;
  dialogUserData.auth = data?.auth;
  datatype.value = "A";
  dialog.value = true;
};
const closeDialog = () => {
    dialog.value = false;
}
const closeUpdateDialog = () => {
    updateDialog.value = false;
}
</script>
<template>
  <div class="contents">
    <div class="left">
      <div class="create">
        <label>新規登録</label>
        <input v-model="newUserData.name" />
        <input v-model="newUserData.password" />
        <v-btn @click="posttest()">登録</v-btn>
      </div>
      <div class="select">
        <label>ユーザーデータ一覧</label>
        <v-btn @click="gettest()">取得</v-btn>
      </div>
      
      <div class="login-out">
        <label>java使用したログイン認証</label>
        <input v-model="userData.name" />
        <input v-model="userData.password" />
        <v-btn @click="authlogin()">ログイン</v-btn>
        <v-btn @click="authlogout()">ログアウト</v-btn>
      </div>
    </div>
    <TableVue
      class="table-vue right"
      @getUpdateData="getUpdateData"
      @getDeleteData="getDeleteData"
      :result="result"
      :headers="headers"
    />
  </div>
  <dialog-vue v-model="dialog" @close-dialog="closeDialog">
    <delete-api-vue :catchDataType="datatype" :catchData="dialogUserData"></delete-api-vue>
  </dialog-vue>
  <dialog-vue v-model="updateDialog" @close-dialog="closeUpdateDialog">
    <UpdateApiVue :catchDataType="datatype" :catchData="dialogUserData"></UpdateApiVue>
  </dialog-vue>
  
</template>
<style scoped>
input {
  border: 1px solid black;
  margin: 1px;
}
label {
  width: 200px;
}
.create,.select,.login-out {
  border: 1px solid black;
  margin: 5px;
  padding: 5px;
  display: block;
}
.table-vue {
  margin: 10px;
}
.contents {
  display: flex;
  justify-content: space-around;
}
.left {
  flex: 2;
}
.right {
  flex: 8;
}
</style>
