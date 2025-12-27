<template>
  <div class="card">
    <el-page-header @back="$router.back()" title="Back" :content="`History for ${name}`" style="margin-bottom: 24px;">
        <template #extra>
            <el-button type="success" @click="exportToCSV">Export CSV</el-button>
        </template>
    </el-page-header>
    
    <div ref="chartDom" style="width: 100%; height: 400px;"></div>
  </div>

  <div class="card" style="margin-top: 20px;">
    <h3>Detailed History</h3>
    <el-table :data="pageData" stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="100" />
      <el-table-column prop="name" label="Client Name" />
      <el-table-column prop="os" label="OS" />
      <el-table-column prop="cpunum" label="CPU Cores" width="120" />
      <el-table-column prop="avgload" label="Avg Load" width="120">
         <template #default="scope">
            <el-tag :type="scope.row.avgload > 0.8 ? 'danger' : 'success'">{{ scope.row.avgload.toFixed(2) }}</el-tag>
         </template>
      </el-table-column>
      <el-table-column label="Time" width="200">
        <template #default="scope">
            {{ new Date(scope.row.timestamp).toLocaleString() }}
        </template>
      </el-table-column>
    </el-table>
    <div style="margin-top: 15px; display: flex; justify-content: flex-end;">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :total="total"
          layout="total, prev, pager, next"
          @current-change="loadPageData"
        />
    </div>
  </div>

  <div class="card" style="margin-top: 20px;">
    <h3>Control Panel</h3>
    <el-button type="danger" @click="sendCommand(1)">Remote Restart</el-button>
    <el-button type="warning" @click="sendCommand(2)">Update Configuration</el-button>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, defineProps, watch } from 'vue'
import * as echarts from 'echarts'
import { getClientHistory, getClientHistoryPage } from '../api'
import axios from 'axios'
import { ElMessage } from 'element-plus'

const props = defineProps(['name'])
const chartDom = ref(null)
let myChart = null
let historyData = []

// Pagination state
const pageData = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
let pageTimer = null

const loadPageData = async () => {
    try {
        const res = await getClientHistoryPage(props.name, currentPage.value, pageSize.value)
        // MyBatis Plus Page object structure: { records: [], total: 0, ... }
        pageData.value = res.data.records
        total.value = res.data.total
    } catch (e) {
        console.error("Failed to load page data", e)
    }
}

const initChart = () => {
    myChart = echarts.init(chartDom.value)
    myChart.setOption({
        title: { text: 'System Load History' },
        tooltip: { trigger: 'axis' },
        xAxis: { type: 'category', data: [] },
        yAxis: { type: 'value' },
        series: [{ data: [], type: 'line', smooth: true }]
    })
}

const loadData = async () => {
    try {
        const res = await getClientHistory(props.name)
        const data = res.data.reverse() // API returns desc, we want asc for chart
        historyData = data
        
        const timestamps = data.map(d => new Date(d.timestamp).toLocaleTimeString())
        const loads = data.map(d => d.avgload)
        
        myChart.setOption({
            xAxis: { data: timestamps },
            series: [{ data: loads }]
        })
    } catch (e) {
        console.error(e)
    }
}

const exportToCSV = () => {
    if (!historyData || historyData.length === 0) {
        return
    }
    const headers = ['ID', 'Name', 'Average Load', 'OS', 'CPU Cores', 'Timestamp', 'Date Time']
    const rows = historyData.map(r => [
        r.id,
        r.name,
        r.avgload,
        r.os,
        r.cpunum,
        r.timestamp,
        new Date(r.timestamp).toLocaleString()
    ])
    
    let csvContent = "data:text/csv;charset=utf-8," 
        + headers.join(",") + "\n" 
        + rows.map(e => e.join(",")).join("\n")
        
    const encodedUri = encodeURI(csvContent)
    const link = document.createElement("a")
    link.setAttribute("href", encodedUri)
    link.setAttribute("download", `${props.name}_history.csv`)
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
}

const sendCommand = async (type) => {
    try {
        await axios.post(`/api/control/send?clientName=${props.name}`, {
            type: type,
            contents: type === 2 ? { "param": "new_config_value" } : {}
        })
        ElMessage.success('Command sent successfully')
    } catch (e) {
        ElMessage.error('Failed to send command')
    }
}

onMounted(() => {
    initChart()
    loadData()
    loadPageData()
    window.addEventListener('resize', () => myChart.resize())
    pageTimer = setInterval(() => {
        // Only refresh if on first page to keep "real-time" feel without disrupting browsing history
        if (currentPage.value === 1) {
            loadPageData()
        }
    }, 2000)
})

onUnmounted(() => {
    if(pageTimer) clearInterval(pageTimer)
})
</script>
