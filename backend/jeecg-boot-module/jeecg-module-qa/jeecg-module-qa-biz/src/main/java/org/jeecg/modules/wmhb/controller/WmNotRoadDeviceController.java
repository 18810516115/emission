package org.jeecg.modules.wmhb.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import org.jeecg.modules.wmhb.entity.WmNotRoadDevice;
import org.jeecg.modules.wmhb.service.IWmNotRoadDeviceService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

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
 * @Description: 非道路移动设备台账
 * @Author: jeecg-boot
 * @Date:   2025-12-04
 * @Version: V1.0
 */
@Tag(name="非道路移动设备台账")
@RestController
@RequestMapping("/wmhb/wmNotRoadDevice")
@Slf4j
public class WmNotRoadDeviceController extends JeecgController<WmNotRoadDevice, IWmNotRoadDeviceService> {
	@Autowired
	private IWmNotRoadDeviceService wmNotRoadDeviceService;
	
	/**
	 * 分页列表查询
	 *
	 * @param wmNotRoadDevice
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "非道路移动设备台账-分页列表查询")
	@Operation(summary="非道路移动设备台账-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WmNotRoadDevice>> queryPageList(WmNotRoadDevice wmNotRoadDevice,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<WmNotRoadDevice> queryWrapper = QueryGenerator.initQueryWrapper(wmNotRoadDevice, req.getParameterMap());
		Page<WmNotRoadDevice> page = new Page<WmNotRoadDevice>(pageNo, pageSize);
		IPage<WmNotRoadDevice> pageList = wmNotRoadDeviceService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param wmNotRoadDevice
	 * @return
	 */
	@AutoLog(value = "非道路移动设备台账-添加")
	@Operation(summary="非道路移动设备台账-添加")
	@RequiresPermissions("wmhb:wm_not_road_device:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WmNotRoadDevice wmNotRoadDevice) {
		wmNotRoadDeviceService.save(wmNotRoadDevice);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param wmNotRoadDevice
	 * @return
	 */
	@AutoLog(value = "非道路移动设备台账-编辑")
	@Operation(summary="非道路移动设备台账-编辑")
	@RequiresPermissions("wmhb:wm_not_road_device:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WmNotRoadDevice wmNotRoadDevice) {
		wmNotRoadDeviceService.updateById(wmNotRoadDevice);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "非道路移动设备台账-通过id删除")
	@Operation(summary="非道路移动设备台账-通过id删除")
	@RequiresPermissions("wmhb:wm_not_road_device:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		wmNotRoadDeviceService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "非道路移动设备台账-批量删除")
	@Operation(summary="非道路移动设备台账-批量删除")
	@RequiresPermissions("wmhb:wm_not_road_device:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.wmNotRoadDeviceService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "非道路移动设备台账-通过id查询")
	@Operation(summary="非道路移动设备台账-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WmNotRoadDevice> queryById(@RequestParam(name="id",required=true) String id) {
		WmNotRoadDevice wmNotRoadDevice = wmNotRoadDeviceService.getById(id);
		if(wmNotRoadDevice==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(wmNotRoadDevice);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param wmNotRoadDevice
    */
    @RequiresPermissions("wmhb:wm_not_road_device:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WmNotRoadDevice wmNotRoadDevice) {
        return super.exportXls(request, wmNotRoadDevice, WmNotRoadDevice.class, "非道路移动设备台账");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wmhb:wm_not_road_device:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WmNotRoadDevice.class);
    }

}
