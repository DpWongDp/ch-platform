package com.sn.platform.module.assets.dal.dataobject.processtypelink;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 生产工艺映射 DO
 *
 * @author ZhangHH
 */
@TableName("assets_process_type_link")
@KeySequence("assets_process_type_link_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcessTypeLinkDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 工艺类型id宏观
     */
    private Long processTypeId;
    /**
     * 工艺类型id微观
     */
    private Long processTypeDeId;
    /**
     * 描述
     */
    private String description;

}
