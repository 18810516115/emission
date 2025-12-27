package org.jeecg.modules.wmhb.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import java.io.Serializable;

/**
 * @Description: 地磅照片数据（托利多）
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
@Data
@TableName("PictureList")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="地磅照片数据（托利多）")
public class PictureList implements Serializable {
    private static final long serialVersionUID = 1L;

    /**主键*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    @TableField(value = "PictureID")
    private java.lang.Long id;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "TicketNo1")
    private java.lang.String TicketNo1;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "ScaleTime")
    private java.lang.String ScaleTime;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "StationNo")
    private java.lang.String StationNo;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "ScaleNo")
    private java.lang.String ScaleNo;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "CameraName")
    private java.lang.String CameraName;
    /**照片名称*/
    @Schema(description = "照片名称")
    @TableField(value = "PictureName")
    private java.lang.String PictureName;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "CaptureTime")
    private java.lang.String CaptureTime;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "PictureImg")
    private java.lang.String PictureImg;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "SendFlag")
    private java.lang.String SendFlag;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "UploadFlag")
    private java.lang.String UploadFlag;

}
