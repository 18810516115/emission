package org.jeecg.modules.wmhb.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.wmhb.DTO.res.TimeData;
import org.jeecg.modules.wmhb.DTO.res.TradeGroupResDTO;
import org.jeecg.modules.wmhb.entity.Trade;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 托利多地磅数据
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface TradeMapper extends BaseMapper<Trade> {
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

    /**
     * 查询指定时间内日月年累计数据
     * @param startTime
     * @param endTime
     * @return
     */
    public List<TimeData> rangeTimeData(String startTime, String endTime);
}
