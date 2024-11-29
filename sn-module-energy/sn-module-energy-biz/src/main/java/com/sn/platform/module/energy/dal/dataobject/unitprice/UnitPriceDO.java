package com.sn.platform.module.energy.dal.dataobject.unitprice;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.tenant.core.db.TenantBaseDO;
import lombok.*;

import java.util.Date;

/**
 * 能源单价配置 DO
 *
 * @author 广西文船
 */
@TableName("energy_unit_price")
@KeySequence("energy_unit_price_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnitPriceDO extends TenantBaseDO {

    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 能源名称
     */
    private String name;
    /**
     * 单价
     */
    private String unitPrice;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 能源类型(1:电,2:水,3:气)
     */
    private Integer energyType;
    /**
     * 单价单位
     */
    private String unitPriceUnit;
    /**
     * 有效开始时间
     */
    private Date startDate;
    /**
     * 有效结束时间
     */
    private Date endDate;
    /**
     * 是否启用
     */
    private Boolean enabled;
    /**
     * 备注(200字)
     */
    private String remark;
}
