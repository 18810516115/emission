<template>
  <a-card :loading="loading" :bordered="false" :body-style="{ padding: '0' }">
    <div class="salesCard">
      <a-tabs default-active-key="1" size="large" :tab-bar-style="{ paddingLeft: '16px' }" @change="changeTab">
        <template #rightExtra v-if="false">
          <div class="extra-wrapper">
            <div class="extra-item">
              <a>今日</a>
              <a>本周</a>
              <a>本月</a>
              <a>本年</a>
            </div>
            <a-range-picker :style="{ width: '256px' }" />
          </div>
        </template>
        <a-tab-pane :loading="dateLoading" tab="日垃圾入库量" key="1">
          <a-row>
            <a-col :xl="16" :lg="12" :md="12" :sm="24" :xs="24">
              <a-spin size="large" v-if="dateLoading" class="bar-loading"></a-spin>
              <Bar v-if="!dateLoading" :chartData="dateRubbishData" :option="{ title: { text: '', textStyle: { fontWeight: 'lighter' } } }" height="40vh" :seriesColor="seriesColor" seriesName="日垃圾入库量（吨）" />
            </a-col>
            <a-col :xl="8" :lg="12" :md="12" :sm="24" :xs="24">
              <RubbishPie :loading="dateLoading" :startTime="startDate" :endTime="endDate" type="date" />
            </a-col>
          </a-row>
        </a-tab-pane>
        <a-tab-pane tab="月垃圾入库量" key="2">
          <a-row>
            <a-col :xl="16" :lg="12" :md="12" :sm="24" :xs="24">
              <a-spin size="large" v-if="monthLoading" class="bar-loading"></a-spin>
              <Bar v-if="!monthLoading" :chartData="monthRubbishData" :option="{ title: { text: '', textStyle: { fontWeight: 'lighter' } } }" height="40vh" :seriesColor="seriesColor" seriesName="月垃圾入库量（吨）" />
            </a-col>
            <a-col :xl="8" :lg="12" :md="12" :sm="24" :xs="24">
              <RubbishPie :loading="monthLoading" :startTime="startMonth" :endTime="endMonth" type="month"/>
            </a-col>
          </a-row>
        </a-tab-pane>
        <a-tab-pane tab="年垃圾入库量" key="3">
          <a-row>
            <a-col :xl="16" :lg="12" :md="12" :sm="24" :xs="24">
              <a-spin size="large" v-if="yearLoading" class="bar-loading"></a-spin>
              <Bar v-if="!yearLoading" :chartData="yearRubbishData" :option="{ title: { text: '', textStyle: { fontWeight: 'lighter' } } }" height="40vh" :seriesColor="seriesColor" seriesName="年垃圾入库量（吨）" />
            </a-col>
            <a-col :xl="8" :lg="12" :md="12" :sm="24" :xs="24">
              <RubbishPie :loading="yearLoading" :startTime="startYear" :endTime="endYear" type="year"/>
            </a-col>
          </a-row>
        </a-tab-pane>
      </a-tabs>
    </div>
  </a-card>
</template>
<script lang="ts" setup>
  import { ref, computed } from 'vue';
  import dayjs, { Dayjs } from 'dayjs';
  import Bar from '/@/components/chart/Bar.vue';
  import { useRootSetting } from '/@/hooks/setting/useRootSetting';
  import RubbishPie from './RubbishPie.vue';
  import { yearRangeStatistic, monthRangeStatistic, dateRangeStatistic } from '../api.ts';

  defineProps({
    loading: {
      type: Boolean,
    },
  });
  const { getThemeColor } = useRootSetting();

  const dateRubbishData = [];
  const monthRubbishData = [];
  const yearRubbishData = [];
  const dateLoading = ref(true);
  const monthLoading = ref(true);
  const yearLoading = ref(true);
  const startYear = ref(null)
  const endYear = ref(null)
  const startMonth = ref(null)
  const endMonth = ref(null)
  const startDate = ref(null)
  const endDate = ref(null)

  const seriesColor = computed(() => {
    return getThemeColor.value
  })

  function changeTab(index){
    if(index == 1){
      dateRangeStatisticInfo();
    }
    else if(index == 2){
      monthRangeStatisticInfo();
    }
    else if(index == 3){
      yearRangeStatisticInfo();
    }
  }

  //年累计值趋势
  function yearRangeStatisticInfo(){
    startYear.value = dayjs().year() - 6
    endYear.value = dayjs().year()
    yearLoading.value = true;
    yearRubbishData.length = 0;
    yearRangeStatistic({
      startYear: startYear.value,
      endYear: endYear.value
    }).then((res) => {
      if (res.success) {
        for(let item of res.result.dataList){
          yearRubbishData.push({
            name: item.timeString,
            value: item.value/1000
          });
        }
      }
      yearLoading.value = false;
    });
  }

  //月累计值趋势
  function monthRangeStatisticInfo(){
    startMonth.value = dayjs().subtract(1, 'year').add(1, 'month').format('YYYY-MM')
    endMonth.value = dayjs().format('YYYY-MM')
    monthLoading.value = true;
    monthRubbishData.length = 0;
    monthRangeStatistic({
      startMonth: startMonth.value,
      endMonth: endMonth.value
    }).then((res) => {
      if (res.success) {
        for(let item of res.result.dataList){
          monthRubbishData.push({
            name: item.timeString,
            value: item.value/1000
          });
        }
      }
      monthLoading.value = false;
    });
  }

  //日累计值趋势
  function dateRangeStatisticInfo(){
    startDate.value = dayjs().subtract(1, 'month').add(1, 'day').format('YYYY-MM-DD')
    endDate.value = dayjs().format('YYYY-MM-DD')
    dateLoading.value = true;
    dateRubbishData.length = 0;
    dateRangeStatistic({
      startDate: startDate.value,
      endDate: endDate.value
    }).then((res) => {
      if (res.success) {
        for(let item of res.result.dataList){
          dateRubbishData.push({
            name: item.timeString,
            value: item.value/1000
          });
        }
      }
      dateLoading.value = false;
    });
  }

  dateRangeStatisticInfo();
</script>

<style lang="less" scoped>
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
  .bar-loading{
    height: 40vh; 
    width: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
  }
</style>
