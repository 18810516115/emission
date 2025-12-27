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

import org.apache.commons.lang.StringUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.wmhb.DTO.req.QuestionSubmitReqDTO;
import org.jeecg.modules.wmhb.constant.QaConstant;
import org.jeecg.modules.wmhb.entity.WmQuestion;
import org.jeecg.modules.wmhb.service.IWmQuestionService;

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
 * @Description: 问题
 * @Author: jeecg-boot
 * @Date: 2025-11-05
 * @Version: V1.0
 */
@Tag(name = "问题")
@RestController
@RequestMapping("/wmhb/wmQuestion")
@Slf4j
public class WmQuestionController extends JeecgController<WmQuestion, IWmQuestionService> {
    @Autowired
    private IWmQuestionService wmQuestionService;

    /**
     * 分页列表查询
     *
     * @param wmQuestion
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    //@AutoLog(value = "问题-分页列表查询")
    @Operation(summary = "问题-分页列表查询")
    @GetMapping(value = "/list")
    public Result<IPage<WmQuestion>> queryPageList(WmQuestion wmQuestion,
                                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                   HttpServletRequest req) {
        QueryWrapper<WmQuestion> queryWrapper = QueryGenerator.initQueryWrapper(wmQuestion, req.getParameterMap());
        Page<WmQuestion> page = new Page<WmQuestion>(pageNo, pageSize);
        IPage<WmQuestion> pageList = wmQuestionService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param wmQuestion
     * @return
     */
    @AutoLog(value = "问题-添加")
    @Operation(summary = "问题-添加")
    @RequiresPermissions("wmhb:wm_question:add")
    @PostMapping(value = "/add")
    public Result<String> add(@RequestBody WmQuestion wmQuestion) {
        wmQuestionService.insertRow(wmQuestion);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param wmQuestion
     * @return
     */
    @AutoLog(value = "问题-编辑")
    @Operation(summary = "问题-编辑")
    @RequiresPermissions("wmhb:wm_question:edit")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> edit(@RequestBody WmQuestion wmQuestion) {
        wmQuestionService.updateByKey(wmQuestion);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "问题-通过id删除")
    @Operation(summary = "问题-通过id删除")
    @RequiresPermissions("wmhb:wm_question:delete")
    @DeleteMapping(value = "/delete")
    public Result<String> delete(@RequestParam(name = "id", required = true) String id) {
        wmQuestionService.deleteByKey(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "问题-批量删除")
    @Operation(summary = "问题-批量删除")
    @RequiresPermissions("wmhb:wm_question:deleteBatch")
    @DeleteMapping(value = "/deleteBatch")
    public Result<String> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        wmQuestionService.deleteByKeys(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功!");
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
    public Result<WmQuestion> queryById(@RequestParam(name = "id", required = true) String id) {
        WmQuestion wmQuestion = wmQuestionService.getById(id);
        if (wmQuestion == null) {
            return Result.error("未找到对应数据");
        }
        return Result.OK(wmQuestion);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param wmQuestion
     */
    @RequiresPermissions("wmhb:wm_question:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, WmQuestion wmQuestion) {
        return super.exportXls(request, wmQuestion, WmQuestion.class, "问题");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @RequiresPermissions("wmhb:wm_question:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, WmQuestion.class);
    }

    /**
     * 提交
     *
     * @param questionSubmitReqDTO
     * @return
     */
    @AutoLog(value = "问题-提交")
    @Operation(summary = "问题-提交")
    @RequiresPermissions("wmhb:wm_question:release")
    @RequestMapping(value = "/release", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> release(@RequestBody QuestionSubmitReqDTO questionSubmitReqDTO) {
        wmQuestionService.release(questionSubmitReqDTO);
        return Result.OK("提交成功!");
    }

    /**
     * 撤回
     *
     * @param questionSubmitReqDTO
     * @return
     */
    @AutoLog(value = "问题-撤回")
    @Operation(summary = "问题-撤回")
    @RequiresPermissions("wmhb:wm_question:unRelease")
    @RequestMapping(value = "/unRelease", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<String> unRelease(@RequestBody QuestionSubmitReqDTO questionSubmitReqDTO) {
        wmQuestionService.unRelease(questionSubmitReqDTO);
        return Result.OK("撤回成功!");
    }
}
