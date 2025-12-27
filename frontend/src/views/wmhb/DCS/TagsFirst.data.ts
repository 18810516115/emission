import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { rules } from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
  {
    title: '中文名称',
    align: "center",
    dataIndex: 'name',
    minWidth: 120
  },
  {
    title: '变量名',
    align: "center",
    dataIndex: 'value',
    ellipsis: true,
    minWidth: 100
  },
  {
    title: '组名',
    align: "center",
    dataIndex: 'groupname',
    ellipsis: true,
    minWidth: 80
  },
  {
    title: 'OPC服务器',
    align: "center",
    dataIndex: 'opcname',
    ellipsis: true,
    minWidth: 80
  },
  {
    title: '创建时间',
    align: "center",
    dataIndex: 'created',
    ellipsis: true,
    minWidth: 80
  }
];
//查询数据
export const searchFormSchema: FormSchema[] = [
  {
    label: '中文名称',
    field: 'name',
    component: 'Input'
  },
  {
    label: '变量名',
    field: 'value',
    component: 'Input'
  }
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '中文名称',
    field: 'name',
    component: 'Input',
  },
  {
    label: '变量名',
    field: 'value',
    component: 'Input',
  },
  {
    label: '创建时间',
    field: 'created',
    component: 'DatePicker',
  },
  {
    label: '组名',
    field: 'groupname',
    component: 'Input',
  },
  {
    label: 'OPC服务器',
    field: 'opcname',
    component: 'Input',
  }
];

// 高级查询数据
export const superQuerySchema = {
  name: { title: '中文名称', order: 0, view: 'text', type: 'string', },
  value: { title: '变量名', order: 1, view: 'text', type: 'string', }
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[] {
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}