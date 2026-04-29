<script setup lang="ts">
const props = defineProps({
    dialog: { type: Boolean, default: false},
});
</script>
<template>
    <v-app>
    <v-container>
      <v-dialog max-width="500">
        <template v-slot:activator="{ props: activatorProps }">
          <v-btn
            v-bind="activatorProps"
            color="surface-variant"
            text="Open Dialog"
            variant="flat"
          ></v-btn>
        </template>
        <template v-slot:default="{ isActive }">
          <v-card  title="Dialog">
            <v-card-text> 
                <slot>
                </slot>
            </v-card-text>
            <v-card-actions>
              <v-spacer></v-spacer>
              <v-btn
                text="Close Dialog"
                @click="isActive.value = false"
              ></v-btn>
            </v-card-actions>
          </v-card>
        </template>
      </v-dialog>
    </v-container>
  </v-app>
</template>