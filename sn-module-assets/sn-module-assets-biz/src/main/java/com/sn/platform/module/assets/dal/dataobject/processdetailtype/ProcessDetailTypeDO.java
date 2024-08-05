package com.sn.platform.module.assets.dal.dataobject.processdetailtype;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 生产工艺详细工艺 DO
 *
 * @author ZhangHH
 */
@TableName("assets_process_detail_type")
@KeySequence("assets_process_detail_type_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessDetailTypeDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 工艺类型名称
     */
    private String processDeName;
    /**
     * 工艺编码
     */
    private String processDeCode;

}
