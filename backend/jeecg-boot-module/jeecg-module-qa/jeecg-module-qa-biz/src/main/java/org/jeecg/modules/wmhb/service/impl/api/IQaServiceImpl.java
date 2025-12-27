package org.jeecg.modules.wmhb.service.impl.api;

import org.jeecg.common.qa.api.IQaBaseAPI;
import org.jeecg.modules.wmhb.service.IWmPurchaseRequisitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IQaServiceImpl implements IQaBaseAPI {

    @Autowired
    private IWmPurchaseRequisitionService wmPurchaseRequisitionService;

    /**
     * 采购申请审核后续处理
     */
    @Override
    public void purchaseRequisitionPostProcess(String wmPurchaseRequisitionId, String actStatus){
        wmPurchaseRequisitionService.modifyRequisitionStatus(wmPurchaseRequisitionId, actStatus);
    };
}
