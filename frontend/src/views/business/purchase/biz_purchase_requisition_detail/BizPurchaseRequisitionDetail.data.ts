import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { defHttp } from '/@/utils/http/axios';
//列表数据
export const columns: BasicColumn[] = [
   {
     title:'物料名称',
     align:'center',
     dataIndex:'materialName'
   },
   {
    title: '申请单ID',
    align:"center",
    dataIndex: 'wmPurchaseRequisitionId',
    defaultHidden: true
   },
   {
    title: '需求池流水号',
    align:"center",
    dataIndex: 'requisitionDetailCode'
   },
   {
    title: '申请数量',
    align:"center",
    dataIndex: 'applyQuantity'
   },
   {
    title: '采购员',
    align:"center",
    dataIndex: 'purchaserId_dictText'
   },
   {
    title: '参考供应商',
    align:"center",
    dataIndex: 'suggestSupplierName'
   },
   {
    title: '到货日期',
    align:"center",
    dataIndex: 'arrivalDate'
   },
   {
    title: '是否进入需求池',
    align:"center",
    dataIndex: 'isActivate',
    customRender:({text})=>{
      return text==1?'是':'否'
    }
   },
  //  {
  //   title: '寻源进度状态',
  //   align:"center",
  //   dataIndex: 'progressStatus',
  //   customRender:({text})=>{
  //     return render.renderDict(text,'progress_status')
  //   }
  //  },
  //  {
  //   title: '需求是否明确',
  //   align:"center",
  //   dataIndex: 'isClear',
  //   customRender:({text})=>{
  //     return text==1?'是':'否'
  //   }
  //  },
   {
    title: '备注',
    align:"center",
    dataIndex: 'remark'
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
  {
    label: '物料名称',
    field: 'materialName',
    component: 'Input',
  },
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '申请单ID',
    field: 'wmPurchaseRequisitionId',
    component: 'Input',
    show:({values})=>{
      return values.id
    },
    componentProps:{
      disabled:true
    }
  },
  {
    label: '需求池编码',
    field: 'requisitionDetailCode',
    component: 'Input',
    show:({values})=>{
      return values.id
    },
    componentProps:{
      disabled:true
    }
  },
  {
    label: '申请数量',
    field: 'applyQuantity',
    component: 'InputNumber',
  },
  {
    label: '采购员',
    field: 'purchaserUser',
    component: 'JSelectUser',
    componentProps: {
      multiple: '0',
      rowKey: 'id',
      labelKey: 'realname',
      maxSelectCount: 1,
    },
  },
  {
    label: '到货日期',
    field: 'arrivalDate',
    component: 'DatePicker',
    componentProps: {
       showTime: false,
       valueFormat: 'YYYY-MM-DD'
     },
  },
  {
    label: '是否进入需求池',
    field: 'isActivate',
    defaultValue:1,
    component: 'JSwitch',
    componentProps:{
      options:[1,0]
    },
    ifShow: false
  },
  // {
  //   label: '寻源进度状态',
  //   field: 'progressStatus',
  //   component: 'JDictSelectTag',
  //   componentProps:{
  //     dictCode:'progress_status'
  //   }
  // },
  // {
  //   label: '需求是否明确',
  //   field: 'isClear',
  //   defaultValue:1,
  //   component: 'JSwitch',
  //   componentProps:{
  //     options:[1,0]
  //   }
  // },
  {
    label: '备注',
    field: 'remark',
    component: 'InputTextArea',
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
  wmPurchaseRequisitionId: {title: '申请单ID',order: 0,view: 'text', type: 'string',},
  requisitionDetailCode: {title: '需求池编码(自动生成)',order: 1,view: 'text', type: 'string',},
  applyQuantity: {title: '申请数量',order: 3,view: 'number', type: 'number',},
  purchaserUser: {title: '采购员',order: 4,view: 'text', type: 'string',},
  suggestSupplier: {title: '参考供应商',order: 5,view: 'text', type: 'string',},
  arrivalDate: {title: '到货日期',order: 6,view: 'date', type: 'string',},
  remark: {title: '备注',order: 7,view: 'text', type: 'string',},
  isActivate: {title: '是否进入需求池 0 否 1是',order: 8,view: 'number', type: 'number',},
  //progressStatus: {title: '寻源进度状态 字典值',order: 9,view: 'text', type: 'string',},
  delFlag: {title: '删除标识',order: 10,view: 'number', type: 'number',},
  //isClear: {title: '需求是否明确 0否1是，默认是',order: 11,view: 'number', type: 'number',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}
