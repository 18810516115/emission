package org.jeecg.modules.wmhb.controller;

import java.util.*;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang.StringUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.wmhb.DTO.req.QuestionSubmitReqDTO;
import org.jeecg.modules.wmhb.DTO.res.TradeGroupResDTO;
import org.jeecg.modules.wmhb.constant.QaConstant;
import org.jeecg.modules.wmhb.entity.Trade;
import org.jeecg.modules.wmhb.service.ITradeService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.wmhb.utils.DateUtils;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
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
            queryWrapper.ge("grossdatetime", DateUtils.getStartOfDay(tempDate));
            queryWrapper.le("grossdatetime", DateUtils.getEndOfDay(tempDate));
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
}
