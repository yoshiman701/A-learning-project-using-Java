<script setup lang="ts">
const Items = [
    {title: "学習用プロジェクト", subtitle: "Vue + Spring + SqlServer"},
    {title: "java", subtitle: "javaでのCRUD処理"},
    {title: "java", subtitle: "javaRead処理"},
    {title: "javaのマルチスレッド確認", subtitle: "作成予定"},
]
</script>
<template>
    <v-list lines="one">
    <v-list-item
        v-for="item in Items"
        :key="item.title"
        :title="item.title"
        :subtitle="item.subtitle"
    ></v-list-item>
    </v-list>
</template>
<style scoped>
</style>