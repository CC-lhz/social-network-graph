<script setup>
import {onMounted} from "vue";
import * as echarts from "echarts";
import axios from "axios";

function initChart(chart) {
  axios.get("http://localhost:1522/graph/data")
      .then((response) => {
        const data = response.data;
        console.log(data)
        setChartOption(chart, data.data)
      })
}

function setChartOption(chart, graph) {
  const data = []
  for (const node of graph.nodes) {
    data.push(
        {
          id: node.id,
          name: node.person.name,
          symbolSize: node.size,
          x: node.person.latitude,
          y: node.person.longitude,
          category: node.category,
          // category: 0,
        }
    )
  }

  chart.hideLoading();
  data.forEach(function (node) {
    node.label = {
      show: node.symbolSize > 6
    };
  });

  const option = {
    tooltip: {
      formatter: function (params) {
        if (params.dataType === 'edge') {
          // 如果悬停在边上
          const sourceNodeId = params.data.source;
          const targetNodeId = params.data.target;
          // 查找节点名字
          const sourceNode = graph.nodes.find(node => node.id === sourceNodeId);
          const targetNode = graph.nodes.find(node => node.id === targetNodeId);

          if (sourceNode && targetNode) {
            const sourceName = sourceNode.person.name;
            const targetName = targetNode.person.name;
            return `${sourceName} -- ${targetName}`;
          } else {
            return 'Unknown Nodes';
          }
        }
        if (params.dataType === 'node') {
          // 如果悬停在节点上
          const nodeId = params.data.id;
          const nodeName = params.data.name;

          // 查找与该节点连接的边
          const connectedEdges = graph.links.filter(link => link.source === nodeId || link.target === nodeId);

          // 查找连接的节点的名字
          const connectedNodeNames = connectedEdges.map(link => {
            if (link.source === nodeId) {
              return graph.nodes.find(node => node.id === link.target).person.name;
            } else {
              return graph.nodes.find(node => node.id === link.source).person.name;
            }
          });

          return `姓名： ${nodeName}<br>朋友圈:  ${connectedNodeNames.join(',  ')}`;

        } else {

          return params.name;
        }
      },
    },
    legend: [ //图例组件，用于标识图表中的不同系列
      // {
      //   data: graph.categories.map(function (a) {
      //     return a.name;
      //   })
      // }
    ],
    animationDuration: 1500,  //动画持续时间，表示图表元素变化时的动画时长。
    animationEasingUpdate: 'quinticInOut',  //动画的缓动函数
    series: [
      {
        name: 'Person',
        type: 'graph',
        layout: 'none',
        data: data, //图的节点数据，应包含节点的位置、名称等信息
        links: graph.links, // 图的边数据，定义节点之间的连接关系
        categories: graph.categories, //节点的分类，用于区分不同类别的节点
        roam: false,  //放大缩小
        label: {    //节点标签的样式设置，这里设置为在节点的右侧显示标签。
          position: 'right',
          formatter: '{b}'
        },
        lineStyle: {    //连接线的样式设置，包括颜色和曲率等
          color: 'source',
          curveness: 0.3
        },
        emphasis: { //强调样式，当鼠标聚焦在某个节点时的样式设置
          focus: 'adjacency',
          lineStyle: {
            width: 10
          }
        }
      }
    ]
  };
  chart.setOption(option);
}

onMounted(() => {
  const chart = echarts.init(document.getElementById("test-graph"));
  initChart(chart)
});
</script>

<template>

  <div class="graph-title-container">
    <h1 class="graph-title">20221522 刘昊喆的社交网络模型</h1>
  </div>

  <div id="test-graph-container">
    <div id="test-graph"></div>
  </div>
</template>

<style scoped>


#test-graph-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 80vh; /* 使用视窗高度作为容器的高度 */
  margin-top: 50px; /* 调整顶部边距 */
}

#test-graph {
  width: 80rem; /* 调整宽度，根据需要调整数值 */
  height: 40rem; /* 调整高度，根据需要调整数值 */
}

.graph-title-container {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.graph-title {
  font-size: 30px; /* 调整标题字体大小 */
  font-weight: bold; /* 设置粗体 */
  color: #000000; /* 设置标题颜色 */
  text-shadow: 5px 5px 5px rgba(0, 0, 0, 0.3); /* 添加文本阴影 */
}

</style>