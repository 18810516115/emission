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
import org.jeecg.modules.wmhb.DTO.res.WeightStationGroupResDTO;
import org.jeecg.modules.wmhb.constant.QaConstant;
import org.jeecg.modules.wmhb.entity.WeightStation;
import org.jeecg.modules.wmhb.service.IWeightStationService;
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
 * @Description: 地磅数据
 * @Author: jeecg-boot
 * @Date: 2025-11-05
 * @Version: V1.0
 */
@Tag(name = "地磅数据")
@RestController
@RequestMapping("/wmhb/weightStation")
@Slf4j
public class WeightStationController extends JeecgController<WeightStation, IWeightStationService> {
    @Autowired
    private IWeightStationService weightStationService;

    /**
     * 分页列表查询
     *
     * @param weightStation
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "问题-分页列表查询")
    @Operation(summary = "问题-分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<WeightStation>> queryPageList(WeightStation weightStation,
                                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                   HttpServletRequest req) {

        Page<WeightStation> page = new Page<WeightStation>(pageNo, pageSize);
        IPage<WeightStation> pageList = weightStationService.queryPage(page, weightStation);
        return Result.OK(pageList);
    }

    /**
     * 分页列表查询
     *
     * @param weightStation
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "问题-分页列表查询")
    @Operation(summary = "问题-分页列表查询")
    @GetMapping(value = "/list2")
    public Result<IPage<WeightStation>> queryPageList2(WeightStation weightStation,
                                                      @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                      @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                      HttpServletRequest req) {
        Date tempDate = weightStation.getTimeWeightingG();
        String vehicleNo = weightStation.getVehicleNo();
        String flowNo = weightStation.getFlowNo();
        weightStation.setVehicleNo(null);//jeecg会将驼峰命名字段转为下划线，所以要手动清除，转到后面queryWrapper中再添加
        weightStation.setFlowNo(null);
        weightStation.setTimeWeightingG(null);                                   //清空该参数，改为在queryWrapper设置
        Map<String, String[]> parameterMap = req.getParameterMap();              //获取原始的参数映射
        Map<String, String[]> newParameterMap = new HashMap<>(parameterMap);     //创建一个新的HashMap来存储修改后的参数
        if(tempDate != null){
            newParameterMap.remove("timeWeightingG");                        //删除的参数名是"timeWeightingG" //此处首字母小写
            newParameterMap.remove("vehicleNo");
            newParameterMap.remove("flowNo");
        }
        QueryWrapper<WeightStation> queryWrapper = QueryGenerator.initQueryWrapper(weightStation, newParameterMap);
        if(tempDate != null){
            queryWrapper.ge("TimeWeightingG", DateUtils.getStartOfDay(tempDate));
            queryWrapper.le("TimeWeightingG", DateUtils.getEndOfDay(tempDate));  //此处TimeWeightingG为表字段名
        }
        if(vehicleNo != null){
            queryWrapper.like("VehicleNo", vehicleNo);
        }
        if(flowNo != null){
            queryWrapper.like("FlowNo", flowNo);
        }
        Page<WeightStation> page = new Page<WeightStation>(pageNo, pageSize);
        IPage<WeightStation> pageList = weightStationService.page(page, queryWrapper);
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
    public Result<WeightStation> queryById(@RequestParam(name = "id", required = true) String id) {
        WeightStation weightStation = weightStationService.getById(id);
        if (weightStation == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(weightStation);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param weightStation
     */
    @RequiresPermissions("wmhb:wm_question:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WeightStation weightStation) {
        return super.exportXls(request, weightStation, WeightStation.class, "问题");
    }

    /**
     * 按车牌获取时间范围内数据
     *
     * @param vehicleNo
     * @param startTime
     * @param endTime
     * @return
     */
    //@AutoLog(value = "问题-按车牌获取时间范围内数据")
    @Operation(summary = "问题-按车牌获取时间范围内数据")
    @GetMapping(value = "/rangeByVehicleNo")
    public Result<List<WeightStation>> rangeByVehicleNo(@RequestParam(name = "vehicleNo", required = true) String vehicleNo, @RequestParam(name = "startTime", required = true) String startTime, @RequestParam(name = "endTime", required = true) String endTime) {
        return Result.OK(weightStationService.rangeByVehicleNo(vehicleNo, startTime, endTime));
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
    public Result<List<WeightStationGroupResDTO>> garbageTypeData(@RequestParam(name = "startTime", required = true) String startTime, @RequestParam(name = "endTime", required = true) String endTime) {
        return Result.OK(weightStationService.garbageTypeData(startTime, endTime));
    }
}
