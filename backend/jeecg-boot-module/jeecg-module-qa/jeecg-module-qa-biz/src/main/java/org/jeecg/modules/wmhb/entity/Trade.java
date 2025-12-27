package org.jeecg.modules.wmhb.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;

/**
 * @Description: 地磅数据（托利多）
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
@Data
@TableName("Trade")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="地磅数据（托利多）")
public class Trade implements Serializable {
    private static final long serialVersionUID = 1L;

    /**主键*/
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    @TableField(value = "Id")
    private java.lang.Long id;
    /**车牌号*/
    @Schema(description = "车牌号")
    @TableField(value = "truckno")
    private java.lang.String truckno;
    /**垃圾编码*/
    @Schema(description = "垃圾编码")
    @Excel(name = "垃圾编码", width = 15)
    @TableField(value = "productcode")
    private java.lang.String productcode;
    /**垃圾类型*/
    @Schema(description = "垃圾类型")
    @TableField(value = "product")
    private java.lang.String product;
    /**来源*/
    @Schema(description = "来源")
    @TableField(value = "sender")
    @Excel(name = "来源", width = 15)
    private java.lang.String sender;
    /**第一次称重*/
    @Schema(description = "第一次称重")
    @Excel(name = "第一次称重", width = 15)
    @TableField(value = "firstweight")
    private java.lang.Float firstweight;
    /**第二次称重*/
    @Schema(description = "第二次称重")
    @Excel(name = "第二次称重", width = 15)
    @TableField(value = "secondweight")
    private java.lang.Float secondweight;
    /**毛重*/
    @Schema(description = "毛重")
    @Excel(name = "毛重", width = 15)
    @TableField(value = "gross")
    private java.lang.Float gross;
    /**皮重*/
    @Schema(description = "皮重")
    @Excel(name = "皮重", width = 15)
    @TableField(value = "tare")
    private java.lang.Float tare;
    /**净重*/
    @Schema(description = "净重")
    @Excel(name = "净重", width = 15)
    @TableField(value = "net")
    private java.lang.Float net;
    /**第一次称重时间*/
    @Schema(description = "第一次称重时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "firstdatetime")
    @Excel(name = "第一次称重时间", width = 15)
    private java.util.Date firstdatetime;
    /**第二次称重时间*/
    @Schema(description = "第二次称重时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "seconddatetime")
    @Excel(name = "第二次称重时间", width = 15)
    private java.util.Date seconddatetime;
    /**毛重时间*/
    @Schema(description = "毛重时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "grossdatetime")
    @Excel(name = "毛重时间", width = 15)
    private java.util.Date grossdatetime;
    /**皮重时间*/
    @Schema(description = "皮重时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "taredatetime")
    @Excel(name = "皮重时间", width = 15)
    private java.util.Date taredatetime;
    /**运输公司*/
    @Schema(description = "运输公司")
    @TableField(value = "transporter")
    private java.lang.String transporter;
    /**接收方*/
    @Schema(description = "接收方")
    @TableField(value = "receiver")
    private java.lang.Integer receiver;
    /**状态码*/
    @Schema(description = "状态码")
    @TableField(value = "datastatus")
    private java.lang.Integer datastatus;
    /**拍照相关*/
    @Schema(description = "拍照相关")
    @TableField(value = "ticketno1")
    private java.lang.String ticketno1;
}
