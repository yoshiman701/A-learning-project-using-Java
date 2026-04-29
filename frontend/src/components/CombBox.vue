<script setup lang="ts">
/**
 * MyComponent
 * 
 * 親コンポーネントからの使い方:
 * <CombBox @getCombData="handleEvent" CodeType="B" label="BBBB" />
 * 
 * props:
 * - prop1: 説明
 * 
 * イベント:
 * - eventName: 説明
 */
import { ref } from 'vue';
import CommonService from '../service/common';
import { useCounterStore } from '../stores/userStore';
interface CodeAndDisNameType {
  CodeID: number;
  DisplayName: string;
}

const props = defineProps({
  CodeType: { type: String, default: 'B' },
  label: { type: String, default: 'ボックス' },
  CodeID: { type: Number, def1ault: 1 },
});
const store = useCounterStore();
const emits = defineEmits<{ (e: 'getCombData', value?: string): void }>();
const getData = (): void => {
  emits('getCombData', selectedItem.value);
};
const result = ref<CodeAndDisNameType[]>([]);
const selectedItem = ref();
const initData = (data: CodeAndDisNameType[]) => {
  selectedItem.value = data.find((element: CodeAndDisNameType) => element.CodeID === props.CodeID)

};
const getCombData = async () => {
  const codeType = props.CodeType;
  let dataExists = false;
  let getDataFromStore = null;
  let setDataToStore = null;

  // CodeTypeに応じた設定
  if (codeType === 'A') {
    getDataFromStore = () => store.getAtypeCombData;
    setDataToStore = (data: CodeAndDisNameType[]) =>
      store.setAtypeCombData(data);
    dataExists = store.getAtypeCombData.length > 0;
  } else if (codeType === 'B') {
    getDataFromStore = () => store.getBtypeCombData;
    setDataToStore = (data: CodeAndDisNameType[]) =>
      store.setBtypeCombData(data);
    dataExists = store.getBtypeCombData.length > 0;
  } else {
    // 他のCodeTypeに対応した処理も追加可能
    return;
  }

  if (dataExists) {
    // 既にデータが存在する場合はストアから取得
    result.value = getDataFromStore();
    initData(result.value)
  } else {
    // データがなければバックエンドから取得し、ストアに保存
    result.value = await CommonService.getCombData(codeType);
    setDataToStore(result.value);
    initData(result.value)
  }
};
getCombData();
</script>
<template>
  <div class="comb-box">
    <!--item-text 表示させたいオブジェクトのプロパティ -->
    <!--item-value 選択時に返す値のプロパティ -->
    <div class="item">
      <v-combobox
        width="200"
        label="Combobox"
        :items="result"
        item-title="DisplayName"
        item-value="CodeID"
        return-object
      ></v-combobox>
    </div>
    <div class="item">
      <v-select
        width="200"
        v-model="selectedItem"
        :items="result"
        item-title="DisplayName"
        item-value="CodeID"
        :label="props.label"
        return-object
        @update:modelValue="getData()"
      />
    </div>
  </div>
</template>
