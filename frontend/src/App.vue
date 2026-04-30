<script setup lang="ts">
import Carousel from './components/CarouselVue.vue';

</script>

<template>
  <Carousel>
    <router-view></router-view>
  </Carousel>
 
</template>

<style scoped>

.main-view {
  width: 1000px;
}
</style>
