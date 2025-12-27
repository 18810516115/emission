import {BasicColumn} from '/@/components/Table';
import {FormSchema} from '/@/components/Table';
import { rules} from '/@/utils/helper/validator';
import { render } from '/@/utils/common/renderUtils';
import { getWeekMonthQuarterYear } from '/@/utils';
//列表数据
export const columns: BasicColumn[] = [
   {
    title: '申请单号',
    align:"center",
    dataIndex: 'requisitionCode'
   },
   {
    title: '申请人',
    align:"center",
    dataIndex: 'applyUser_dictText'
   },
   {
    title: '需求部门',
    align:"center",
    dataIndex: 'demandDepart_dictText'
   },
   {
    title: '采购部门',
    align:"center",
    dataIndex: 'purchaseDepart_dictText'
   },
   {
    title: '申请总金额',
    align:"center",
    dataIndex: 'totalAmount'
   },
   {
    title: '备注说明',
    align:"center",
    dataIndex: 'remark'
   },
   {
    title: '审批状态',
    align:"center",
    dataIndex: 'status',
    customRender:({text})=>{
      return render.renderDictNativeByCode(text,'approve_status',true)
    }
   },
];
//查询数据
export const searchFormSchema: FormSchema[] = [
];
//表单数据
export const formSchema: FormSchema[] = [
  {
    label: '申请单号',
    field: 'requisitionCode',
    component: 'Input',
  },
  {
    label: '申请人',
    field: 'applyUser',
    required:true,
    component: 'JSelectUser',
    componentProps: {
      multiple: '0',
      isRadioSelection:true,
      rowKey: 'id',
      labelKey: 'realname',
      maxSelectCount: 1,
    },
  },
  {
    label: '需求部门',
    field: 'demandDepart',
    required:true,
    component: 'JSelectDept',
    componentProps: {
      multiple:false,
      defaultExpandLevel:2,
      //是否开启异步加载
      sync: false,
      //是否显示复选框
      checkable: true,
      //是否显示选择按钮
      showButton: false,
      //父子节点选中状态不再关联
      checkStrictly: true,
      //选择框标题
      modalTitle: '部门选择',
      rowKey:'id',
      labelKey:'departName'
    },
  },
  {
    label: '采购部门',
    field: 'purchaseDepart',
    required:true,
    component: 'JSelectDept',
    componentProps: {
      multiple:false,
      defaultExpandLevel:2,
      //是否开启异步加载
      sync: false,
      //是否显示复选框
      checkable: true,
      //是否显示选择按钮
      showButton: false,
      //父子节点选中状态不再关联
      checkStrictly: true,
      //选择框标题
      modalTitle: '部门选择',
      rowKey:'id',
      labelKey:'departName'
    },
  },
  {
    label: '申请总金额',
    field: 'totalAmount',
    component: 'InputNumber',
    suffix: '元',
    componentProps:{
      style: 'width: 100%;'
    }
  },
  {
    label: '备注说明',
    field: 'remark',
    component: 'Input',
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
  requisitionCode: {title: '申请单号',order: 0,view: 'text', type: 'string',},
  applyUser: {title: '申请人',order: 1,view: 'text', type: 'string',},
  demandDepart: {title: '需求部门',order: 2,view: 'text', type: 'string',},
  purchaseDepart: {title: '采购部门',order: 3,view: 'text', type: 'string',},
  totalAmount: {title: '申请总金额',order: 4,view: 'number', type: 'number',},
  remark: {title: '备注说明',order: 5,view: 'text', type: 'string',},
  status: {title: '审批状态',order: 6,view: 'number', type: 'number',},
};

/**
* 流程表单调用这个方法获取formSchema
* @param param
*/
export function getBpmFormSchema(_formData): FormSchema[]{
  // 默认和原始表单保持一致 如果流程中配置了权限数据，这里需要单独处理formSchema
  return formSchema;
}