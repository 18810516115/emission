package org.jeecg.modules.wmhb.DTO;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "emission.config")
@Data
public class EmissionProperties {
    private Map<String, String> config;
}
