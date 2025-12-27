import { defHttp } from '/@/utils/http/axios';
import { useMessage } from "/@/hooks/web/useMessage";

const { createConfirm } = useMessage();

enum Api {
  list = '/wmhb/weightStation/list',
  save = '/wmhb/weightStation/add',
  edit = '/wmhb/weightStation/edit',
  deleteOne = '/wmhb/weightStation/delete',
  deleteBatch = '/wmhb/weightStation/deleteBatch',
  importExcel = '/wmhb/weightStation/importExcel',
  exportXls = '/wmhb/weightStation/exportXls',
  rangeByVehicleNo = '/wmhb/weightStation/rangeByVehicleNo',
  garbageTypeData = '/wmhb/weightStation/garbageTypeData',
}
/**
 * 导出api
 * @param params
 */
export const getExportUrl = Api.exportXls;
/**
 * 导入api
 */
export const getImportUrl = Api.importExcel;
/**
 * 列表接口
 * @param params
 */
export const list = (params) =>
  defHttp.get({ url: Api.list, params });

/**
 * 删除单个
 */
export const deleteOne = (params, handleSuccess) => {
  return defHttp.delete({ url: Api.deleteOne, params }, { joinParamsToUrl: true }).then(() => {
    handleSuccess();
  });
}
/**
 * 批量删除
 * @param params
 */
export const batchDelete = (params, handleSuccess) => {
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: '是否删除选中数据',
    okText: '确认',
    cancelText: '取消',
    onOk: () => {
      return defHttp.delete({ url: Api.deleteBatch, data: params }, { joinParamsToUrl: true }).then(() => {
        handleSuccess();
      });
    }
  });
}
/**
 * 保存或者更新
 * @param params
 */
export const saveOrUpdate = (params, isUpdate) => {
  let url = isUpdate ? Api.edit : Api.save;
  return defHttp.post({ url: url, params });
}

/**
 * 按车牌获取时间范围内数据
 */
export const rangeByVehicleNo = (params = {}) => defHttp.get({ url: Api.rangeByVehicleNo, params }, { isTransformResponse: false });

/**
 * 获取垃圾类型数据
 */
export const garbageTypeData = (params = {}) => defHttp.get({ url: Api.garbageTypeData, params }, { isTransformResponse: false });
