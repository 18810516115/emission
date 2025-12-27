package org.jeecg.modules.wmhb.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * @Description: 车辆进出口台账
 * @Author: jeecg-boot
 * @Date:   2025-12-04
 * @Version: V1.0
 */
@Data
@TableName("wm_in_out_car")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="车辆进出口台账")
public class WmInOutCar implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    private java.lang.String id;
	/**创建人*/
    @Schema(description = "创建人")
    private java.lang.String createBy;
	/**创建日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建日期")
    private java.util.Date createTime;
	/**更新人*/
    @Schema(description = "更新人")
    private java.lang.String updateBy;
	/**更新日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新日期")
    private java.util.Date updateTime;
	/**所属部门*/
    @Schema(description = "所属部门")
    private java.lang.String sysOrgCode;
	/**出入口编号*/
	@Excel(name = "出入口编号", width = 15)
    @Schema(description = "出入口编号")
    private java.lang.String inOutNo;
	/**道闸编号*/
	@Excel(name = "道闸编号", width = 15)
    @Schema(description = "道闸编号")
    private java.lang.String barrierGateNo;
	/**进出厂状态*/
	@Excel(name = "进出厂状态", width = 15)
    @Schema(description = "进出厂状态")
    private java.lang.String inOutStatus;
	/**进厂时间*/
	@Excel(name = "进厂时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "进厂时间")
    private java.util.Date inTime;
	/**出厂时间*/
	@Excel(name = "出厂时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "出厂时间")
    private java.util.Date outTime;
	/**进厂照片*/
	@Excel(name = "进厂照片", width = 15)
    @Schema(description = "进厂照片")
    private java.lang.String inPhoto;
	/**出厂照片*/
	@Excel(name = "出厂照片", width = 15)
    @Schema(description = "出厂照片")
    private java.lang.String outPhoto;
	/**车牌号码*/
	@Excel(name = "车牌号码", width = 15)
    @Schema(description = "车牌号码")
    private java.lang.String carNo;
	/**号牌颜色*/
	@Excel(name = "号牌颜色", width = 15)
    @Schema(description = "号牌颜色")
    private java.lang.String numberColor;
	/**车辆类型*/
	@Excel(name = "车辆类型", width = 15)
    @Schema(description = "车辆类型")
    private java.lang.String carCategory;
	/**车辆识别代码*/
	@Excel(name = "车辆识别代码", width = 15)
    @Schema(description = "车辆识别代码")
    private java.lang.String identifyCode;
	/**注册登记日期*/
	@Excel(name = "注册登记日期", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "注册登记日期")
    private java.util.Date registerDate;
	/**车辆型号*/
	@Excel(name = "车辆型号", width = 15)
    @Schema(description = "车辆型号")
    private java.lang.String carModel;
	/**发动机型号*/
	@Excel(name = "发动机型号", width = 15)
    @Schema(description = "发动机型号")
    private java.lang.String engineModel;
	/**发动机生产厂*/
	@Excel(name = "发动机生产厂", width = 15)
    @Schema(description = "发动机生产厂")
    private java.lang.String engineFactory;
	/**发动机编号*/
	@Excel(name = "发动机编号", width = 15)
    @Schema(description = "发动机编号")
    private java.lang.String engineCode;
	/**燃料类型*/
	@Excel(name = "燃料类型", width = 15)
    @Schema(description = "燃料类型")
    private java.lang.String fuelCategory;
	/**排放标准*/
	@Excel(name = "排放标准", width = 15)
    @Schema(description = "排放标准")
    private java.lang.String effluentStandard;
	/**使用性质*/
	@Excel(name = "使用性质", width = 15)
    @Schema(description = "使用性质")
    private java.lang.String useFor;
	/**联网状态*/
	@Excel(name = "联网状态", width = 15, dicCode = "yes_no")
	@Dict(dicCode = "yes_no")
    @Schema(description = "联网状态")
    private java.lang.String onlineStatus;
	/**随车清单*/
	@Excel(name = "随车清单", width = 15)
    @Schema(description = "随车清单")
    private java.lang.String list;
	/**行驶证*/
	@Excel(name = "行驶证", width = 15)
    @Schema(description = "行驶证")
    private java.lang.String drivingLicense;
	/**运输货物名称*/
	@Excel(name = "运输货物名称", width = 15)
    @Schema(description = "运输货物名称")
    private java.lang.String freightName;
	/**运输量*/
	@Excel(name = "运输量", width = 15)
    @Schema(description = "运输量")
    private java.lang.String freightVolume;
	/**车队名称*/
	@Excel(name = "车队名称", width = 15)
    @Schema(description = "车队名称")
    private java.lang.String teamName;
	/**附件*/
	@Excel(name = "附件", width = 15)
    @Schema(description = "附件")
    private java.lang.String file;
	/**车辆照片*/
	@Excel(name = "车辆照片", width = 15)
    @Schema(description = "车辆照片")
    private java.lang.String img;
}
