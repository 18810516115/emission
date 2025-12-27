package org.jeecg.modules.wmhb.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.wmhb.DTO.res.FactoryGroupResDTO;
import org.jeecg.modules.wmhb.entity.Historian;
import org.jeecg.modules.wmhb.service.IHistorianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.data.domain.Page;
import org.jeecg.common.api.vo.Result;
import cn.hutool.core.date.DateUtil;

/**
 * @Description: 历史数据
 * @Author: jeecg-boot
 * @Date:   2025-04-22
 * @Version: V1.0
 */
@Tag(name="历史数据")
@RestController
@RequestMapping("/wmhb/historian")
@Slf4j
public class HistorianController {
    @Autowired
    private IHistorianService historianService;

    /**
     * 分页列表查询
     * @param historian
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Operation(summary="历史数据-分页列表查询")
    @GetMapping("/list")
    public Result<Page<Historian>> getByPage(Historian historian, @RequestParam(name="pageNo", defaultValue="1") Integer pageNo, @RequestParam(name="pageSize", defaultValue="10") Integer pageSize) {
        return Result.OK(historianService.findPageByTagNameAndDatetimeBetween(historian, pageNo, pageSize));
    }

    /**
     *  添加
     *
     * @param historian
     * @return
     */
    @AutoLog(value = "历史数据-添加")
    @Operation(summary="历史数据-添加")
    @PostMapping
    public Result<String> add(@RequestBody Historian historian) {
        historianService.add(historian);
        return Result.OK("添加成功！", historian.getId());
    }

    /**
     *  批量添加
     *
     * @param historians
     * @return
     */
    @AutoLog(value = "历史数据-批量添加")
    @Operation(summary="历史数据-批量添加")
    @PostMapping("/insertMany")
    public Result<String> insertMany(@RequestBody List<Historian> historians) {
        for(Historian historian: historians){
            historianService.add(historian);
        }
        return Result.OK("添加成功！");
    }

    /**
     * 根据单个名称分页查询
     * @param tagName
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Operation(summary="历史数据-根据单个名称分页查询")
    @GetMapping("/tagName/{tagName}")
    public Result<Page<Historian>> getByTagName(@PathVariable String tagName, @RequestParam(name="pageNo", defaultValue="1") Integer pageNo, @RequestParam(name="pageSize", defaultValue="10") Integer pageSize) {
        return Result.OK(historianService.findByTagNameWithPage(tagName, pageNo, pageSize));
    }

    /**
     * 根据单个名称时间范围查询
     * @param tagName
     * @param startTime
     * @param endTime
     * @return
     */
    @Operation(summary="历史数据-根据单个名称时间范围查询")
    @GetMapping("/tagName/range")
    public Result<List<Historian>> getByTagName(@RequestParam(name="tagName", required=true) String tagName, @RequestParam(name="startTime", required=true) String startTime, @RequestParam(name="endTime", required=true) String endTime) {
        Date startDateTime = DateUtil.parse(startTime, "yyyy-MM-dd HH:mm:ss");
        Date endDateTime = DateUtil.parse(endTime, "yyyy-MM-dd HH:mm:ss");
        List<Historian> historianList = historianService.findByTagNameAndDatetimeBetween(tagName, startDateTime, endDateTime);
        return Result.OK(historianList);
    }

    /**
     * 根据多个名称分页查询
     * @param tagNames
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Operation(summary="历史数据-根据多个名称分页查询")
    @GetMapping("/tagNames/page")
    public Page<Historian> getByTagNamesInPage(@RequestParam(name="tagNames", required = true) List<String> tagNames, @RequestParam(name="pageNo", defaultValue="1") Integer pageNo, @RequestParam(name="pageSize", defaultValue="10") Integer pageSize) {
        if (CollectionUtils.isEmpty(tagNames)) {
            throw new IllegalArgumentException("名称列表参数不能为空");
        }
        return historianService.getByTagNameInWithPage(tagNames, pageNo, pageSize);
    }

    @Operation(summary="历史数据-根据最新数据")
    @GetMapping("/latestByTagName")
    public List<Historian> findLatestByTagName(@RequestParam(name="factory", required = true) String factory) {
        //获取最新tag值（所有tag）
        List<Historian> latestTagResultList = historianService.findLatestByTagName(factory);
        return latestTagResultList;
    }
}