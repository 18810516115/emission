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
 * @Description: 采购申请
 * @Author: jeecg-boot
 * @Date:   2025-04-22
 * @Version: V1.0
 */
@Data
@TableName("wm_purchase_requisition")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Schema(description="采购申请")
public class WmPurchaseRequisition implements Serializable {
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
	/**申请单号*/
	@Excel(name = "申请单号", width = 15)
    @Schema(description = "申请单号")
    private java.lang.String requisitionCode;
	/**申请人*/
	@Excel(name = "申请人", width = 15)
    @Schema(description = "申请人")
    @Dict(dictTable = "sys_user", dicText = "realname", dicCode = "id")
    private java.lang.String applyUser;
	/**需求部门*/
	@Excel(name = "需求部门", width = 15)
    @Dict(dictTable = "sys_depart", dicText = "depart_name", dicCode = "id")
    @Schema(description = "需求部门")
    private java.lang.String demandDepart;
	/**采购部门*/
	@Excel(name = "采购部门", width = 15)
    @Schema(description = "采购部门")
    @Dict(dictTable = "sys_depart", dicText = "depart_name", dicCode = "id")
    private java.lang.String purchaseDepart;
	/**申请总金额*/
	@Excel(name = "申请总金额", width = 15)
    @Schema(description = "申请总金额")
    private java.math.BigDecimal totalAmount;
	/**备注说明*/
	@Excel(name = "备注说明", width = 15)
    @Schema(description = "备注说明")
    private java.lang.String remark;
	/**审批状态0草稿 1审批中  2审批通过 3驳回*/
	@Excel(name = "审批状态", width = 15)
    @Schema(description = "审批状态")
    @Dict(dicCode = "approve_status")
    private java.lang.Integer status;
	/**删除标识 0否 1是*/
	@Excel(name = "删除标识", width = 15)
    @Dict(dicCode = "yn")
    @Schema(description = "删除标识")
    @TableLogic
    private java.lang.Integer delFlag;
}
