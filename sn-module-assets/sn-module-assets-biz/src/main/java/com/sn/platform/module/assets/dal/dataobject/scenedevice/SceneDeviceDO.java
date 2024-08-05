package com.sn.platform.module.assets.dal.dataobject.scenedevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 生产设备场景关联设备管理 DO
 *
 * @author 广西文船
 */
@TableName("assets_scene_device")
@KeySequence("assets_scene_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SceneDeviceDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 生产设备场景id
     */
    private Long assetsSceneId;
    /**
     * 设备id
     */
    private Long deviceId;

}
