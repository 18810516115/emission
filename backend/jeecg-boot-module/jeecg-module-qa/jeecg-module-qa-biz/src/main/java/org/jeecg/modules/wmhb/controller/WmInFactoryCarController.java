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
import org.jeecg.modules.wmhb.entity.WmInFactoryCar;
import org.jeecg.modules.wmhb.service.IWmInFactoryCarService;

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
 * @Description: 厂内运输车台账
 * @Author: jeecg-boot
 * @Date:   2025-12-04
 * @Version: V1.0
 */
@Tag(name="厂内运输车台账")
@RestController
@RequestMapping("/wmhb/wmInFactoryCar")
@Slf4j
public class WmInFactoryCarController extends JeecgController<WmInFactoryCar, IWmInFactoryCarService> {
	@Autowired
	private IWmInFactoryCarService wmInFactoryCarService;
	
	/**
	 * 分页列表查询
	 *
	 * @param wmInFactoryCar
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "厂内运输车台账-分页列表查询")
	@Operation(summary="厂内运输车台账-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<WmInFactoryCar>> queryPageList(WmInFactoryCar wmInFactoryCar,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<WmInFactoryCar> queryWrapper = QueryGenerator.initQueryWrapper(wmInFactoryCar, req.getParameterMap());
		Page<WmInFactoryCar> page = new Page<WmInFactoryCar>(pageNo, pageSize);
		IPage<WmInFactoryCar> pageList = wmInFactoryCarService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param wmInFactoryCar
	 * @return
	 */
	@AutoLog(value = "厂内运输车台账-添加")
	@Operation(summary="厂内运输车台账-添加")
	@RequiresPermissions("wmhb:wm_in_factory_car:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody WmInFactoryCar wmInFactoryCar) {
		wmInFactoryCarService.save(wmInFactoryCar);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param wmInFactoryCar
	 * @return
	 */
	@AutoLog(value = "厂内运输车台账-编辑")
	@Operation(summary="厂内运输车台账-编辑")
	@RequiresPermissions("wmhb:wm_in_factory_car:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody WmInFactoryCar wmInFactoryCar) {
		wmInFactoryCarService.updateById(wmInFactoryCar);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "厂内运输车台账-通过id删除")
	@Operation(summary="厂内运输车台账-通过id删除")
	@RequiresPermissions("wmhb:wm_in_factory_car:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		wmInFactoryCarService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "厂内运输车台账-批量删除")
	@Operation(summary="厂内运输车台账-批量删除")
	@RequiresPermissions("wmhb:wm_in_factory_car:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.wmInFactoryCarService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "厂内运输车台账-通过id查询")
	@Operation(summary="厂内运输车台账-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<WmInFactoryCar> queryById(@RequestParam(name="id",required=true) String id) {
		WmInFactoryCar wmInFactoryCar = wmInFactoryCarService.getById(id);
		if(wmInFactoryCar==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(wmInFactoryCar);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param wmInFactoryCar
    */
    @RequiresPermissions("wmhb:wm_in_factory_car:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WmInFactoryCar wmInFactoryCar) {
        return super.exportXls(request, wmInFactoryCar, WmInFactoryCar.class, "厂内运输车台账");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("wmhb:wm_in_factory_car:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WmInFactoryCar.class);
    }

}
