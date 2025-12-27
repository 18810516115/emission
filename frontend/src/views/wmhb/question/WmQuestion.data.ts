import { BasicColumn } from '/@/components/Table';
import { FormSchema } from '/@/components/Table';
import { rules } from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
  {
    title: '问题标题',
    align: "center",
    dataIndex: 'title'
  },
  {
    title: '问题描述',
    align: "center",
    dataIndex: 'description',
    ellipsis: true
  },
  {
    title: '问题答案',
    align: "center",
    dataIndex: 'answer',
    ellipsis: true
  },
  {
    title: '备注',
    align: "center",
    dataIndex: 'remark',
    ellipsis: true
  },
  {
    title: '状态',
    align: "center",
    dataIndex: 'status',
    customRender: ({ text }) => {
      return render.renderDictNativeByCode(text, 'question_status', true)
    }
  },
  {
    title: '文件',
    align: "center",
    dataIndex: 'file',
  },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
  {
    label: '问题标题',
    field: 'title',
    component: 'Input'
  },
  {
    label: '问题描述',
    field: 'description',
    component: 'Input'
  }
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '问题标题',
    field: 'title',
    component: 'Input',
  },
  {
    label: '问题描述',
    field: 'description',
    component: 'InputTextArea',
  },
  {
    label: '问题答案',
    field: 'answer',
    component: 'InputTextArea',
  },
  {
    label: '备注',
    field: 'remark',
    component: 'Input',
  },
  {
    label: '文件',
    field: 'file',
    component: 'JUpload',
    componentProps: {
    },
  },
  // TODO 主键隐藏字段，目前写死为ID
  {
    label: '',
    field: 'id',
    component: 'Input',
    show: false
  },
];

// 高级查询数据
export const superQuerySchema = {
  title: { title: '问题标题', order: 0, view: 'text', type: 'string', },
  description: { title: '问题描述', order: 1, view: 'textarea', type: 'string', },
  answer: { title: '问题答案', order: 2, view: 'textarea', type: 'string', },
  remark: { title: '备注', order: 3, view: 'text', type: 'string', },
  status: { title: '状态', order: 4, view: 'text', type: 'string', },
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[] {
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}