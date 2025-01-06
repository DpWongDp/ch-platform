package com.sn.platform.module.assets.dal.dataobject.space;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import lombok.*;

import java.util.List;

/**
 * 空间信息 DO
 *
 * @author lidongming
 */
@TableName("assets_space")
@KeySequence("assets_space_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpaceDeviceDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private String id;
    /**
     * 空间名称
     */
    private String spaceName;
    /**
     * 空间编码
     */
    private String spaceCode;
    /**
     * 父id
     */
    private Long parentId;
    /**
     * 显示顺序
     */
    private Integer sort;
    /**
     * 设备列表
     */
    private List<DeviceDO> deviceDOList;
}
