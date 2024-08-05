package com.sn.platform.module.security.dal.dataobject.videobind;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 安全管理摄像绑定 DO
 *
 * @author ZhangHH
 */
@TableName("security_video_bind")
@KeySequence("security_video_bind_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VideoBindDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(type = IdType.INPUT)
    private String id;
    /**
     * 工单类型
     */
    private Integer orderType;
    /**
     * 设备编号
     */
    private String deviceId;
    /**
     * 设备编号
     */
    private String deviceName;
    /**
     * 设备编号
     */
    private String videoUrl;
    /**
     * 第三方编号
     */
    private String deviceNameEn;
    /**
     * 轮询时间
     */
    private Integer pollTime;
}
