package org.jeecg.modules.system.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.jeecg.common.aspect.annotation.Dict;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

/**
 * 视频监控系统用户对象
 * @Author: maoxy
 * @Date: 2026-01-12
 * @Version: V1.0
 */
@Data
public class LiveUserVo {
    /**
     * 会话id
     */
    private String id;

    /**
     * 会话编号
     */
    private String accessToken;

    /**
     * 用户名
     */
    private String username;

    /**
     *
     */
    private String pushKey;

    /**
     *
     */
    private String serverId;
}
