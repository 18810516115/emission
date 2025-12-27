import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '出入口编号',
    align:"center",
    dataIndex: 'inOutNo'
   },
   {
    title: '道闸编号',
    align:"center",
    dataIndex: 'barrierGateNo'
   },
   {
    title: '进出厂状态',
    align:"center",
    dataIndex: 'inOutStatus'
   },
   {
    title: '进厂时间',
    align:"center",
    dataIndex: 'inTime'
   },
   {
    title: '出厂时间',
    align:"center",
    dataIndex: 'outTime'
   },
   {
    title: '进厂照片',
    align:"center",
    dataIndex: 'inPhoto'
   },
   {
    title: '出厂照片',
    align:"center",
    dataIndex: 'outPhoto'
   },
   {
    title: '车牌号码',
    align:"center",
    dataIndex: 'carNo'
   },
   {
    title: '号牌颜色',
    align:"center",
    dataIndex: 'numberColor'
   },
   {
    title: '车辆类型',
    align:"center",
    dataIndex: 'carCategory'
   },
   {
    title: '车辆识别代码',
    align:"center",
    dataIndex: 'identifyCode'
   },
   {
    title: '注册登记日期',
    align:"center",
    dataIndex: 'registerDate',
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
    title: '发动机生产厂',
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
    title: '使用性质',
    align:"center",
    dataIndex: 'useFor'
   },
   {
    title: '联网状态',
    align:"center",
    dataIndex: 'onlineStatus_dictText'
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
    title: '运输货物名称',
    align:"center",
    dataIndex: 'freightName'
   },
   {
    title: '运输量',
    align:"center",
    dataIndex: 'freightVolume'
   },
   {
    title: '车队名称',
    align:"center",
    dataIndex: 'teamName'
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
    label: '进厂时间',
    field: 'inTime',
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
    label: '出入口编号',
    field: 'inOutNo',
    component: 'Input',
  },
  {
    label: '道闸编号',
    field: 'barrierGateNo',
    component: 'Input',
  },
  {
    label: '进出厂状态',
    field: 'inOutStatus',
    component: 'Input',
  },
  {
    label: '进厂时间',
    field: 'inTime',
    component: 'DatePicker',
    componentProps: {
       showTime: true,
       valueFormat: 'YYYY-MM-DD HH:mm:ss'
     },
  },
  {
    label: '出厂时间',
    field: 'outTime',
    component: 'DatePicker',
    componentProps: {
       showTime: true,
       valueFormat: 'YYYY-MM-DD HH:mm:ss'
     },
  },
  {
    label: '进厂照片',
    field: 'inPhoto',
    component: 'Input',
  },
  {
    label: '出厂照片',
    field: 'outPhoto',
    component: 'Input',
  },
  {
    label: '车牌号码',
    field: 'carNo',
    component: 'Input',
  },
  {
    label: '号牌颜色',
    field: 'numberColor',
    component: 'Input',
  },
  {
    label: '车辆类型',
    field: 'carCategory',
    component: 'Input',
  },
  {
    label: '车辆识别代码',
    field: 'identifyCode',
    component: 'Input',
  },
  {
    label: '注册登记日期',
    field: 'registerDate',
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
    label: '发动机生产厂',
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
    label: '使用性质',
    field: 'useFor',
    component: 'Input',
  },
  {
    label: '联网状态',
    field: 'onlineStatus',
    defaultValue: "N",
    component: 'JDictSelectTag',
    componentProps:{
        dictCode:"yes_no"
     },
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
    label: '运输货物名称',
    field: 'freightName',
    component: 'Input',
  },
  {
    label: '运输量',
    field: 'freightVolume',
    component: 'Input',
  },
  {
    label: '车队名称',
    field: 'teamName',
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
  inOutNo: {title: '出入口编号',order: 0,view: 'text', type: 'string',},
  barrierGateNo: {title: '道闸编号',order: 1,view: 'text', type: 'string',},
  inOutStatus: {title: '进出厂状态',order: 2,view: 'text', type: 'string',},
  inTime: {title: '进厂时间',order: 3,view: 'datetime', type: 'string',},
  outTime: {title: '出厂时间',order: 4,view: 'datetime', type: 'string',},
  inPhoto: {title: '进厂照片',order: 5,view: 'text', type: 'string',},
  outPhoto: {title: '出厂照片',order: 6,view: 'text', type: 'string',},
  carNo: {title: '车牌号码',order: 7,view: 'text', type: 'string',},
  numberColor: {title: '号牌颜色',order: 8,view: 'text', type: 'string',},
  carCategory: {title: '车辆类型',order: 9,view: 'text', type: 'string',},
  identifyCode: {title: '车辆识别代码',order: 10,view: 'text', type: 'string',},
  registerDate: {title: '注册登记日期',order: 11,view: 'date', type: 'string',},
  carModel: {title: '车辆型号',order: 12,view: 'text', type: 'string',},
  engineModel: {title: '发动机型号',order: 13,view: 'text', type: 'string',},
  engineFactory: {title: '发动机生产厂',order: 14,view: 'text', type: 'string',},
  engineCode: {title: '发动机编号',order: 15,view: 'text', type: 'string',},
  fuelCategory: {title: '燃料类型',order: 16,view: 'text', type: 'string',},
  effluentStandard: {title: '排放标准',order: 17,view: 'text', type: 'string',},
  useFor: {title: '使用性质',order: 18,view: 'text', type: 'string',},
  onlineStatus: {title: '联网状态',order: 19,view: 'list', type: 'string',dictCode: 'yes_no',},
  list: {title: '随车清单',order: 20,view: 'text', type: 'string',},
  drivingLicense: {title: '行驶证',order: 21,view: 'text', type: 'string',},
  freightName: {title: '运输货物名称',order: 22,view: 'text', type: 'string',},
  freightVolume: {title: '运输量',order: 23,view: 'text', type: 'string',},
  teamName: {title: '车队名称',order: 24,view: 'text', type: 'string',},
  file: {title: '附件',order: 25,view: 'file', type: 'string',},
  img: {title: '车辆照片',order: 26,view: 'image', type: 'string',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}