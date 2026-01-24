package org.jeecg.modules.wmhb.DTO.res;

import lombok.Data;

import java.util.List;

/**
 * 日期数据统计
 */
@Data
public class RangeStatisticDTO {
    ///时间字符串
    private List<TimeData> dataList;
    //累计值
    private Float total;
}
