package org.jeecg.modules.wmhb.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@Document(collection = "realtime") // 映射到 MongoDB 的 history 集合
@Schema(description="历史数据")
public class Historian {
    /**主键*/
    @Schema(description = "主键")
    @Id
    private String id; // MongoDB 自动生成的主键 ID

    /**变量名称*/
    @Schema(description = "变量名称")
    @Field("tag")
    private String tagName;

    /**中文名称*/
    @Schema(description = "中文名称")
    @Transient    // 这个字段不会被存储到MongoDB中
    private String cnName;

    /**分组名称*/
    @Schema(description = "分组名称")
    @Transient    // 这个字段不会被存储到MongoDB中
    private String groupName;

    /**值*/
    @Schema(description = "值")
    private Double value;

    /**日期时间*/
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "日期时间")
    @Field("receivedAt")
    private Date datetime;

    /**电厂期数*/
    @Schema(description = "电厂期数")
    private String devname;
}
