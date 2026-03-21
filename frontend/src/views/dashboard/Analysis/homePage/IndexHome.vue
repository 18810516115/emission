<template>
  <div class="p-4">
    <ChartGroupCard class="enter-y" :loading="loading" type="chart" v-if="false"/>
    <RubbishStatistic class="!my-4 enter-y" :loading="loading" style="margin-top: 0px !important;"/>
    <a-row>
      <a-col :span="24">
        <a-card :loading="loading" :bordered="false" title="烟气排放折算趋势图">
          <div class="infoArea" v-if="false">
            <HeadInfo title="今日IP" :iconColor="ipColor" :content="loginfo.todayIp" icon="environment"></HeadInfo>
            <HeadInfo title="今日访问" :iconColor="visitColor" :content="loginfo.todayVisitCount" icon="team"></HeadInfo>
            <HeadInfo title="总访问量" :iconColor="seriesColor" :content="loginfo.totalVisitCount" icon="rise"></HeadInfo>
          </div>
          <LineMulti :chartData="lineMultiData" height="33vh" type="line" :option="{ legend: { top: 'bottom' } }"></LineMulti>
        </a-card>
      </a-col>
    </a-row>
  </div>
</template>
<script lang="ts" setup>
  import { ref, watch } from 'vue';
  import ChartGroupCard from '../components/ChartGroupCard.vue';
  import RubbishStatistic from '../components/RubbishStatistic.vue';
  import LineMulti from '/@/components/chart/LineMulti.vue';
  import BarMultiGroup from '/@/components/chart/BarMultiGroup.vue';
  import HeadInfo from '/@/components/chart/HeadInfo.vue';
  import { getLoginfo, getVisitInfo, getEmissionTrend, getEmissionAverage } from '../api.ts';
  import { useRootSetting } from '/@/hooks/setting/useRootSetting';

  const loading = ref(true);
  const { getThemeColor } = useRootSetting();

  setTimeout(() => {
    loading.value = false;
  }, 100);

  const loginfo = ref({});
  const lineMultiData = ref([]);
  const barMultiData = ref({});

  function initLogInfo() {
    getLoginfo(null).then((res) => {
      if (res.success) {
        Object.keys(res.result).forEach((key) => {
          res.result[key] = res.result[key] + '';
        });
        loginfo.value = res.result;
      }
    });
    getVisitInfo(null).then((res) => {
      if (res.success) {
        //lineMultiData.value = [];
        //res.result.forEach((item) => {
          //lineMultiData.value.push({ name: item.type, type: 'ip', value: item.ip, color: ipColor.value });
          //lineMultiData.value.push({ name: item.type, type: 'visit', value: item.visit, color: visitColor.value });
        //});
      }
    });
  }

  function emissionInfo(){
    getEmissionTrend({
      startTime: "2026-01-26 10:03:00",
      endTime: "2026-01-26 14:03:00",
      interval: "1m"
    }).then((res) => {
      if (res.success) {
        lineMultiData.value = [];
        let num_co = Math.min(res.result.time.length, res.result.series.CO.length);
        let num_so2 = Math.min(res.result.time.length, res.result.series.SO2.length);
        let num_nox = Math.min(res.result.time.length, res.result.series.NOX.length);
        let num_dust = Math.min(res.result.time.length, res.result.series.DUST.length);
        let num_hcl = Math.min(res.result.time.length, res.result.series.HCL.length);

        for(let i=0; i<num_co; i++){
          lineMultiData.value.push({
            name: res.result.time[i],
            value: res.result.series.CO[i],
            type: "一氧化碳"
          });
        }
        for(let i=0; i<num_dust; i++){
          lineMultiData.value.push({
            name: res.result.time[i],
            value: res.result.series.DUST[i],
            type: "烟尘"
          });
        }
        for(let i=0; i<num_so2; i++){
          lineMultiData.value.push({
            name: res.result.time[i],
            value: res.result.series.SO2[i],
            type: "二氧化硫"
          });
        }
        for(let i=0; i<num_nox; i++){
          lineMultiData.value.push({
            name: res.result.time[i],
            value: res.result.series.NOX[i],
            type: "氮氧化物"
          });
        }
        for(let i=0; i<num_hcl; i++){
          lineMultiData.value.push({
            name: res.result.time[i],
            value: res.result.series.HCL[i],
            type: "盐酸"
          });
        }
      }
    });
  }

  function averageInfo(){
    getEmissionAverage({
      period: "hour"
    }).then((res) => {
      if (res.success) {
        let rawData = res.result.data;
        const furnaces = Object.keys(rawData); // 获取炉膛列表 ['furnace1', 'furnace2', 'furnace3']
        // 获取所有唯一的指标名称 (去重)
        const indicators = [...new Set(Object.values(rawData).flatMap(Object.keys))];
        // 构建 series 数组
        const seriesData = indicators.map(indicator => {
            return {
                name: indicator, // 指标名称 (如 "CO")
                type: 'bar',
                // 遍历每个炉膛，取出对应指标的值，如果没有则为 0
                data: furnaces.map(furnace => rawData[furnace][indicator].toFixed(2) || 0)
            };
        });
        let category= [];
        for(let name of furnaces){
          if(name == 'furnace1'){
            category.push("1#锅炉");
          }
          else if(name == 'furnace2'){
            category.push("2#锅炉");
          }
          else if(name == 'furnace3'){
            category.push("3#锅炉");
          }
          else if(name == 'furnace4'){
            category.push("4#锅炉");
          }
        }
        barMultiData.value = {
          series: seriesData,
          category: category
        };
      }
    });
  }

  const ipColor = ref();
  const visitColor = ref();
  const seriesColor = ref();
  watch(
    () => getThemeColor.value,
    () => {
      seriesColor.value = getThemeColor.value;
      visitColor.value = '#67B962';
      ipColor.value = getThemeColor.value;
      initLogInfo();
    },
    { immediate: true }
  );

  function getRandomColor() {
    var letters = '0123456789ABCDEF';
    var color = '#';
    for (var i = 0; i < 6; i++) {
      color += letters[Math.floor(Math.random() * 16)];
    }
    return color;
  }

  emissionInfo();
</script>

<style lang="less" scoped>
   .infoArea {
    display: flex;
    justify-content: space-between;
    padding: 0 10%;
    .head-info.center {
      padding: 0;
    }
    .head-info {
      min-width: 0;
    }
  }
  .circle-cust {
    position: relative;
    top: 28px;
    left: -100%;
  }

  .extra-wrapper {
    line-height: 55px;
    padding-right: 24px;

    .extra-item {
      display: inline-block;
      margin-right: 24px;

      a {
        margin-left: 24px;
      }
    }
  }

  /* 首页访问量统计 */
  .head-info {
    position: relative;
    text-align: left;
    padding: 0 32px 0 0;
    min-width: 125px;

    &.center {
      text-align: center;
      padding: 0 32px;
    }

    span {
      color: rgba(0, 0, 0, 0.45);
      display: inline-block;
      font-size: 0.95rem;
      line-height: 42px;
      margin-bottom: 4px;
    }

    p {
      line-height: 42px;
      margin: 0;

      a {
        font-weight: 600;
        font-size: 1rem;
      }
    }
  }
  .ant-card {
    ::v-deep(.ant-card-head-title) {
      font-weight: normal;
    }
  }
</style>
