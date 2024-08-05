package com.sn.platform.module.assets.dal.dataobject.meteringtool;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseNotDeletedDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 计量工具 DO
 *
 * @author 广西文船
 */
@TableName("assets_metering_tool")
@KeySequence("assets_metering_tool_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeteringToolDO extends BaseNotDeletedDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 仪器名称
     */
    private String name;
    /**
     * 管理编号
     */
    private String manageCode;
    /**
     * 机身编号
     */
    private String robotCode;
    /**
     * 规格型号
     */
    private String spec;
    /**
     * 制造厂家
     */
    private String makeName;
    /**
     * 有效日期
     */
    private LocalDateTime validTime;
    /**
     * 位置ID
     */
    private Long spaceId;
    /**
     * 位置名称
     */
    private String spaceName;
    /**
     * 是否生成记录， 0 否 1是
     */
    private Integer generateState;

}
