<script setup>
import {ref} from "vue";
import {Search} from '@element-plus/icons-vue';
import axios from "axios";

const startNode = ref("");
const endNode = ref("");
const shortestPath = ref("");

const personName = ref("");
const distance = ref("");
const nearbyPeople = ref("")

function getShortestPath() {
  axios.get("http://localhost:1522/graph/shortest-path", {
    params: {
      node1: startNode.value,
      node2: endNode.value,
    }
  }).then((response) => {
    console.log(response)
    shortestPath.value = response.data

  })
}


function getNearbyPeople(){
  axios.get("http://localhost:1522/graph/nearbyPeople",{
    params:{
      name:personName.value,
      radius:distance.value,
    }
  }).then((response)=>{
    nearbyPeople.value = response.data
  })
}

</script>

<template>
  <div class="search-container">
    <el-text class="mx-1" size="large">最短路径查询：</el-text>
    <div class="input-group">
      <el-input v-model="startNode" placeholder="请输入起始节点：" size="small"/>
      <el-input v-model="endNode" placeholder="请输入最终节点：" size="small"/>
      <el-button @click="getShortestPath" :icon="Search" circle/>
    </div>
    <div class="output">
      <el-text type="info">{{ shortestPath }}</el-text>
    </div>
  </div>

  <div class="search-container">
    <el-text class="mx-1" size="large">搜索附近可联系的人：</el-text>
    <div class="input-group">
      <el-input v-model="personName" placeholder="请输入人名：" size="small"/>
      <el-input v-model="distance" placeholder="请输入搜索范围：" size="small"/>
      <el-button @click="getNearbyPeople" :icon="Search" circle/>
    </div>
    <div class="output">
      <el-text type="info">{{ nearbyPeople }}</el-text>
    </div>
  </div>
</template>

<style scoped>
.search-container {
  display: flex;
  gap: 2rem;
  align-items: center;
  margin-bottom: 20px;
}

.input-group {
  display: flex;
  gap: 10px;
}
</style>