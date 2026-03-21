<template>
    <div ref="chartRef" :style="{ height, width }"></div>
  </template>
  <script lang="ts">
    import { defineComponent, PropType, ref, Ref, reactive, watchEffect } from 'vue';
    import { useECharts } from '/@/hooks/web/useECharts';
    import { cloneDeep } from 'lodash-es';
    export default defineComponent({
      name: 'BarMultiGroup',
      props: {
        chartData: {
          type: Object,
          default: () => {},
          required: true,
        },
        option: {
          type: Object,
          default: () => ({}),
        },
        type: {
          type: String as PropType<string>,
          default: 'bar',
        },
        width: {
          type: String as PropType<string>,
          default: '100%',
        },
        height: {
          type: String as PropType<string>,
          default: 'calc(100vh - 78px)',
        },
        // update-begin--author:liaozhiyang---date:20240407---for：【QQYUN-8762】首页默认及echars颜色调整
        seriesColor: {
          type: Array,
          default: () => [],
        },
        // update-end--author:liaozhiyang---date:20240407---for：【QQYUN-8762】首页默认及echars颜色调整
      },
      emits: ['click'],
      setup(props, { emit }) {
        const chartRef = ref<HTMLDivElement | null>(null);
        const { setOptions, getInstance } = useECharts(chartRef as Ref<HTMLDivElement>);
        const option = reactive({
          tooltip: {
            trigger: 'axis',
            axisPointer: {
              type: 'shadow',
              label: {
                show: true,
                backgroundColor: '#333',
              },
            },
          },
          legend: {
            top: 30,
          },
          grid: {
            top: 60,
          },
          xAxis: [
              {
                  type: 'category',
                  axisTick: { show: false },
                  data: []
              }
          ],
          yAxis: [
              {
                  type: 'value'
              }
          ],
          series: [],
        });
  
        watchEffect(() => {
          props.chartData && initCharts();
        });
  
        function initCharts() {
          if (props.option) {
            Object.assign(option, cloneDeep(props.option));
          }
          
          option.series = props.chartData.series;
          option.xAxis[0].data = props.chartData.category;
          setOptions(option);
          getInstance()?.off('click', onClick);
          getInstance()?.on('click', onClick);
        }
  
        function onClick(params) {
          emit('click', params);
        }
  
        return { chartRef };
      },
    });
  </script>
  