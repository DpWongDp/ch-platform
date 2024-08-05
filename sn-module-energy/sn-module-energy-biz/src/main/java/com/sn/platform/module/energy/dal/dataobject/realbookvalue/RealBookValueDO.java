package com.sn.platform.module.energy.dal.dataobject.realbookvalue;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 实际产值 DO
 *
 * @author 超级管理员
 */
@TableName("energy_real_book_value")
@KeySequence("energy_real_book_value_seq")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RealBookValueDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 实际产值(万元,两位小数)
     */
    private BigDecimal bookValue;
    /**
     * 统计日期
     */
    private LocalDateTime statisticDate;
    /**
     * 备注(200字)
     */
    private String remark;
    /**
     * 区域ID
     */
    private Long locationId;
    /**
     * 区域名称
     */
    private String locationName;

}
