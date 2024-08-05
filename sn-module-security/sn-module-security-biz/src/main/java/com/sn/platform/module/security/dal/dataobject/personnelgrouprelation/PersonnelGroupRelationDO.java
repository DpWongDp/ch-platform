package com.sn.platform.module.security.dal.dataobject.personnelgrouprelation;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 人员与人脸组关系 DO
 *
 * @author ZhangHH
 */
@TableName("security_personnel_group_relation")
@KeySequence("security_personnel_group_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonnelGroupRelationDO extends BaseDO {

    /**
     * 人脸组id
     */
    private String groupId;
    /**
     * 人员id
     */
    @TableId(type = IdType.INPUT)
    private String personnelId;
}
