package org.jeecg.modules.wmhb.DTO;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "emission")
@Data
public class EmissionProperties {
    //氮氧化物
    private String nox;  // 自动读取 emission.nox
    //二氧化硫
    private String so2;
    //一氧化碳
    private String co;
    //烟尘
    private String dust;
    //氯化氢
    private String hcl;
    //SCR蒸氨
    private String scr;
    //小苏打
    private String soda;
    //石灰1
    private String cao1;
    //石灰2
    private String cao2;
}
