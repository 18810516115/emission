import { defHttp } from '/@/utils/http/axios';
import { useMessage } from "/@/hooks/web/useMessage";

const { createConfirm } = useMessage();

enum Api {
  list = '/wmhb/wmQuestion/list',
  save = '/wmhb/wmQuestion/add',
  edit = '/wmhb/wmQuestion/edit',
  deleteOne = '/wmhb/wmQuestion/delete',
  deleteBatch = '/wmhb/wmQuestion/deleteBatch',
  importExcel = '/wmhb/wmQuestion/importExcel',
  exportXls = '/wmhb/wmQuestion/exportXls',
  release = '/wmhb/wmQuestion/release',
  unRelease = '/wmhb/wmQuestion/unRelease',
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
 * 提交
 * @param params
 */
export const release = (params, handleSuccess) => {
  let url = Api.release;
  return defHttp.post({ url: url, params }).then(() => {
    handleSuccess();
  });
}

/**
 * 撤回
 * @param params
 */
export const unRelease = (params, handleSuccess) => {
  let url = Api.unRelease;
  return defHttp.post({ url: url, params }).then(() => {
    handleSuccess();
  });
}
