package org.jeecg.modules.wmhb.controller;

import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.wmhb.service.IEmissionService;
import org.jeecg.modules.wmhb.service.IHistorianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Description: 超低排放
 * @Author: jeecg-boot
 * @Date:   2025-04-22
 * @Version: V1.0
 */
@Tag(name="超低排放")
@RestController
@RequestMapping("/wmhb/emission")
@Slf4j
public class EmissionController {
    @Autowired
    private IEmissionService emissionService;

    /**
     * 折算数据
     * @param param
     * @param start_time
     * @param end_time
     * @param interval
     * @return
     */
    @Operation(summary="超低排放-折算数据")
    @GetMapping("/trend")
    public Result<JSONObject> trend(@RequestParam(name="param", required=true) String param, @RequestParam(name="start_time", required=true) String start_time, @RequestParam(name="end_time", required=true) String end_time, @RequestParam(name="interval", required=true) String interval) {
        return Result.OK(emissionService.trend(param, start_time, end_time, interval));
    }

    /**
     * 均值数据
     * @param period
     * @return
     */
    @Operation(summary="超低排放-均值数据")
    @GetMapping("/average")
    public Result<JSONObject> average(@RequestParam(name="period", required=true) String period) {
        return Result.OK(emissionService.average(period));
    }
}
