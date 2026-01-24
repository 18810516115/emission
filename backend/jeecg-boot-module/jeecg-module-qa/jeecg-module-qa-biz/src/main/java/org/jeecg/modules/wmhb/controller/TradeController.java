package org.jeecg.modules.wmhb.controller;

import java.util.*;
import javax.servlet.http.HttpServletRequest;

import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.wmhb.DTO.res.RangeStatisticDTO;
import org.jeecg.modules.wmhb.DTO.res.TradeGroupResDTO;
import org.jeecg.modules.wmhb.entity.Trade;
import org.jeecg.modules.wmhb.service.ITradeService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.wmhb.utils.MyDateUtils;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.shiro.authz.annotation.RequiresPermissions;

/**
 * @Description: 地磅数据（托利多）
 * @Author: jeecg-boot
 * @Date: 2025-11-05
 * @Version: V1.0
 */
@Tag(name = "地磅数据（托利多）")
@RestController
@RequestMapping("/wmhb/trade")
@Slf4j
public class TradeController extends JeecgController<Trade, ITradeService> {
    @Autowired
    private ITradeService tradeService;

    /**
     * 分页列表查询
     *
     * @param trade
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "问题-分页列表查询")
    @Operation(summary = "问题-分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<Trade>> queryPageList(Trade trade,
                                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                   HttpServletRequest req) {
        Date tempDate = trade.getGrossdatetime();
        String truckno = trade.getTruckno();
        String sender = trade.getSender();
        trade.setTruckno(null);//jeecg会将驼峰命名字段转为下划线，所以要手动清除，转到后面queryWrapper中再添加
        trade.setSender(null);
        trade.setGrossdatetime(null);                                   //清空该参数，改为在queryWrapper设置
        Map<String, String[]> parameterMap = req.getParameterMap();              //获取原始的参数映射
        Map<String, String[]> newParameterMap = new HashMap<>(parameterMap);     //创建一个新的HashMap来存储修改后的参数
        if(tempDate != null){
            newParameterMap.remove("grossdatetime");
            newParameterMap.remove("truckno");
            newParameterMap.remove("sender");
        }
        QueryWrapper<Trade> queryWrapper = QueryGenerator.initQueryWrapper(trade, newParameterMap);
        if(tempDate != null){
            queryWrapper.ge("grossdatetime", MyDateUtils.getStartOfDay(tempDate));
            queryWrapper.le("grossdatetime", MyDateUtils.getEndOfDay(tempDate));
        }
        if(truckno != null){
            queryWrapper.like("truckno", truckno);
        }
        if(sender != null){
            queryWrapper.like("sender", sender);
        }
        Page<Trade> page = new Page<Trade>(pageNo, pageSize);
        IPage<Trade> pageList = tradeService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    //@AutoLog(value = "问题-通过id查询")
    @Operation(summary = "问题-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<Trade> queryById(@RequestParam(name = "id", required = true) String id) {
        Trade weightStation = tradeService.getById(id);
        if (weightStation == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(weightStation);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param trade
     */
    @RequiresPermissions("wmhb:wm_question:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, Trade trade) {
        return super.exportXls(request, trade, Trade.class, "问题");
    }

    /**
     * 按车牌获取时间范围内数据
     *
     * @param truckno
     * @param startTime
     * @param endTime
     * @return
     */
    //@AutoLog(value = "问题-按车牌获取时间范围内数据")
    @Operation(summary = "问题-按车牌获取时间范围内数据")
    @GetMapping(value = "/rangeByVehicleNo")
    public Result<List<Trade>> rangeByTruckno(@RequestParam(name = "truckno", required = true) String truckno, @RequestParam(name = "startTime", required = true) String startTime, @RequestParam(name = "endTime", required = true) String endTime) {
        return Result.OK(tradeService.rangeByTruckno(truckno, startTime, endTime));
    }

    /**
     * 获取垃圾类型数据
     *
     * @param startTime
     * @param endTime
     * @return
     */
    //@AutoLog(value = "问题-获取垃圾类型数据")
    @Operation(summary = "问题-获取垃圾类型数据")
    @GetMapping(value = "/garbageTypeData")
    public Result<List<TradeGroupResDTO>> garbageTypeData(@RequestParam(name = "startTime", required = true) String startTime, @RequestParam(name = "endTime", required = true) String endTime) {
        return Result.OK(tradeService.garbageTypeData(startTime, endTime));
    }

    /**
     * 查询指定年份累计数据
     *
     * @param startYear
     * @param endYear
     * @return
     */
    //@AutoLog(value = "问题-查询指定年份累计数据")
    @Operation(summary = "问题-查询指定年份累计数据")
    @GetMapping(value = "/yearRangeStatistic")
    public Result<RangeStatisticDTO> yearRangeStatistic(@RequestParam(name = "startYear", required = false) String startYear, @RequestParam(name = "endYear", required = false) String endYear) {
        RangeStatisticDTO rangeStatistic = tradeService.yearRangeStatistic(startYear, endYear);
        return Result.OK(rangeStatistic);
    }

    /**
     * 查询指定月之间累计数据
     *
     * @param startMonth
     * @param endMonth
     * @return
     */
    //@AutoLog(value = "问题-查询指定月之间累计数据")
    @Operation(summary = "问题-查询指定月之间累计数据")
    @GetMapping(value = "/monthRangeStatistic")
    public Result<RangeStatisticDTO> monthRangeStatistic(@RequestParam(name = "startMonth", required = false) String startMonth, @RequestParam(name = "endMonth", required = false) String endMonth) {
        RangeStatisticDTO rangeStatistic = tradeService.monthRangeStatistic(startMonth, endMonth);
        return Result.OK(rangeStatistic);
    }

    /**
     * 查询指定日期范围内累计数据
     *
     * @param startDate
     * @param endDate
     * @return
     */
    //@AutoLog(value = "问题-查询指定日期范围内累计数据")
    @Operation(summary = "问题-查询指定日期范围内累计数据")
    @GetMapping(value = "/dateRangeStatistic")
    public Result<RangeStatisticDTO> dateRangeStatistic(@RequestParam(name = "startDate", required = false) String startDate, @RequestParam(name = "endDate", required = false) String endDate) {
        RangeStatisticDTO rangeStatistic = tradeService.dateRangeStatistic(startDate, endDate);
        return Result.OK(rangeStatistic);
    }
}
