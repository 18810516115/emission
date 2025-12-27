import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { rules } from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
  {
    title: '车牌号',
    align: "center",
    dataIndex: 'truckno',
    ellipsis: true,
    minWidth: 100
  },
  {
    title: '毛重（KG）',
    align: "center",
    dataIndex: 'gross',
    ellipsis: true,
    minWidth: 80
  },
  {
    title: '皮重（KG）',
    align: "center",
    dataIndex: 'tare',
    ellipsis: true,
    minWidth: 80
  },
  {
    title: '净重（KG）',
    align: "center",
    dataIndex: 'net',
    minWidth: 80
  },
  {
    title: '垃圾类型',
    align: "center",
    dataIndex: 'product',
    minWidth: 100
  },
  {
    title: '毛重时间',
    align: "center",
    dataIndex: 'grossdatetime',
    ellipsis: true,
    minWidth: 160
  },
  {
    title: '皮重时间',
    align: "center",
    dataIndex: 'taredatetime',
    ellipsis: true,
    minWidth: 160
  },
  {
    title: '来源',
    align: "center",
    dataIndex: 'sender',
    ellipsis: true
  },
  {
    title: '运输公司',
    align: "center",
    dataIndex: 'transporter',
    ellipsis: true
  },
  {
    title: '接收方',
    align: "center",
    dataIndex: 'receiver',
    ellipsis: true
  },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
  {
    label: '车牌号',
    field: 'truckno',
    component: 'Input'
  },
  {
    label: '来源',
    field: 'sender',
    component: 'Input'
  },
  {
    label: '称重时间',
    field: 'grossdatetime',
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
    label: '车牌号',
    field: 'truckno',
    component: 'Input',
  },
  {
    label: '毛重（KG）',
    field: 'gross',
    component: 'Input',
  },
  {
    label: '皮重（KG）',
    field: 'tare',
    component: 'Input',
  },
  {
    label: '净重（KG）',
    field: 'net',
    component: 'Input',
  },
  {
    label: '垃圾类型',
    field: 'product',
    component: 'Input',
  },
  {
    label: '毛重时间',
    field: 'grossdatetime',
    component: 'DatePicker',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',//显示的值
      valueFormat: 'YYYY-MM-DD HH:mm:ss',//传递的值
    },
  },
  {
    label: '皮重时间',
    field: 'taredatetime',
    component: 'DatePicker',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',//显示的值
      valueFormat: 'YYYY-MM-DD HH:mm:ss',//传递的值
    },
  },
  {
    label: '来源',
    field: 'sender',
    component: 'Input',
  },
  {
    label: '运输公司',
    field: 'transporter',
    component: 'Input',
  },
  {
    label: '接收方',
    field: 'receiver',
    component: 'Input',
  }
];

// 高级查询数据
export const superQuerySchema = {
  truckno: { title: '车牌号', order: 0, view: 'text', type: 'string', },
  sender: { title: '来源', order: 1, view: 'text', type: 'string', }
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[] {
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}