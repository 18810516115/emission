package org.jeecg.modules.wmhb.controller;

import java.util.*;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.wmhb.entity.WmInOutCar;
import org.jeecg.modules.wmhb.service.IWmInOutCarService;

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
 * @Description: 车辆进出口台账
 * @Author: jeecg-boot
 * @Date:   2025-12-04
 * @Version: V1.0
 */
@Tag(name="车辆进出口台账")
@RestController
@RequestMapping("/wmhb/wmInOutCar")
@Slf4j
public class WmInOutCarController extends JeecgController<WmInOutCar, IWmInOutCarService> {
	@Autowired
	private IWmInOutCarService wmInOutCarService;
	
	/**
	 * 分页列表查询
	 *
	 * @param wmInOutCar
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "车辆进出口台账-分页列表查询")
	@Operation(summary="车辆进出口台账-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WmInOutCar>> queryPageList(WmInOutCar wmInOutCar,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		Date tempDate = wmInOutCar.getInTime();
		wmInOutCar.setInTime(null);
		Map<String, String[]> parameterMap = req.getParameterMap();              //获取原始的参数映射
		Map<String, String[]> newParameterMap = new HashMap<>(parameterMap);     //创建一个新的HashMap来存储修改后的参数
		if(tempDate != null){
			newParameterMap.remove("inTime");
		}
		QueryWrapper<WmInOutCar> queryWrapper = QueryGenerator.initQueryWrapper(wmInOutCar, newParameterMap);
		if(tempDate != null){
			//不自动添加前端请求字段作为条件，改为手动将时间字段设为区间条件
			queryWrapper.ge("in_time", DateUtils.getStartOfDay(tempDate));
			queryWrapper.le("in_time", DateUtils.getEndOfDay(tempDate));  //此处in_time为表字段名
		}
		Page<WmInOutCar> page = new Page<WmInOutCar>(pageNo, pageSize);
		IPage<WmInOutCar> pageList = wmInOutCarService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param wmInOutCar
	 * @return
	 */
	@AutoLog(value = "车辆进出口台账-添加")
	@Operation(summary="车辆进出口台账-添加")
	@RequiresPermissions("wmhb:wm_in_out_car:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WmInOutCar wmInOutCar) {
		wmInOutCarService.save(wmInOutCar);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param wmInOutCar
	 * @return
	 */
	@AutoLog(value = "车辆进出口台账-编辑")
	@Operation(summary="车辆进出口台账-编辑")
	@RequiresPermissions("wmhb:wm_in_out_car:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WmInOutCar wmInOutCar) {
		wmInOutCarService.updateById(wmInOutCar);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "车辆进出口台账-通过id删除")
	@Operation(summary="车辆进出口台账-通过id删除")
	@RequiresPermissions("wmhb:wm_in_out_car:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		wmInOutCarService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "车辆进出口台账-批量删除")
	@Operation(summary="车辆进出口台账-批量删除")
	@RequiresPermissions("wmhb:wm_in_out_car:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.wmInOutCarService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "车辆进出口台账-通过id查询")
	@Operation(summary="车辆进出口台账-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WmInOutCar> queryById(@RequestParam(name="id",required=true) String id) {
		WmInOutCar wmInOutCar = wmInOutCarService.getById(id);
		if(wmInOutCar==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(wmInOutCar);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param wmInOutCar
    */
    @RequiresPermissions("wmhb:wm_in_out_car:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WmInOutCar wmInOutCar) {
        return super.exportXls(request, wmInOutCar, WmInOutCar.class, "车辆进出口台账");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wmhb:wm_in_out_car:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WmInOutCar.class);
    }

}
