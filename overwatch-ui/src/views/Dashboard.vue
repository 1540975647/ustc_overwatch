<template>
  <div class="card">
    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
        <h2>Online Clients</h2>
        <el-button type="primary" @click="fetchData" :loading="loading">Refresh</el-button>
    </div>

    <!-- Pie Chart Section -->
    <div v-if="!loading && tableData.length > 0" style="height: 300px; margin-bottom: 30px;">
        <div ref="pieChartDom" style="width: 100%; height: 100%;"></div>
    </div>
    
    <el-table :data="tableData" stripe v-loading="loading">
      <el-table-column prop="name" label="Client Name" width="180">
        <template #default="scope">
            <el-link type="primary" @click="$router.push(`/client/${scope.row.name}`)">{{ scope.row.name }}</el-link>
        </template>
      </el-table-column>
      <el-table-column prop="os" label="OS Architecture" />
      <el-table-column prop="cpunum" label="CPU Cores" width="120" />
      <el-table-column prop="avgload" label="Avg Load" width="120">
         <template #default="scope">
            <el-tag :type="scope.row.avgload > 0.8 ? 'danger' : 'success'">{{ scope.row.avgload.toFixed(2) }}</el-tag>
         </template>
      </el-table-column>
      <el-table-column label="Last Updated" width="200">
        <template #default="scope">
            {{ new Date(scope.row.timestamp).toLocaleString() }}
        </template>
      </el-table-column>
      <el-table-column label="Action" width="120">
          <template #default="scope">
            <el-button size="small" @click="$router.push(`/client/${scope.row.name}`)">History</el-button>
          </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getClients } from '../api'

const tableData = ref([])
const loading = ref(false)
const pieChartDom = ref(null)
let pieChart = null
let timer = null

const initPieChart = () => {
    if (pieChartDom.value) {
        pieChart = echarts.init(pieChartDom.value)
    }
}

const updatePieChart = (data) => {
    // Since v-if destroys the DOM, we must dispose the old instance and create a new one
    if (pieChart) {
        pieChart.dispose()
        pieChart = null
    }
    
    initPieChart()
    if (!pieChart) return

    const osCount = {}
    data.forEach(item => {
        const os = item.os || 'Unknown'
        osCount[os] = (osCount[os] || 0) + 1
    })

    const chartData = Object.keys(osCount).map(key => ({
        name: key,
        value: osCount[key]
    }))

    pieChart.setOption({
        title: { text: 'OS Distribution', left: 'center' },
        tooltip: { trigger: 'item' },
        legend: { orient: 'vertical', left: 'left' },
        series: [
            {
                name: 'OS Type',
                type: 'pie',
                radius: '50%',
                data: chartData,
                emphasis: {
                    itemStyle: {
                        shadowBlur: 10,
                        shadowOffsetX: 0,
                        shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                }
            }
        ]
    })
}

const fetchData = async () => {
  loading.value = true
  try {
    const res = await getClients()
    tableData.value = res.data
  } catch (error) {
    console.error(error)
  } finally {
    loading.value = false
    // Ensure DOM is updated (v-if="!loading") before initializing chart
    nextTick(() => {
        if (tableData.value.length > 0) {
            updatePieChart(tableData.value)
        }
    })
  }
}

onMounted(() => {
  fetchData()
  timer = setInterval(fetchData, 60000) // Auto refresh every 60s
  window.addEventListener('resize', () => pieChart && pieChart.resize())
})

onUnmounted(() => {
    if(timer) clearInterval(timer)
    if(pieChart) pieChart.dispose()
})
</script>
