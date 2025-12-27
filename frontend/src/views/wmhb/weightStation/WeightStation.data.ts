import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { rules } from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
  {
    title: '流水号',
    align: "center",
    dataIndex: 'flowNo',
    minWidth: 120
  },
  {
    title: '车牌号',
    align: "center",
    dataIndex: 'vehicleNo',
    ellipsis: true,
    minWidth: 100
  },
  {
    title: '毛重（KG）',
    align: "center",
    dataIndex: 'weightGross',
    ellipsis: true,
    minWidth: 80
  },
  {
    title: '皮重（KG）',
    align: "center",
    dataIndex: 'weightTare',
    ellipsis: true,
    minWidth: 80
  },
  {
    title: '净重（KG）',
    align: "center",
    dataIndex: 'weightNet',
    minWidth: 80
  },
  {
    title: '垃圾类型',
    align: "center",
    dataIndex: 'garbageType',
    minWidth: 100
  },
  {
    title: '毛重时间',
    align: "center",
    dataIndex: 'timeWeightingG',
    ellipsis: true,
    minWidth: 160
  },
  {
    title: '皮重时间',
    align: "center",
    dataIndex: 'timeWeightingN',
    ellipsis: true,
    minWidth: 160
  },
  {
    title: '来源',
    align: "center",
    dataIndex: 'source',
    ellipsis: true
  },
  {
    title: '运输公司',
    align: "center",
    dataIndex: 'transDept',
    ellipsis: true
  },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
  {
    label: '车牌号',
    field: 'vehicleNo',
    component: 'Input'
  },
  {
    label: '流水号',
    field: 'flowNo',
    component: 'Input'
  },
  {
    label: '称重时间',
    field: 'timeWeightingG',
    component: 'DatePicker',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',//显示的值
      valueFormat: 'YYYY-MM-DD HH:mm:ss',//传递的值
    },
  }
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '流水号',
    field: 'vehicleNo',
    component: 'Input',
  },
  {
    label: '车牌号',
    field: 'vehicleNo',
    component: 'Input',
  },
  {
    label: '毛重（KG）',
    field: 'weightGross',
    component: 'Input',
  },
  {
    label: '皮重（KG）',
    field: 'weightTare',
    component: 'Input',
  },
  {
    label: '净重（KG）',
    field: 'weightNet',
    component: 'Input',
  },
  {
    label: '垃圾类型',
    field: 'garbageType',
    component: 'Input',
  },
  {
    label: '毛重时间',
    field: 'timeWeightingG',
    component: 'DatePicker',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',//显示的值
      valueFormat: 'YYYY-MM-DD HH:mm:ss',//传递的值
    },
  },
  {
    label: '皮重时间',
    field: 'timeWeightingN',
    component: 'DatePicker',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',//显示的值
      valueFormat: 'YYYY-MM-DD HH:mm:ss',//传递的值
    },
  },
  {
    label: '来源',
    field: 'source',
    component: 'Input',
  },
  {
    label: '运输公司',
    field: 'transDept',
    component: 'Input',
  }
];

// 高级查询数据
export const superQuerySchema = {
  vehicleNo: { title: '车牌号', order: 0, view: 'text', type: 'string', },
  flowNo: { title: '流水号', order: 1, view: 'textarea', type: 'string', }
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[] {
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}