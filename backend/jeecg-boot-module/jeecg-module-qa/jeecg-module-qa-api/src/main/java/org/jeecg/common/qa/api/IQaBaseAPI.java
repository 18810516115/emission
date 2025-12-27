package org.jeecg.common.qa.api;

import org.jeecg.common.api.QaCommonAPI;

public interface IQaBaseAPI extends QaCommonAPI {
    /**
     * 采购申请审核后续处理
     */
    void purchaseRequisitionPostProcess(String wmPurchaseRequisitionId, String actStatus);
}
