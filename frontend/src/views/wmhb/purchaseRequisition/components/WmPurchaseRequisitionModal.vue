<template>
  <BasicModal v-bind="$attrs" @register="registerModal" destroyOnClose :title="title" :width="800" @ok="handleSubmit">
    <br />
    <BasicForm @register="registerForm" name="WmPurchaseRequisitionForm" />
    <div style="margin-bottom: 30px"></div>
    <WmPurchaseRequisitionDetailList v-if="reqId" :req-id="reqId" />
    <template #appendFooter>
      <a-button type="primary" :disabled="applyDisable" @click="sendApply">审批</a-button>
    </template>
    <GateWayModal @register="registerGwModal" @success="handleGwSuccess" />
  </BasicModal>
</template>

<script lang="ts" setup>
import { ref, computed, unref } from 'vue';
import { BasicModal, useModal, useModalInner } from '/@/components/Modal';
import { BasicForm, useForm } from '/@/components/Form/index';
import { formSchema } from '../WmPurchaseRequisition.data';
import { saveOrUpdate } from '../WmPurchaseRequisition.api';
import WmPurchaseRequisitionDetailList from "@/views/wmhb/purchaseRequisition/WmPurchaseRequisitionDetailList.vue";
import { usePermission } from '/@/hooks/web/usePermission';
import { useMessage } from "@/hooks/web/useMessage";
import GateWayModal from '/@/components/ApplyModal/GateWay.vue'
import { getProcessDataList } from "@/views/activiti/modules/ActReModel.api";
import { isArray } from "@/utils/is";

// Emits声明
const emit = defineEmits(['register', 'success']);
const isUpdate = ref(true);
const isDetail = ref(false);
const reqId = ref(null) //采购申请ID
const { createMessage } = useMessage()
const [registerGwModal, { openModal }] = useModal();
const applyDisable = ref(true)      //审批按钮是否禁用
const applyModelKey = ref(null)     //模型key

//表单配置
const [registerForm, { setProps, resetFields, setFieldsValue, validate, scrollToField }] = useForm({
  labelWidth: 150,
  schemas: formSchema,
  showActionButtonGroup: false,
  baseColProps: { span: 24 }
});
//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  //重置表单
  await resetFields();
  setModalProps({ confirmLoading: false, showCancelBtn: !!data?.showFooter, showOkBtn: !!data?.showFooter });
  isUpdate.value = !!data?.isUpdate;
  isDetail.value = !!data?.showFooter;

  reqId.value = null
  applyModelKey.value = data.applyKey  //模型key
  dealApplyBtnStat(data.record)        //审批按钮是否禁用

  if (unref(isUpdate)) {
    reqId.value = data.record.id
    //表单赋值
    await setFieldsValue({
      ...data.record,
    });
  }
  // 隐藏底部时禁用整个表单
  setProps({ disabled: !data?.showFooter })
});
//设置标题
const title = computed(() => (!unref(isUpdate) ? '新增' : !unref(isDetail) ? '详情' : '编辑'));
//表单提交事件
async function handleSubmit(v) {
  try {
    let values = await validate();
    setModalProps({ confirmLoading: true });
    //提交表单
    reqId.value = await saveOrUpdate(values, isUpdate.value);
    await setFieldsValue({ id: reqId.value })
    isUpdate.value = true
    applyDisable.value = false
    //关闭弹窗
    //closeModal();
    //刷新列表
    emit('success');
  } catch ({ errorFields }) {
    if (errorFields) {
      const firstField = errorFields[0];
      if (firstField) {
        scrollToField(firstField.name, { behavior: 'smooth', block: 'center' });
      }
    }
    return Promise.reject(errorFields);
  } finally {
    setModalProps({ confirmLoading: false });
  }
}

/**
 * 审批按钮是否禁用
 */
function dealApplyBtnStat(record) {
  if (!record) {
    applyDisable.value = true
    return
  }
  applyDisable.value = ![0, 3].includes(record.status)
}

/**
 * 获取可用流程
 * @param modelKey 
 */
async function findApplyFlow(modelKey) {
  const result = await getProcessDataList({ status: 1, roles: true })
  if (isArray(result)) {
    return result.find(flow => flow.processKey == modelKey)
  }
  return null
}

/**
 * 提交审批
 */
async function sendApply() {
  let values = await validate();
  setModalProps({ confirmLoading: true });
  //提交表单
  reqId.value = await saveOrUpdate(values, isUpdate.value);
  await setFieldsValue({ id: reqId.value })
  isUpdate.value = true
  if (!applyModelKey.value) {
    createMessage.error("未知流程!")
    return
  }
  const flow = await findApplyFlow(applyModelKey.value)
  if (!flow) {
    createMessage.error("流程未定义!")
    return
  }
  const formdata = {
    title: values.name,
    procDefId: flow?.id,
    procDeTitle: flow?.name,
    processKey: flow?.processKey,
    tableName: flow?.businessTable,
    name: flow?.name,
    tableId: reqId.value
  }
  openModal(true, {
    record: formdata
  })

}

function handleGwSuccess() {
  closeModal()
  emit('success');
}
</script>

<style lang="less" scoped>
/** 时间和数字输入框样式 */
:deep(.ant-input-number) {
  width: 100%;
}

:deep(.ant-calendar-picker) {
  width: 100%;
}
</style>