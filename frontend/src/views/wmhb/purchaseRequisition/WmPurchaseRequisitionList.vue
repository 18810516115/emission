<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" :rowSelection="rowSelection" @selectionChange="selectionChange">
      <!--插槽:table标题-->
      <template #tableTitle>
        <a-button type="primary" v-auth="'wmhb:wm_purchase_requisition:add'" @click="handleAdd"
          preIcon="ant-design:plus-outlined"> 新增</a-button>
        <a-button type="primary" v-auth="'wmhb:wm_purchase_requisition:exportXls'" preIcon="ant-design:export-outlined"
          @click="onExportXls"> 导出</a-button>
        <j-upload-button type="primary" v-auth="'wmhb:wm_purchase_requisition:importExcel'"
          preIcon="ant-design:import-outlined" @click="onImportXls">导入</j-upload-button>
        <a-button type="success" v-if="selectedRowKeys.length == 1 && canApply" :disabled="!canApply"
          @click="requitionApply" preIcon="ant-design:check-outlined">审核</a-button>
        <a-dropdown v-if="selectedRowKeys.length > 0">
          <template #overlay>
            <a-menu>
              <a-menu-item key="1" @click="batchHandleDelete">
                <Icon icon="ant-design:delete-outlined"></Icon>
                删除
              </a-menu-item>
            </a-menu>
          </template>
          <a-button v-auth="'wmhb:wm_purchase_requisition:deleteBatch'">批量操作
            <Icon icon="mdi:chevron-down"></Icon>
          </a-button>
        </a-dropdown>
        <!-- 高级查询 -->
        <super-query :config="superQueryConfig" @search="handleSuperQuery" />
      </template>
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" :dropDownActions="getDropDownAction(record)" />
      </template>
      <!--字段回显插槽-->
      <template v-slot:bodyCell="{ column, record, index, text }">
      </template>
    </BasicTable>
    <!-- 表单区域 -->
    <WmPurchaseRequisitionModal @register="registerModal" @success="handleSuccess"></WmPurchaseRequisitionModal>
    <ApplyModal @register="regApplyModal" @success="handleSuccess"></ApplyModal>
  </div>
</template>

<script lang="ts" name="wmhb-wmPurchaseRequisition" setup>
import { ref, reactive, computed, unref } from 'vue';
import { BasicTable, useTable, TableAction } from '/@/components/Table';
import { useModal } from '/@/components/Modal';
import { useListPage } from '/@/hooks/system/useListPage'
import WmPurchaseRequisitionModal from './components/WmPurchaseRequisitionModal.vue'
import { columns, searchFormSchema, superQuerySchema } from './WmPurchaseRequisition.data';
import { list, deleteOne, batchDelete, getImportUrl, getExportUrl } from './WmPurchaseRequisition.api';
import { downloadFile } from '/@/utils/common/renderUtils';
import { useUserStore } from '/@/store/modules/user';
import { usePermission } from '/@/hooks/web/usePermission';
import ApplyModal from "@/components/ApplyModal/index.vue";
import { ApplyEnum } from "@/components/ApplyModal/ApplyConstant";

const queryParam = reactive<any>({});
const checkedKeys = ref<Array<string | number>>([]);
const userStore = useUserStore();
const { hasPermission } = usePermission();
const canApply = ref(false);

//注册model
const [registerModal, { openModal }] = useModal();
const [regApplyModal, { openModal: openApply }] = useModal()

//注册table数据
const { prefixCls, tableContext, onExportXls, onImportXls } = useListPage({
  tableProps: {
    title: '采购申请',
    api: list,
    columns,
    canResize: false,
    formConfig: {
      //labelWidth: 120,
      schemas: searchFormSchema,
      autoSubmitOnEnter: true,
      showAdvancedButton: true,
      fieldMapToNumber: [
      ],
      fieldMapToTime: [
      ],
    },
    actionColumn: {
      width: 120,
      fixed: 'right'
    },
    beforeFetch: (params) => {
      return Object.assign(params, queryParam);
    },
  },
  exportConfig: {
    name: "采购申请",
    url: getExportUrl,
    params: queryParam,
  },
  importConfig: {
    url: getImportUrl,
    success: handleSuccess
  },
})

const [registerTable, { reload }, { rowSelection, selectedRowKeys, selectedRows }] = tableContext

// 高级查询配置
const superQueryConfig = reactive(superQuerySchema);

/**
 * 高级查询事件
 */
function handleSuperQuery(params) {
  Object.keys(params).map((k) => {
    queryParam[k] = params[k];
  });
  reload();
}
/**
 * 新增事件
 */
function handleAdd() {
  openModal(true, {
    applyKey: ApplyEnum.PURCHASEREQUISITION, //模型KEY
    isUpdate: false,
    showFooter: true,
  });
}
/**
 * 编辑事件
 */
function handleEdit(record: Recordable) {
  openModal(true, {
    applyKey: ApplyEnum.PURCHASEREQUISITION, //模型KEY
    record,
    isUpdate: true,
    showFooter: true,
  });
}
/**
 * 详情
*/
function handleDetail(record: Recordable) {
  openModal(true, {
    record,
    isUpdate: true,
    showFooter: false,
  });
}
/**
 * 删除事件
 */
async function handleDelete(record) {
  await deleteOne({ id: record.id }, handleSuccess);
}
/**
 * 批量删除事件
 */
async function batchHandleDelete() {
  await batchDelete({ ids: selectedRowKeys.value }, handleSuccess);
}
/**
 * 成功回调
 */
function handleSuccess() {
  (selectedRowKeys.value = []) && reload();
}
/**
   * 操作栏
   */
function getTableAction(record) {
  return [
    {
      label: '编辑',
      onClick: handleEdit.bind(null, record),
      auth: 'wmhb:wm_purchase_requisition:edit'
    }
  ]
}

/**
 * 下拉操作栏
 */
function getDropDownAction(record) {
  return [
    {
      label: '详情',
      onClick: handleDetail.bind(null, record),
    }, {
      label: '删除',
      popConfirm: {
        title: '是否确认删除',
        confirm: handleDelete.bind(null, record),
        placement: 'topLeft',
      },
      auth: 'wmhb:wm_purchase_requisition:delete'
    }
  ]
}

function selectionChange({ rows }) {
  if (rows.length > 1 || !rows.length) {
    canApply.value = false
  }
  else {
    canApply.value = [0, 3].includes(rows[0].status)
  }
}

/**
 * 提交审批
 */
function requitionApply() {
  const currentRow = selectedRows.value[0]
  const applyKey = ApplyEnum.PURCHASEREQUISITION
  openApply(true, {
    title: currentRow.name || '',
    withApply: true, //是否由审批流按钮
    formDisable: false,
    dateSet: true, //是否对数据进行设置
    isNew: false, //是否新增数据或更新数据
    isNewFlow: false,
    showFooter: true, //是否显示底部操作行
    applyKey,
    record: currentRow
  })

}

</script>

<style lang="less" scoped>
:deep(.ant-picker),
:deep(.ant-input-number) {
  width: 100%;
}
</style>