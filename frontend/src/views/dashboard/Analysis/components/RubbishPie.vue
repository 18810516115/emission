<template>
  <div style="height: 100%; position: relative;">
    <div v-if="!pieLoading" style="position: absolute; left: 0px; top: 5px;">垃圾类型占比</div>
    <a-spin size="large" v-if="pieLoading" class="bar-loading"></a-spin>
    <Pie v-if="!pieLoading" :chartData="pieData" height="40vh"></Pie>
  </div>
</template>
<script lang="ts" setup>
  import { Ref, ref, watch } from 'vue';
  import Pie from '/@/components/chart/Pie.vue';
  import { garbageTypeData } from '../api.ts';

  const props = defineProps({
    loading: Boolean,
    width: {
      type: String as PropType<string>,
      default: '100%',
    },
    height: {
      type: String as PropType<string>,
      default: 'calc( 100% - 40px )',
    },
    startTime: String,
    endTime: String,
    type: String
  });

  const pieLoading = ref(true);
  const pieData = ref([]);
    
  function garbageTypeDataInfo(){
    let startTimeStr = "";
    let endTimeStr = "";
    if(props.type == 'year'){
      startTimeStr = props.startTime + "-01-01 00:00:00"
      endTimeStr = props.endTime + "-12-31 23:59:59"
    }
    else if(props.type == 'month'){
      startTimeStr = props.startTime + "-01 00:00:00"
      const monthStr = props.endTime.substring(5)
      if(monthStr == "01" || monthStr == "03" || monthStr == "05" || monthStr == "07" || monthStr == "08" || monthStr == "10" || monthStr == "12"){
        endTimeStr = props.endTime + "-31 23:59:59"
      }
      else if(monthStr == "02"){
        //不计算是否闰年，直接到三月一号
        endTimeStr = props.endTime.substring(0, 4) + "-03-01 00:00:00"
      }
      else{
        endTimeStr = props.endTime + "-30 23:59:59"
      }
    }
    else if(props.type == 'date'){
      startTimeStr = props.startTime + " 00:00:00"
      endTimeStr = props.endTime + " 23:59:59"
    }

    pieLoading.value = true;
    pieData.value = [];
    garbageTypeData({
      startTime: startTimeStr,
      endTime: endTimeStr
    }).then((res) => {
      if (res.success) {
        for(let item of res.result){
          pieData.value.push({
            name: item.product,
            value: item.totalNet/1000
            //name: item.garbageType,
            //value: item.totalWeightNet
          });
        }
      }
      pieLoading.value = false;
    });
  }

  
  watch(
    () => props.loading,
    () => {
      if (props.loading) {
        return;
      }

      garbageTypeDataInfo();
    },
    { immediate: true }
  );
</script>

<style>
  .bar-loading{
    height: 40vh; 
    width: 100%;
    display: flex;
    justify-content: center;
    align-items: center;
  }
</style>