import { defineStore } from 'pinia';

interface State {
  count: number;
  ATypeCombData: {CodeID: number, DisplayName: string}[],
  BTypeCombData: {CodeID: number, DisplayName: string}[]
}

const initialState = (): State => ({
    count: 0,
    ATypeCombData: [],
    BTypeCombData: [] 
})

export const useCounterStore = defineStore('counter', {
  state: initialState,
  actions: {
    increment() {
      this.count++;
    },
    setAtypeCombData(data: {CodeID: number, DisplayName: string}[]) {
      this.ATypeCombData = data
    },
    setBtypeCombData(data: {CodeID: number, DisplayName: string}[]) {
      this.BTypeCombData = data
    },
    reset() {
      // 状態を初期状態にリセット
      const initState = initialState();
      this.count = initState.count;
      this.ATypeCombData = initState.ATypeCombData;
      this.BTypeCombData = initState.BTypeCombData;
    }
  },
  getters: {
    doubleCount(state): number {
      return state.count * 2;
    },
    getAtypeCombData(state): {CodeID: number, DisplayName: string}[] {
      return state.ATypeCombData
    },
    getBtypeCombData(state): {CodeID: number, DisplayName: string}[] {
      return state.BTypeCombData
    }
  },
});
