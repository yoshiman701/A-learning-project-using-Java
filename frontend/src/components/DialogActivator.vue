<script setup lang="ts">
import { ref, computed } from 'vue';
const props = defineProps({
  width: {
    type: Number,
    default: 500,
  },
  height: {
    type: Number,
    default: 500,
  },
});

const dialog = ref<any>(false);
const computedWidth = computed(() => {
  return props.width;
});
const computedHeight = computed(() => {
  return props.height;
});
</script>
<template>
  <v-container>
    <v-dialog
      :max-width="computedWidth"
      :height="computedHeight"
      v-model="dialog"
      activator="parent"
    >
      <template v-slot:activator>
        <slot></slot>
      </template>

      <v-sheet>
        <v-sheet class="my-2 mx-5">
          <slot name="title"></slot>
          <slot name="userData"></slot>
          <slot name="component"></slot>
          <v-btn
            id="close-button"
            size="large"
            color="primary"
            @click="dialog = false"
            >Close</v-btn
          >
        </v-sheet>
      </v-sheet>
    </v-dialog>
  </v-container>
</template>
<style lang="scss" scoped>
#close-button {
  position: absolute;
  right: 50px;
  bottom: 50px;
}
</style>
