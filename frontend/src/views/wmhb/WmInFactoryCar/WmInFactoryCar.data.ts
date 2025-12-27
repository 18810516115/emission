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
    title: '车辆识别代码',
    align:"center",
    dataIndex: 'identifyCode'
   },
   {
    title: '生产日期',
    align:"center",
    dataIndex: 'produceDate',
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
    title: '注册登记日期',
    align:"center",
    dataIndex: 'regosterDate',
    customRender:({text}) =>{
      text = !text ? "" : (text.length > 10 ? text.substr(0,10) : text);
      return text;
    },
   },
   {
    title: '车辆型号',
    align:"center",
    dataIndex: 'carModel'
   },
   {
    title: '发动机型号',
    align:"center",
    dataIndex: 'engineModel'
   },
   {
    title: '发动 机生产厂',
    align:"center",
    dataIndex: 'engineFactory'
   },
   {
    title: '发动机编号',
    align:"center",
    dataIndex: 'engineCode'
   },
   {
    title: '燃料类型',
    align:"center",
    dataIndex: 'fuelCategory'
   },
   {
    title: '排放标准',
    align:"center",
    dataIndex: 'effluentStandard'
   },
   {
    title: '随车清单',
    align:"center",
    dataIndex: 'list'
   },
   {
    title: '行驶证',
    align:"center",
    dataIndex: 'drivingLicense'
   },
   {
    title: '车辆所有人（单位）',
    align:"center",
    dataIndex: 'ownBy'
   },
   {
    title: '附件',
    align:"center",
    dataIndex: 'file',
   },
   {
    title: '车辆照片',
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
    label: '注册登记日期',
    field: 'registerDate',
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
    label: '车辆识别代码',
    field: 'identifyCode',
    component: 'Input',
  },
  {
    label: '生产日期',
    field: 'produceDate',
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
    label: '注册登记日期',
    field: 'regosterDate',
    component: 'DatePicker',
    componentProps: {
      valueFormat: 'YYYY-MM-DD'
    },
  },
  {
    label: '车辆型号',
    field: 'carModel',
    component: 'Input',
  },
  {
    label: '发动机型号',
    field: 'engineModel',
    component: 'Input',
  },
  {
    label: '发动 机生产厂',
    field: 'engineFactory',
    component: 'Input',
  },
  {
    label: '发动机编号',
    field: 'engineCode',
    component: 'Input',
  },
  {
    label: '燃料类型',
    field: 'fuelCategory',
    component: 'Input',
  },
  {
    label: '排放标准',
    field: 'effluentStandard',
    component: 'Input',
  },
  {
    label: '随车清单',
    field: 'list',
    component: 'Input',
  },
  {
    label: '行驶证',
    field: 'drivingLicense',
    component: 'Input',
  },
  {
    label: '车辆所有人（单位）',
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
    label: '车辆照片',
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
  identifyCode: {title: '车辆识别代码',order: 1,view: 'text', type: 'string',},
  produceDate: {title: '生产日期',order: 2,view: 'date', type: 'string',},
  carNo: {title: '车牌号码',order: 3,view: 'text', type: 'string',},
  regosterDate: {title: '注册登记日期',order: 4,view: 'date', type: 'string',},
  carModel: {title: '车辆型号',order: 5,view: 'text', type: 'string',},
  engineModel: {title: '发动机型号',order: 6,view: 'text', type: 'string',},
  engineFactory: {title: '发动 机生产厂',order: 7,view: 'text', type: 'string',},
  engineCode: {title: '发动机编号',order: 8,view: 'text', type: 'string',},
  fuelCategory: {title: '燃料类型',order: 9,view: 'text', type: 'string',},
  effluentStandard: {title: '排放标准',order: 10,view: 'text', type: 'string',},
  list: {title: '随车清单',order: 11,view: 'text', type: 'string',},
  drivingLicense: {title: '行驶证',order: 12,view: 'text', type: 'string',},
  ownBy: {title: '车辆所有人（单位）',order: 13,view: 'text', type: 'string',},
  file: {title: '附件',order: 14,view: 'file', type: 'string',},
  img: {title: '车辆照片',order: 15,view: 'image', type: 'string',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}