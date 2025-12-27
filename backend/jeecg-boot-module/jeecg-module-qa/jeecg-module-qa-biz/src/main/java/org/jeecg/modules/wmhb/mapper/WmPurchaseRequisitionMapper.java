package org.jeecg.modules.wmhb.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.wmhb.entity.WmPurchaseRequisition;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 采购申请
 * @Author: jeecg-boot
 * @Date:   2025-04-22
 * @Version: V1.0
 */
public interface WmPurchaseRequisitionMapper extends BaseMapper<WmPurchaseRequisition> {
    /**
     * 修改申请单状态
     * @param wmPurchaseRequisitionId
     * @param status
     */
    public void modifyRequisitionStatus(String wmPurchaseRequisitionId, String status);
}
