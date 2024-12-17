package com.sn.platform.module.building.dal.dataobject.metadatashow;

import com.baomidou.mybatisplus.annotation.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 信息发布节目 DO
 *
 * @author laona
 * @date 2024年12月16日
 */
@TableName("building_metadata_show")
@KeySequence("building_metadata_show_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetadataShowDO {

    /**
     * 节目ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 节目名称
     */
    private String name;
    /**
     * 节目类型（1：轮播节目，2：插播节目）
     */
    private Integer type;
    /**
     * 节目状态（0：待审核，1：待发布，2：已发布，3：播放中，4：已下架，5：已删除，6：已过期）
     */
    private Integer dataState;
    /**
     * 副本状态（2：已发布，3：播放中，4：已下架，5：已删除，6：已过期）
     */
    private Integer replicatedState;
    /**
     * 是否播放中（0：否，1：是）
     */
    private Integer playing;
    /**
     * 节目封面
     */
    private String cover;
    /**
     * 最后一次发布的终端SN列表
     */
    private String terminalSns;
    /**
     * 设备名称
     */
    private String deviceNames;
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    private LocalDateTime updateTime;
    /**
     * 创建者，目前使用 SysUser 的 id 编号
     * <p>
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    private String creator;
    /**
     * 更新者，目前使用 SysUser 的 id 编号
     * <p>
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    private String updater;
    /**
     * 是否删除
     */
    @TableLogic
    private Boolean deleted;
}