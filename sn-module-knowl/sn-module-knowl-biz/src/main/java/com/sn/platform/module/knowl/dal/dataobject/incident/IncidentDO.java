package com.sn.platform.module.knowl.dal.dataobject.incident;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 安全知识事故案例库 DO
 *
 * @author 广西文船
 */
@TableName("knowl_incident")
@KeySequence("knowl_incident_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IncidentDO extends BaseNotDeletedDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 事故名称
     */
    private String name;
    /**
     * 事故编号
     */
    private String code;
    /**
     * 发生时间
     */
    private LocalDateTime happenTime;
    /**
     * 事故类型(knowl_incident_type)
     */
    private Integer incidentType;
    /**
     * 事故等级(knowl_incident_level)
     */
    private Integer incidentLevel;
    /**
     * 附件Url
     */
    private String fileUrl;
    /**
     * 事故描述
     */
    private String description;

}
