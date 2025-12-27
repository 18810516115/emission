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
 * @Description: 非道路移动设备台账
 * @Author: jeecg-boot
 * @Date:   2025-12-04
 * @Version: V1.0
 */
@Data
@TableName("wm_not_road_device")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="非道路移动设备台账")
public class WmNotRoadDevice implements Serializable {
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
	/**环保登记编码*/
	@Excel(name = "环保登记编码", width = 15)
    @Schema(description = "环保登记编码")
    private java.lang.String envRegisterCode;
	/**机械生产日期*/
	@Excel(name = "机械生产日期", width = 15, format = "yyyy-MM-dd")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Schema(description = "机械生产日期")
    private java.util.Date machineProduceDate;
	/**车牌号码*/
	@Excel(name = "车牌号码", width = 15)
    @Schema(description = "车牌号码")
    private java.lang.String carNo;
	/**排放标准*/
	@Excel(name = "排放标准", width = 15)
    @Schema(description = "排放标准")
    private java.lang.String effluentStandard;
	/**燃料类型*/
	@Excel(name = "燃料类型", width = 15)
    @Schema(description = "燃料类型")
    private java.lang.String fuelCategory;
	/**机械种类*/
	@Excel(name = "机械种类", width = 15)
    @Schema(description = "机械种类")
    private java.lang.String machineCategory;
	/**机械环保代码/产品识别码*/
	@Excel(name = "机械环保代码/产品识别码", width = 15)
    @Schema(description = "机械环保代码/产品识别码")
    private java.lang.String envCode;
	/**机械型号*/
	@Excel(name = "机械型号", width = 15)
    @Schema(description = "机械型号")
    private java.lang.String machineModel;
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
    private java.lang.String engineSn;
	/**整车（机）铭牌*/
	@Excel(name = "整车（机）铭牌", width = 15)
    @Schema(description = "整车（机）铭牌")
    private java.lang.String carNameplate;
	/**发动机铭牌*/
	@Excel(name = "发动机铭牌", width = 15)
    @Schema(description = "发动机铭牌")
    private java.lang.String engineNameplate;
	/**机械环保标签*/
	@Excel(name = "机械环保标签", width = 15)
    @Schema(description = "机械环保标签")
    private java.lang.String envTag;
	/**所属人 （单位）*/
	@Excel(name = "所属人 （单位）", width = 15)
    @Schema(description = "所属人 （单位）")
    private java.lang.String ownBy;
	/**附件*/
	@Excel(name = "附件", width = 15)
    @Schema(description = "附件")
    private java.lang.String file;
	/**设备照片*/
	@Excel(name = "设备照片", width = 15)
    @Schema(description = "设备照片")
    private java.lang.String img;
}
