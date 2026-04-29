<script setup lang="ts">
import router from '../router';

const routerTocustomerjava = () => {
  router.push({ path: '/javatest' });
};
const routerTojavavehicle = () => {
  router.push({ path: '/javavehicle' });
};

</script>
<template>
  <v-card>
    <v-layout>
      <v-navigation-drawer expand-on-hover rail>
        <v-list density="compact" nav>
          <v-list-item
            @click="routerTocustomerjava()"
            prepend-icon="mdi-language-java"
            title="java"
            value="starrB"
          ></v-list-item>
          <v-list-item
            @click="routerTojavavehicle()"
            prepend-icon="mdi-car-estate"
            title="java"
            value="starrD"
          ></v-list-item>
        </v-list>
      </v-navigation-drawer>
      <v-main style="width: 1500px;height: 1000px">
        <slot></slot>
      </v-main>
    </v-layout>
  </v-card>
</template>
