package org.jeecg.modules.activiti.constant;

/**
 * @Description: 通用常量
 * @author: jeecg-boot
 */
public interface CommonConstant {

    /**
     * 草稿
     */
    String COMMON_AUDIT_STATUS_0 = "0";
    /**
     * 审批中
     */
    String COMMON_AUDIT_STATUS_1 = "1";
    /**
     * 审批通过
     */
    String COMMON_AUDIT_STATUS_2 = "2";
    /**
     * 驳回
     */
    String COMMON_AUDIT_STATUS_3 = "3";
    /**
     * 已过期
     */
    String COMMON_AUDIT_STATUS_4 = "4";
    /**
     * 草稿
     */
    String COMMON_PROC_STATUS_0 = "0";
    /**
     * 处理中
     */
    String COMMON_PROC_STATUS_1 = "1";
    /**
     * 已结束
     */
    String COMMON_PROC_STATUS_2 = "2";

    String DEFAULT_STATUS_FIELD = "status";
    String BIZ_SUPPLIER_STATUS_FIELD = "base_examine_flag";

    /**
     * 业务表
     */
    String TABLE_BIZ_PURCHASE_REQUISITION = "biz_purchase_requisition";
    String TABLE_BIZ_INQUIRY = "biz_inquiry";
    String TABLE_BIZ_COMPARISON = "biz_comparison";
}
