package org.jeecg.modules.wmhb.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.jeecg.modules.wmhb.DTO.res.TimeData;
import org.jeecg.modules.wmhb.DTO.res.WeightStationGroupResDTO;
import org.jeecg.modules.wmhb.entity.WeightStation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * @Description: 其他品牌地磅数据（永强）
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
public interface WeightStationMapper extends BaseMapper<WeightStation> {

    public IPage<WeightStation> queryPage(Page<WeightStation> page, WeightStation weightStation);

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
     * 查询指定时间内日月年累计数据
     * @param startTime
     * @param endTime
     * @return
     */
    public List<TimeData> rangeTimeData(String startTime, String endTime);
}
