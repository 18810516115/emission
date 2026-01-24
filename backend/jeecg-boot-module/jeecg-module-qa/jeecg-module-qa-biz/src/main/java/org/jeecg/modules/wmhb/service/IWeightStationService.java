package org.jeecg.modules.wmhb.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.wmhb.DTO.res.RangeStatisticDTO;
import org.jeecg.modules.wmhb.DTO.res.WeightStationGroupResDTO;
import org.jeecg.modules.wmhb.entity.WeightStation;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 地磅数据
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface IWeightStationService extends IService<WeightStation> {

    IPage<WeightStation> queryPage(Page<WeightStation> page, WeightStation weightStation);

    /**
     * 按车牌获取时间范围内数据
     * @param vehicleNo
     * @param startTime
     * @param endTime
     * @return
     */
    public List<WeightStation> rangeByVehicleNo(String vehicleNo, String startTime, String endTime);

    /**
     * 获取垃圾类型数据
     * @param startTime
     * @param endTime
     * @return
     */
    public List<WeightStationGroupResDTO> garbageTypeData(String startTime, String endTime);

    /**
     * 查询指定年份累计数据
     * @param startYear
     * @param endYear
     * @return
     */
    public RangeStatisticDTO yearRangeStatistic(String startYear, String endYear);

    /**
     * 查询指定月之间累计数据
     * @param startMonth
     * @param endMonth
     * @return
     */
    public RangeStatisticDTO monthRangeStatistic(String startMonth, String endMonth);

    /**
     * 查询指定日期范围内累计数据
     * @param startDate
     * @param endDate
     * @return
     */
    public RangeStatisticDTO dateRangeStatistic(String startDate, String endDate);
}
