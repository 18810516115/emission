package org.jeecg.modules.wmhb.service;

import org.jeecg.modules.wmhb.entity.WmPurchaseRequisition;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @Description: 采购申请
 * @Author: jeecg-boot
 * @Date:   2025-04-22
 * @Version: V1.0
 */
public interface IWmPurchaseRequisitionService extends IService<WmPurchaseRequisition> {
    /**
     * 修改申请单状态
     * @param wmPurchaseRequisitionId
     * @param status
     */
    public void modifyRequisitionStatus(String wmPurchaseRequisitionId, String status);
}
