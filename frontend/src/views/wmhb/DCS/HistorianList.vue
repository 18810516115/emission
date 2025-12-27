<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable">
      <!--插槽:table标题-->
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" :dropDownActions="getDropDownAction(record)" />
      </template>
      <!--字段回显插槽-->
      <template v-slot:bodyCell="{ column, record, index, text }">
        <template v-if="column.dataIndex === 'file'">
          <!--文件字段回显插槽-->
          <span v-if="!text" style="font-size: 12px;font-style: italic;">无文件</span>
          <a-button v-else :ghost="true" type="primary" preIcon="ant-design:download-outlined" size="small"
            @click="downloadFile(text)">下载</a-button>
        </template>
        <template v-if="column.dataIndex == 'cnName'">
          <div class="wm-link-span" @click.stop="showModal(record)">{{ text }}</div>
        </template>
      </template>
    </BasicTable>
    <!-- 表单区域 -->
    <HistorianModal @register="registerModal" @success="handleSuccess"></HistorianModal>
    <a-modal v-model:open="open" title="历史数据趋势图" @ok="handleOk" :width="1200" :destroyOnClose="true" cancelText="关闭">
      <HistorianChart :tagname="selectTagName" :cnname="selectCnName"></HistorianChart>
    </a-modal>
  </div>
</template>

<script lang="ts" name="wmhb-historian" setup>
import { ref, reactive, computed, unref } from 'vue';
import { BasicTable, useTable, TableAction } from '/@/components/Table';
import { useModal } from '/@/components/Modal';
import { useListPage } from '/@/hooks/system/useListPage'
import HistorianModal from './components/HistorianModal.vue'
import { columns, searchFormSchema, superQuerySchema } from './Historian.data';
import { list, deleteOne, batchDelete, getImportUrl, getExportUrl } from './Historian.api';
import { downloadFile } from '/@/utils/common/renderUtils';
import { useUserStore } from '/@/store/modules/user';
import HistorianChart from './components/HistorianChart.vue';
const queryParam = reactive<any>({});
const checkedKeys = ref<Array<string | number>>([]);
const userStore = useUserStore();
const selectTagName = ref("");
const selectCnName = ref("");
const open = ref(false);
//注册model
const [registerModal, { openModal }] = useModal();
//注册table数据
const { prefixCls, tableContext, onExportXls, onImportXls } = useListPage({
  tableProps: {
    title: 'DCS历史数据',
    api: list,
    columns,
    canResize: false,
    showIndexColumn: true,
    pagination: {
      pageSize: 15, // 设置每页请求数量为15
      showSizeChanger: true, // 是否允许用户改变每页显示的数量
      pageSizeOptions: ['10', '15', '20'], // 可供选择的每页数量选项
    },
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
      width: 70,
      fixed: 'right'
    },
    beforeFetch: (params) => {
      return Object.assign(params, queryParam);
    },
    defSort: {
      column: 'datetime',
      order: 'desc',
    },
  },
  exportConfig: {
    name: "DCS数据",
    url: getExportUrl,
    params: queryParam,
  },
  importConfig: {
    url: getImportUrl,
    success: handleSuccess
  },
})

const [registerTable, { reload }, { rowSelection, selectedRowKeys }] = tableContext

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
    isUpdate: false,
    showFooter: true,
  });
}
/**
 * 编辑事件
 */
function handleEdit(record: Recordable) {
  openModal(true, {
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
      label: '详情',
      onClick: handleDetail.bind(null, record)
    }
  ]
}
/**
   * 下拉操作栏
   */
function getDropDownAction(record) {
  return [

  ]
}

function showModal(item: Recordable) {
  open.value = true;
  selectTagName.value = item.tagName;
  selectCnName.value = item.cnName;
}

function handleOk() {
  open.value = false
}



</script>

<style lang="less" scoped>
:deep(.ant-picker),
:deep(.ant-input-number) {
  width: 100%;
}

.wm-link-span {
  color: #07f;
  text-decoration: underline;
  cursor: pointer;
}
</style>