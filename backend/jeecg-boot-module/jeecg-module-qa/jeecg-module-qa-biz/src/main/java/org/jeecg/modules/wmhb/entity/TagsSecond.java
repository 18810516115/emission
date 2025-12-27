package org.jeecg.modules.wmhb.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;

@Data
@Document(collection = "tags2") // 映射到 MongoDB 的 history 集合
@Schema(description="二期变量配置")
public class TagsSecond {
    /**主键*/
    @Schema(description = "主键")
    @Id
    private String id; // MongoDB 自动生成的主键 ID

    /**中文名称*/
    @Schema(description = "名称")
    private String name;

    /**英文变量*/
    @Schema(description = "英文变量")
    private String value;

    /**分组名*/
    @Schema(description = "分组名")
    private String groupname;

    /**OPC名*/
    @Schema(description = "OPC名")
    private String opcname;

    /**创建时间*/
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private Date created;

    /**更新时间*/
    @Schema(description = "更新时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updated;
}
