import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { rules } from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
  {
    title: '分组名称',
    align: "center",
    dataIndex: 'groupName',
    minWidth: 120,
    ifShow: false
  },
  {
    title: '中文名称',
    align: "center",
    dataIndex: 'cnName',
    minWidth: 120
  },
  {
    title: '点位名称',
    align: "center",
    dataIndex: 'tagName',
    minWidth: 120
  },
  {
    title: '当前值',
    align: "center",
    dataIndex: 'value',
    ellipsis: true,
    minWidth: 100
  },
  {
    title: '采集时间',
    align: "center",
    dataIndex: 'datetime',
    ellipsis: true,
    minWidth: 80
  },
  {
    title: '电厂期数',
    align: "center",
    dataIndex: 'devname',
    ellipsis: true,
    minWidth: 80,
    ifShow: false
  },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
  {
    label: '点位名称',
    field: 'tagName',
    component: 'Input'
  },
  {
    label: '采集时间',
    field: 'datetime',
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
    label: '分组名称',
    field: 'groupName',
    component: 'Input',
  },
  {
    label: '中文名称',
    field: 'cnName',
    component: 'Input',
  },
  {
    label: '点位名称',
    field: 'tagName',
    component: 'Input',
  },
  {
    label: '当前值',
    field: 'value',
    component: 'Input',
  },
  {
    label: '采集时间',
    field: 'datetime',
    component: 'DatePicker',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',
      valueFormat: 'YYYY-MM-DD HH:mm:ss',
    },
  },
  {
    label: '电厂期数',
    field: 'devname',
    component: 'Input',
  }
];

// 高级查询数据
export const superQuerySchema = {
  tagName: { title: '点位名称', order: 0, view: 'text', type: 'string', },
  //datetime: {title: '采集时间',order: 1,view: 'textarea', type: 'string',}
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[] {
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}