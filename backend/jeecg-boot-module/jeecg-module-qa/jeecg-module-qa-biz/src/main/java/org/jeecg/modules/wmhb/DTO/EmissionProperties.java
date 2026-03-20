package org.jeecg.modules.wmhb.DTO;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "emission2")
@Data
public class EmissionProperties {
    // 定义一个Map来存储配置项
    private Map<String, String> tags;

}


