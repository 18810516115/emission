<template>
    <div style="min-height: 400px">
        <BasicForm @register="registerForm"></BasicForm>
        <BizPurchaseRequisitionDetailList v-if="reqId" :req-id="reqId" />
    </div>
</template>

<script lang="ts">
import { BasicForm, useForm } from '/@/components/Form/index';
import { computed, defineComponent, watch, ref } from 'vue';
import { propTypes } from '/@/utils/propTypes';
import { getBpmFormSchema } from '../WmPurchaseRequisition.data';
import { saveOrUpdate, detail } from '../WmPurchaseRequisition.api';
import BizPurchaseRequisitionDetailList from "../WmPurchaseRequisitionDetailList.vue";

export default defineComponent({
    name: "WmPurchaseRequisitionForm",
    components: {
        BasicForm,
        BizPurchaseRequisitionDetailList
    },
    props: {
        formData: propTypes.object.def({}),
        formBpm: propTypes.bool.def(true),
    },
    setup(props) {
        const [registerForm, { setFieldsValue, setProps, getFieldsValue }] = useForm({
            labelWidth: 150,
            schemas: getBpmFormSchema(props.formData),
            showActionButtonGroup: false,
            baseColProps: { span: 24 }
        });

        const formDisabled = computed(() => {
            if (props.formData.disabled === false) {
                return false;
            }
            return true;
        });

        const reqId = ref(null)

        watch(
            () => props.formData,
            (val) => {
                if (val.tableId) {
                    reqId.value = val.tableId
                }
            },
            { deep: true }
        )


        let formData = {};
        async function initFormData() {
            reqId.value = props.formData.tableId
            let params = { id: props.formData.tableId };
            const data = await detail(params)
            formData = { ...data }
            //设置表单的值
            await setFieldsValue(formData);
            //默认是禁用
            await setProps({ disabled: formDisabled.value })
        }

        async function submitForm() {
            let data = getFieldsValue();
            let params = Object.assign({}, formData, data);
            console.log('表单数据', params)
            await saveOrUpdate(params, true)
        }

        initFormData();

        return {
            reqId,
            registerForm,
            formDisabled,
            submitForm,
        }
    }
});
</script>