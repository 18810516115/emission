<template>
  <div class="p-4">
    <a-row>
      <a-col :span="24">
        <a-card :loading="loading" :bordered="false" title="">
          <template #extra>
            <div class="extra-wrapper">
              <div class="extra-item">
                <a @click="fastRange('today')">今日</a>
                <a @click="fastRange('week')">本周</a>
                <a @click="fastRange('month')">本月</a>
                <a @click="fastRange('year')">本年</a>
              </div>
              <a-range-picker :style="{ width: '356px' }" v-model:value="dateRange" show-time
                format="YYYY-MM-DD HH:mm:ss" @change="onRangeChange" />
            </div>
          </template>
          <SingleLine :chartData="datalist"
            :option="{ title: { text: vehicleNo, textStyle: { fontWeight: 'lighter' } } }" height="40vh"
            :seriesColor="seriesColor" />
        </a-card>
      </a-col>
    </a-row>
  </div>
</template>
<script lang="ts" setup>
import { ref, computed } from 'vue';
//import Bar from '/@/components/chart/Bar.vue';
import SingleLine from '/@/components/chart/SingleLine.vue';
import { useRootSetting } from '/@/hooks/setting/useRootSetting';
import { rangeByVehicleNo } from '../WeightStation.api';
import dayjs, { Dayjs } from 'dayjs';
import { formatToDateTime } from '/@/utils/dateUtil';
import { defineProps } from 'vue';

const loading = ref(true);
const { getThemeColor } = useRootSetting();
const datalist = ref<Array<any>>([]);
const dateRange = ref<Array<Dayjs>>([]);
const seriesColor = computed(() => {
  return getThemeColor.value
})

const props = defineProps({
  vehicleNo: {
    type: String,
    required: true,
  }
});

dateRange.value = [dayjs().add(-30, 'd'), dayjs()];

/**
 * 切换时间
 */
const fastRange = async (type: String) => {
  if (type == "today") {
    dateRange.value = [dayjs().startOf('day'), dayjs()];
  }
  else if (type == "week") {
    dateRange.value = [dayjs().startOf('week'), dayjs()];
  }
  else if (type == "month") {
    dateRange.value = [dayjs().startOf('month'), dayjs()];
  }
  else if (type == "year") {
    dateRange.value = [dayjs().startOf('year'), dayjs()];
  }
  await historyData();
}

const onRangeChange = async () => {
  await historyData();
}

/**
 * 历史数据
 */
async function historyData() {
  loading.value = true;
  let res = await rangeByVehicleNo({
    vehicleNo: props.vehicleNo,
    startTime: formatToDateTime(dateRange.value[0]),
    endTime: formatToDateTime(dateRange.value[1])
  });
  if (res.code == 200) {
    datalist.value = [];
    let arr: Array<object> = [];
    const sortedData = [...res.result].sort((a, b) => new Date(a.timeWeightingG) - new Date(b.timeWeightingG));

    for (let item of sortedData) {
      arr.push({
        name: item.timeWeightingG.substring(0, 10),
        value: item.weightNet.toFixed(1)
      });
    }
    datalist.value = arr;
  }
  loading.value = false
}
historyData();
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
</style>
