package org.jeecg.modules.wmhb.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.wmhb.entity.TagsFirst;
import org.jeecg.modules.wmhb.service.ITagsFirstService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.data.domain.Page;
import org.jeecg.common.api.vo.Result;
import cn.hutool.core.date.DateUtil;

/**
 * @Description: 一期变量
 * @Author: jeecg-boot
 * @Date:   2025-04-22
 * @Version: V1.0
 */
@Tag(name="一期变量")
@RestController
@RequestMapping("/wmhb/tagsFirst")
@Slf4j
public class TagsFirstController {
    @Autowired
    private ITagsFirstService tagsFirstService;

    /**
     * 分页列表查询
     *
     * @param pageNo
     * @param pageSize
     * @return
     */
    @Operation(summary="历史数据-分页列表查询")
    @GetMapping("/list")
    public Result<Page<TagsFirst>> getByPage(@RequestParam(name="pageNo", defaultValue="1") Integer pageNo, @RequestParam(name="pageSize", defaultValue="10") Integer pageSize) {
        return Result.OK(tagsFirstService.getByPage(pageNo, pageSize));
    }


}