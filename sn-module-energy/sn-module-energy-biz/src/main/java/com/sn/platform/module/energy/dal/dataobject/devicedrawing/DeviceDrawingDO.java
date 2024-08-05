package com.sn.platform.module.energy.dal.dataobject.devicedrawing;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 能源设备图纸关联 DO
 *
 * @author 广西文船
 */
@TableName("energy_device_drawing")
@KeySequence("energy_device_drawing_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceDrawingDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 图纸名称
     */
    private String energyDrawingName;
    /**
     * 设备id
     */
    private Integer deviceId;
    /**
     * 附件信息
     */
    private String file;
    /**
     * 产品分类
     */
    private Integer productType;
    /**
     * 文件类型(information_file_type)
     */
    private Integer fileType;

}
