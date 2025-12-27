package org.jeecg.modules.wmhb.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.apache.commons.lang.StringUtils;
import org.jeecg.common.system.api.ISysBaseAPI;
import org.jeecg.modules.wmhb.DTO.res.TradeGroupResDTO;
import org.jeecg.modules.wmhb.entity.Trade;
import org.jeecg.modules.wmhb.mapper.TradeMapper;
import org.jeecg.modules.wmhb.service.ITradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

/**
 * @Description: 地磅数据
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
@Service
@DS("mssql-weight")
public class TradeServiceImpl extends ServiceImpl<TradeMapper, Trade> implements ITradeService {
    @Autowired
    private ISysBaseAPI sysBaseAPI;

    @Override
    public List<Trade> rangeByTruckno(String truckno, String startTime, String endTime){
        return baseMapper.rangeByTruckno(truckno, startTime, endTime);
    };

    @Override
    public List<TradeGroupResDTO> garbageTypeData(String startTime, String endTime){
        return baseMapper.garbageTypeData(startTime, endTime);
    };
}
