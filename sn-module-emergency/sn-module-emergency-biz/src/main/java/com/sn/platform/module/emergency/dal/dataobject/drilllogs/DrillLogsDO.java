package com.sn.platform.module.emergency.dal.dataobject.drilllogs;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 应急演练记录管理 DO
 *
 * @author 广西文船
 */
@TableName("emergency_drill_logs")
@KeySequence("emergency_drill_logs_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DrillLogsDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 应急演练计划id
     */
    private String emergencyDrilId;
    /**
     * 演练计划(emergency_dril_logs_type) 0 未演练,1 演练
     */
    private int emergencyDrilLogsType;
    /**
     * 实际演练时间
     */
    private LocalDateTime realityTime;
    /**
     * 演练地点
     */
    private String emergencyDrilLocation;
    /**
     * 演练人数
     */
    private Long emergencyDrilNum;
    /**
     * 演练内容
     */
    private String emergencyDrilContent;
    /**
     * 演练日期
     */
    private Date emergencyDrilTime;
    /**
     * 演练照片上传id列表
     */
    private String emergencyDrilPicture;
    /**
     * 演练评估上传文件列表
     */
    private String emergencyDrilFile;

    @TableField(exist = false)
    private String emergencyProposalType;

}
