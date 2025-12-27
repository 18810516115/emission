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
import org.jeecg.modules.wmhb.entity.WmPurchaseRequisitionDetail;
import org.jeecg.modules.wmhb.service.IWmPurchaseRequisitionDetailService;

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
 * @Description: 采购申请明细表
 * @Author: jeecg-boot
 * @Date: 2025-04-22
 * @Version: V1.0
 */
@Tag(name = "采购申请明细表")
@RestController
@RequestMapping("/wmhb/wmPurchaseRequisitionDetail")
@Slf4j
public class WmPurchaseRequisitionDetailController extends JeecgController<WmPurchaseRequisitionDetail, IWmPurchaseRequisitionDetailService> {
    @Autowired
    private IWmPurchaseRequisitionDetailService wmPurchaseRequisitionDetailService;

    /**
     * 分页列表查询
     *
     * @param wmPurchaseRequisitionDetail
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "采购申请明细表-分页列表查询")
    @Operation(summary = "采购申请明细表-分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<WmPurchaseRequisitionDetail>> queryPageList(WmPurchaseRequisitionDetail wmPurchaseRequisitionDetail,
                                                                    @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                                    @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                                    HttpServletRequest req) {
        QueryWrapper<WmPurchaseRequisitionDetail> queryWrapper = QueryGenerator.initQueryWrapper(wmPurchaseRequisitionDetail, req.getParameterMap());
        Page<WmPurchaseRequisitionDetail> page = new Page<WmPurchaseRequisitionDetail>(pageNo, pageSize);
        IPage<WmPurchaseRequisitionDetail> pageList = wmPurchaseRequisitionDetailService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param wmPurchaseRequisitionDetail
     * @return
     */
    @AutoLog(value = "采购申请明细表-添加")
    @Operation(summary = "采购申请明细表-添加")
    @RequiresPermissions("wmhb:wm_purchase_requisition_detail:add")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody WmPurchaseRequisitionDetail wmPurchaseRequisitionDetail) {
        wmPurchaseRequisitionDetailService.save(wmPurchaseRequisitionDetail);
        return Result.OK("添加成功！", wmPurchaseRequisitionDetail.getId());
    }

    /**
     * 编辑
     *
     * @param wmPurchaseRequisitionDetail
     * @return
     */
    @AutoLog(value = "采购申请明细表-编辑")
    @Operation(summary = "采购申请明细表-编辑")
    @RequiresPermissions("wmhb:wm_purchase_requisition_detail:edit")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody WmPurchaseRequisitionDetail wmPurchaseRequisitionDetail) {
        wmPurchaseRequisitionDetailService.updateById(wmPurchaseRequisitionDetail);
        return Result.OK("编辑成功!", wmPurchaseRequisitionDetail.getId());
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "采购申请明细表-通过id删除")
    @Operation(summary = "采购申请明细表-通过id删除")
    @RequiresPermissions("wmhb:wm_purchase_requisition_detail:delete")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        wmPurchaseRequisitionDetailService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "采购申请明细表-批量删除")
    @Operation(summary = "采购申请明细表-批量删除")
    @RequiresPermissions("wmhb:wm_purchase_requisition_detail:deleteBatch")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.wmPurchaseRequisitionDetailService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功!");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    //@AutoLog(value = "采购申请明细表-通过id查询")
    @Operation(summary = "采购申请明细表-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<WmPurchaseRequisitionDetail> queryById(@RequestParam(name = "id", required = true) String id) {
        WmPurchaseRequisitionDetail wmPurchaseRequisitionDetail = wmPurchaseRequisitionDetailService.getById(id);
        if (wmPurchaseRequisitionDetail == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(wmPurchaseRequisitionDetail);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param wmPurchaseRequisitionDetail
     */
    @RequiresPermissions("wmhb:wm_purchase_requisition_detail:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WmPurchaseRequisitionDetail wmPurchaseRequisitionDetail) {
        return super.exportXls(request, wmPurchaseRequisitionDetail, WmPurchaseRequisitionDetail.class, "采购申请明细表");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @RequiresPermissions("wmhb:wm_purchase_requisition_detail:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WmPurchaseRequisitionDetail.class);
    }

}
