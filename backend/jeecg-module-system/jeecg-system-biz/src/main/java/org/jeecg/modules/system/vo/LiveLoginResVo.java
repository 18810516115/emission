package org.jeecg.modules.system.vo;

import lombok.Data;

/**
 * 视频监控系统登录返回对象
 * @Author: maoxy
 * @Date: 2026-01-12
 * @Version: V1.0
 */
@Data
public class LiveLoginResVo {
    /**
     *
     */
    private Integer code;

    /**
     *
     */
    private LiveUserVo data;

    /**
     *
     */
    private String msg;
}
