package org.jeecg.modules.wmhb.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang.StringUtils;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.modules.wmhb.DTO.res.WeightStationGroupResDTO;
import org.jeecg.modules.wmhb.entity.WeightStation;
import org.jeecg.modules.wmhb.mapper.WeightStationMapper;
import org.jeecg.modules.wmhb.service.IWeightStationService;
import org.jeecg.modules.wmhb.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Date;
import java.util.List;

/**
 * @Description: 地磅数据
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
@Service
@DS("mssql-weight")
public class WeightStationServiceImpl extends ServiceImpl<WeightStationMapper, WeightStation> implements IWeightStationService {
    @Autowired
    private WeightStationMapper weightStationMapper;

    @Override
    public IPage<WeightStation> queryPage(Page<WeightStation> page, WeightStation weightStation){
        //前端只传一个日期，后端转换为当天的起始时间和结束时间
        if(weightStation.getTimeWeightingG() != null){
            weightStation.setSearchDateStart(DateUtils.getStartOfDay(weightStation.getTimeWeightingG()));
            weightStation.setSearchDateEnd(DateUtils.getEndOfDay(weightStation.getTimeWeightingG()));
        }
        IPage<WeightStation> pageList = weightStationMapper.queryPage(page, weightStation);
        return pageList;
    };

    @Override
    public List<WeightStation> rangeByVehicleNo(String vehicleNo, String startTime, String endTime){
        return baseMapper.rangeByVehicleNo(vehicleNo, startTime, endTime);
    };

    @Override
    public List<WeightStationGroupResDTO> garbageTypeData(String startTime, String endTime){
        return baseMapper.garbageTypeData(startTime, endTime);
    };
}
