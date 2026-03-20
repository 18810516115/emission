package org.jeecg.modules.wmhb.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.common.util.DateUtils;
import org.jeecg.modules.wmhb.DTO.res.RangeStatisticDTO;
import org.jeecg.modules.wmhb.DTO.res.TimeData;
import org.jeecg.modules.wmhb.DTO.res.WeightStationGroupResDTO;
import org.jeecg.modules.wmhb.entity.WeightStation;
import org.jeecg.modules.wmhb.mapper.WeightStationMapper;
import org.jeecg.modules.wmhb.service.IWeightStationService;
import org.jeecg.modules.wmhb.utils.MyDateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
            weightStation.setSearchDateStart(MyDateUtils.getStartOfDay(weightStation.getTimeWeightingG()));
            weightStation.setSearchDateEnd(MyDateUtils.getEndOfDay(weightStation.getTimeWeightingG()));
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

    @Override
    public RangeStatisticDTO yearRangeStatistic(String startYear, String endYear){
        RangeStatisticDTO rangeStatisticDTO = new RangeStatisticDTO();
        List<TimeData> yearDataList = new ArrayList<>();
        List<String> yearList = new ArrayList<>();
        try {
            float total = 0;
            //获取所有时间范围内时间字符串
            int startY = Integer.parseInt(startYear);
            int endY = Integer.parseInt(endYear);
            for(int year=startY; year<=endY; year++){
                List<TimeData> timeDataList = baseMapper.rangeTimeData(year + "-01-01 00:00:00", year + "-12-31 23:59:59");
                if(timeDataList.get(0) != null) {
                    timeDataList.get(0).setTimeString(Integer.toString(year));
                    yearDataList.add(timeDataList.get(0));
                    total += timeDataList.get(0).getValue();
                }
                else{
                    TimeData timeData = new TimeData();
                    timeData.setValue(0F);
                    timeData.setTimeString(Integer.toString(year));
                    yearDataList.add(timeData);
                }
            }

            rangeStatisticDTO.setDataList(yearDataList);
            rangeStatisticDTO.setTotal(total);
        }
        catch(Exception e){}


        return rangeStatisticDTO;
    };

    @Override
    public RangeStatisticDTO monthRangeStatistic(String startMonth, String endMonth){
        RangeStatisticDTO rangeStatisticDTO = new RangeStatisticDTO();
        List<TimeData> monthDataList = new ArrayList<>();
        List<String> monthList = new ArrayList<>();
        try {
            float total = 0;
            //获取所有时间范围内时间字符串
            Date startDate = MyDateUtils.stringToDate(MyDateUtils.getFirstAndLastDay(startMonth)[0], "yyyy-MM-dd");
            Date endDate = MyDateUtils.stringToDate(MyDateUtils.getFirstAndLastDay(endMonth)[1], "yyyy-MM-dd");
            for(long timestamps=startDate.getTime(); timestamps<=endDate.getTime(); timestamps=timestamps+24*60*60*1000){
                Date currentDate = new Date(timestamps);
                SimpleDateFormat sdfMonth = new SimpleDateFormat("yyyy-MM");
                String monthString = DateUtils.date2Str(currentDate, sdfMonth);
                if(!monthList.contains(monthString)){
                    monthList.add(monthString);
                }
            }

            //每月的数据
            for(int i=0; i<monthList.size(); i++){
                String month = monthList.get(i);
                List<TimeData> timeDataList = baseMapper.rangeTimeData(MyDateUtils.getFirstAndLastDay(month)[0] + " 00:00:00", MyDateUtils.getFirstAndLastDay(month)[1] + " 23:59:59");
                if(timeDataList.get(0) != null){
                    timeDataList.get(0).setTimeString(month);
                    monthDataList.add(timeDataList.get(0));
                    total += timeDataList.get(0).getValue();
                }
                else{
                    TimeData timeData = new TimeData();
                    timeData.setValue(0F);
                    timeData.setTimeString(month);
                    monthDataList.add(timeData);
                }
            }

            rangeStatisticDTO.setDataList(monthDataList);
            rangeStatisticDTO.setTotal(total);
        }
        catch(Exception e){}


        return rangeStatisticDTO;
    };

    @Override
    public RangeStatisticDTO dateRangeStatistic(String startDateString, String endDateString){
        RangeStatisticDTO rangeStatisticDTO = new RangeStatisticDTO();
        List<TimeData> dateDataList = new ArrayList<>();
        List<String> dateList = new ArrayList<>();
        try {
            float total = 0;
            //获取所有时间范围内时间字符串
            Date startDate = MyDateUtils.stringToDate(startDateString, "yyyy-MM-dd");
            Date endDate = MyDateUtils.stringToDate(endDateString, "yyyy-MM-dd");
            for(long timestamps=startDate.getTime(); timestamps<=endDate.getTime(); timestamps=timestamps+24*60*60*1000){
                Date currentDate = new Date(timestamps);
                SimpleDateFormat sdfDay = new SimpleDateFormat("yyyy-MM-dd");
                String dateString = DateUtils.date2Str(currentDate, sdfDay);
                if(!dateList.contains(dateString)){
                    dateList.add(dateString);
                }
            }

            //每天的数据
            for(int i=0; i<dateList.size(); i++){
                String date = dateList.get(i);
                List<TimeData> timeDataList = baseMapper.rangeTimeData(date + " 00:00:00", date + " 23:59:59");
                if(timeDataList.get(0) != null) {
                    timeDataList.get(0).setTimeString(date);
                    dateDataList.add(timeDataList.get(0));
                    total += timeDataList.get(0).getValue();
                }
                else{
                    TimeData timeData = new TimeData();
                    timeData.setValue(0F);
                    timeData.setTimeString(date);
                    dateDataList.add(timeData);
                }
            }
            rangeStatisticDTO.setDataList(dateDataList);
            rangeStatisticDTO.setTotal(total);
        }
        catch(Exception e){
            String xx = "";
        }

        return rangeStatisticDTO;
    };
}
