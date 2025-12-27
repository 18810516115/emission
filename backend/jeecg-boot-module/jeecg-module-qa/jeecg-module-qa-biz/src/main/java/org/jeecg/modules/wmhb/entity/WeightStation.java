package org.jeecg.modules.wmhb.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 地磅数据
 * @Author: jeecg-boot
 * @Date:   2025-11-05
 * @Version: V1.0
 */
@Data
//@TableName("WeightStationDB")
@TableName("WeightRecord_yongqiang2")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="地磅数据")
public class WeightStation implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    @TableField(value = "Id")
    private java.lang.Long id;
	/**记录号*/
    @Schema(description = "记录号")
    @TableField(value = "RecordNo")
    private java.lang.String recordNo;
	/**流水号*/
    @Schema(description = "流水号")
    @Excel(name = "流水号", width = 15)
    @TableField(value = "FlowNo")
    private java.lang.String flowNo;
	/**未知*/
    @Schema(description = "未知")
    @TableField(value = "Facility")
    private java.lang.String facility;
	/**来源*/
    @Schema(description = "来源")
    @TableField(value = "Source")
    @Excel(name = "来源", width = 15)
    private java.lang.String source;
	/**司机*/
    @Schema(description = "司机")
    @TableField(value = "Driver")
    private java.lang.String driver;
	/**车牌号*/
    @Schema(description = "车牌号")
    @Excel(name = "车牌号", width = 15)
    @TableField(value = "VehicleNo")
    private java.lang.String vehicleNo;
	/**车类型*/
	@Excel(name = "车类型", width = 15)
    @Schema(description = "车类型")
    @TableField(value = "VehicleType")
    private java.lang.String vehicleType;
	/**运输公司*/
	@Excel(name = "运输公司", width = 15)
    @Schema(description = "运输公司")
    @TableField(value = "TransDept")
    private java.lang.String transDept;
	/**未知*/
    @Schema(description = "未知")
    @TableField(value = "ShiftType")
    private java.lang.String shiftType;
	/**未知*/
    @Schema(description = "未知")
    @TableField(value = "ComputerName")
    private java.lang.String computerName;
    /**检验人*/
    @Excel(name = "检验人", width = 15)
    @Schema(description = "检验人")
    @TableField(value = "WeightChecker")
    private java.lang.String weightChecker;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "InstrumentNo")
    private java.lang.String instrumentNo;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "ImportStatus")
    private java.lang.String importStatus;
    /**毛重*/
    @Schema(description = "毛重")
    @Excel(name = "毛重", width = 15)
    @TableField(value = "WeightGross")
    private java.lang.Float weightGross;
    /**皮重*/
    @Schema(description = "皮重")
    @Excel(name = "皮重", width = 15)
    @TableField(value = "WeightTare")
    private java.lang.Float weightTare;
    /**净重*/
    @Schema(description = "净重")
    @Excel(name = "净重", width = 15)
    @TableField(value = "WeightNet")
    private java.lang.Float weightNet;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "WeightDeduction")
    private java.lang.Float weightDeduction;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "BillingUnit")
    private java.lang.Float billingUnit;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "BillingTotal")
    private java.lang.Float billingTotal;
    /**未知*/
    @Schema(description = "未知")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "TimeLoading")
    private java.util.Date timeLoading;
    /**毛重时间*/
    @Schema(description = "毛重时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "TimeWeightingG")
    @Excel(name = "毛重时间", width = 15)
    private java.util.Date timeWeightingG;
    /**皮重时间*/
    @Schema(description = "皮重时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "TimeWeightingT")
    @Excel(name = "皮重时间", width = 15)
    private java.util.Date timeWeightingT;
    /**净重时间*/
    @Schema(description = "净重时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "TimeWeightingN")
    @Excel(name = "净重时间", width = 15)
    private java.util.Date timeWeightingN;
    /**备注*/
    @Schema(description = "备注")
    @TableField(value = "Memo")
    private java.lang.String memo;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "RecordStatus")
    private java.lang.Integer recordStatus;
    /**记录时间*/
    @Schema(description = "记录时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "RecordCreatedTime")
    private java.util.Date recordCreatedTime;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "RecordCreatorId")
    private java.lang.Integer recordCreatorId;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "FieldNo")
    private java.lang.String fieldNo;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "InputType")
    private java.lang.String inputType;
    /**垃圾类型*/
    @Schema(description = "垃圾类型")
    @TableField(value = "GarbageType")
    @Excel(name = "垃圾类型", width = 15)
    private java.lang.String garbageType;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "RecordVersion")
    private java.lang.Integer recordVersion;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "VehicleDoorNo")
    private java.lang.String vehicleDoorNo;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "DepartmentSTA")
    private java.lang.String departmentSTA;
    /**拍照时间*/
    @Schema(description = "拍照时间")
    @JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(value = "TimePhoto")
    private java.util.Date timePhoto;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "RfidTag")
    private java.lang.String rfidTag;
    /**未知*/
    @Schema(description = "未知")
    @TableField(value = "Region")
    private java.lang.String region;
    /**
     * 查询申请日期-开始
     */
    @JsonFormat(timezone = "Asia/Shanghai", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //@Schema(description = "查询询价日期-开始")
    @TableField(exist = false)
    private Date searchDateStart;
    /**
     * 查询申请日期-结束
     */
    @JsonFormat(timezone = "Asia/Shanghai", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //@Schema(description = "查询询价日期-结束")
    @TableField(exist = false)
    private Date searchDateEnd;
}
