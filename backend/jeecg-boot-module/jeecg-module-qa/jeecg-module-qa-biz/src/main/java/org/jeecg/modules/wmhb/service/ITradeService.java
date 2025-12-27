package org.jeecg.modules.wmhb.service;

import org.jeecg.modules.wmhb.DTO.res.TradeGroupResDTO;
import org.jeecg.modules.wmhb.entity.Trade;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 地磅数据（托利多）
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface ITradeService extends IService<Trade> {
    /**
     * 按车牌获取时间范围内数据
     * @param truckno
     * @param startTime
     * @param endTime
     * @return
     */
    public List<Trade> rangeByTruckno(String truckno, String startTime, String endTime);

    /**
     * 获取垃圾类型数据
     * @param startTime
     * @param endTime
     * @return
     */
    public List<TradeGroupResDTO> garbageTypeData(String startTime, String endTime);
}
