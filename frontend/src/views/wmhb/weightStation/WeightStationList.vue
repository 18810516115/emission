<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable">
      <!--插槽:table标题-->
      <template #tableTitle>
        <a-button type="primary" v-auth="'wmhb:wm_question:exportXls'" preIcon="ant-design:export-outlined"
          @click="onExportXls"> 导出</a-button>
        <a-dropdown v-if="selectedRowKeys.length > 0">
          <template #overlay>
            <a-menu>
              <a-menu-item key="1" @click="batchHandleDelete">
                <Icon icon="ant-design:delete-outlined"></Icon>
                删除
              </a-menu-item>
            </a-menu>
          </template>
          <a-button v-auth="'wmhb:wm_question:deleteBatch'">批量操作
            <Icon icon="mdi:chevron-down"></Icon>
          </a-button>
        </a-dropdown>
        <!-- 高级查询 -->
        <super-query :config="superQueryConfig" @search="handleSuperQuery" v-if="false"/>
      </template>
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
        <template v-if="column.dataIndex == 'vehicleNo'">
          <div class="wm-link-span" @click.stop="showModal(record)">{{ text }}</div>
        </template>
        <template v-if="column.dataIndex == 'garbageType'">
          <div class="wm-link-span" @click.stop="showModal2(record)">{{ text }}</div>
        </template>
      </template>
    </BasicTable>
    <!-- 表单区域 -->
    <WeightStationModal @register="registerModal" @success="handleSuccess"></WeightStationModal>
    <a-modal v-model:open="open" title="历史数据趋势图" @ok="handleOk" :width="1200" :destroyOnClose="true" cancelText="关闭">
      <HistorianChart :vehicleNo="selectVehicleNo"></HistorianChart>
    </a-modal>
    <a-modal v-model:open="open2" title="垃圾分类统计" @ok="handleOk2" :width="1200" :destroyOnClose="true" cancelText="关闭">
      <PieChart></PieChart>
    </a-modal>
  </div>
</template>

<script lang="ts" name="wmhb-weightStation" setup>
import { ref, reactive, computed, unref } from 'vue';
import { BasicTable, useTable, TableAction } from '/@/components/Table';
import { useModal } from '/@/components/Modal';
import { useListPage } from '/@/hooks/system/useListPage'
import WeightStationModal from './components/WeightStationModal.vue'
import { columns, searchFormSchema, superQuerySchema } from './WeightStation.data';
import { list, deleteOne, batchDelete, getImportUrl, getExportUrl } from './WeightStation.api';
import { downloadFile } from '/@/utils/common/renderUtils';
import { useUserStore } from '/@/store/modules/user';
import HistorianChart from './components/HistorianChart.vue';
import PieChart from './components/PieChart.vue';

const queryParam = reactive<any>({});
const checkedKeys = ref<Array<string | number>>([]);
const userStore = useUserStore();
const selectVehicleNo = ref("");
const open = ref(false);
const open2 = ref(false);
//注册model
const [registerModal, { openModal }] = useModal();
//注册table数据
const { prefixCls, tableContext, onExportXls, onImportXls } = useListPage({
  tableProps: {
    title: '地磅数据',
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
      column: 'id',
      order: 'desc',
    },
  },
  exportConfig: {
    name: "地磅数据",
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
  selectVehicleNo.value = item.vehicleNo;
}

function handleOk() {
  open.value = false
}

function showModal2(item: Recordable) {
  open2.value = true;
}

function handleOk2() {
  open2.value = false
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