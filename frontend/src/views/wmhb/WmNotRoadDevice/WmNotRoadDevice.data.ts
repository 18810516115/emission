import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '环保登记编码',
    align:"center",
    dataIndex: 'envRegisterCode'
   },
   {
    title: '机械生产日期',
    align:"center",
    dataIndex: 'machineProduceDate',
    customRender:({text}) =>{
      text = !text ? "" : (text.length > 10 ? text.substr(0,10) : text);
      return text;
    },
   },
   {
    title: '车牌号码',
    align:"center",
    dataIndex: 'carNo'
   },
   {
    title: '排放标准',
    align:"center",
    dataIndex: 'effluentStandard'
   },
   {
    title: '燃料类型',
    align:"center",
    dataIndex: 'fuelCategory'
   },
   {
    title: '机械种类',
    align:"center",
    dataIndex: 'machineCategory'
   },
   {
    title: '产品识别码',
    align:"center",
    dataIndex: 'envCode'
   },
   {
    title: '机械型号',
    align:"center",
    dataIndex: 'machineModel'
   },
   {
    title: '发动机型号',
    align:"center",
    dataIndex: 'engineModel'
   },
   {
    title: '发动机生产厂',
    align:"center",
    dataIndex: 'engineFactory'
   },
   {
    title: '发动机编号',
    align:"center",
    dataIndex: 'engineSn'
   },
   {
    title: '整车（机）铭牌',
    align:"center",
    dataIndex: 'carNameplate'
   },
   {
    title: '发动机铭牌',
    align:"center",
    dataIndex: 'engineNameplate'
   },
   {
    title: '机械环保标签',
    align:"center",
    dataIndex: 'envTag'
   },
   {
    title: '所属人 （单位）',
    align:"center",
    dataIndex: 'ownBy'
   },
   {
    title: '附件',
    align:"center",
    dataIndex: 'file',
   },
   {
    title: '设备照片',
    align:"center",
    dataIndex: 'img',
    customRender:render.renderImage,
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
  {
    label: '车牌号码',
    field: 'carNo',
    component: 'Input'
  },
  {
    label: '机械生产日期',
    field: 'machineProduceDate',
    component: 'DatePicker',
    componentProps: {
      //日期格式化
      format: 'YYYY-MM-DD',//显示的值
      valueFormat: 'YYYY-MM-DD',//传递的值
    },
  }
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '环保登记编码',
    field: 'envRegisterCode',
    component: 'Input',
  },
  {
    label: '机械生产日期',
    field: 'machineProduceDate',
    component: 'DatePicker',
    componentProps: {
      valueFormat: 'YYYY-MM-DD'
    },
  },
  {
    label: '车牌号码',
    field: 'carNo',
    component: 'Input',
  },
  {
    label: '排放标准',
    field: 'effluentStandard',
    component: 'Input',
  },
  {
    label: '燃料类型',
    field: 'fuelCategory',
    component: 'Input',
  },
  {
    label: '机械种类',
    field: 'machineCategory',
    component: 'Input',
  },
  {
    label: '产品识别码',
    field: 'envCode',
    component: 'Input',
  },
  {
    label: '机械型号',
    field: 'machineModel',
    component: 'Input',
  },
  {
    label: '发动机型号',
    field: 'engineModel',
    component: 'Input',
  },
  {
    label: '发动机生产厂',
    field: 'engineFactory',
    component: 'Input',
  },
  {
    label: '发动机编号',
    field: 'engineSn',
    component: 'Input',
  },
  {
    label: '整车（机）铭牌',
    field: 'carNameplate',
    component: 'Input',
  },
  {
    label: '发动机铭牌',
    field: 'engineNameplate',
    component: 'Input',
  },
  {
    label: '机械环保标签',
    field: 'envTag',
    component: 'Input',
  },
  {
    label: '所属人 （单位）',
    field: 'ownBy',
    component: 'Input',
  },
  {
    label: '附件',
    field: 'file',
    component: 'JUpload',
    componentProps:{
     },
  },
  {
    label: '设备照片',
    field: 'img',
     component: 'JImageUpload',
     componentProps:{
        fileMax: 0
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
  envRegisterCode: {title: '环保登记编码',order: 0,view: 'text', type: 'string',},
  machineProduceDate: {title: '机械生产日期',order: 1,view: 'date', type: 'string',},
  carNo: {title: '车牌号码',order: 2,view: 'text', type: 'string',},
  effluentStandard: {title: '排放标准',order: 3,view: 'text', type: 'string',},
  fuelCategory: {title: '燃料类型',order: 4,view: 'text', type: 'string',},
  machineCategory: {title: '机械种类',order: 5,view: 'text', type: 'string',},
  envCode: {title: '产品识别码',order: 6,view: 'text', type: 'string',},
  machineModel: {title: '机械型号',order: 7,view: 'text', type: 'string',},
  engineModel: {title: '发动机型号',order: 8,view: 'text', type: 'string',},
  engineFactory: {title: '发动机生产厂',order: 9,view: 'text', type: 'string',},
  engineSn: {title: '发动机编号',order: 10,view: 'text', type: 'string',},
  carNameplate: {title: '整车（机）铭牌',order: 11,view: 'text', type: 'string',},
  engineNameplate: {title: '发动机铭牌',order: 12,view: 'text', type: 'string',},
  envTag: {title: '机械环保标签',order: 13,view: 'text', type: 'string',},
  ownBy: {title: '所属人 （单位）',order: 14,view: 'text', type: 'string',},
  file: {title: '附件',order: 15,view: 'file', type: 'string',},
  img: {title: '设备照片',order: 16,view: 'image', type: 'string',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}