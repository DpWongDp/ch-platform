package com.sn.platform.module.security.dal.dataobject.deploydevicerelation;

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
@TableName("security_deploy_device_relation")
@KeySequence("security_deploy_device_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeployDeviceRelationDO extends BaseDO {

    /**
     * 人脸组布控ID
     */
    @TableId(type = IdType.INPUT)
    private String deployId;
    /**
     * 设备编码
     */
    private String deviceCode;
    /**
     * 第三方标识符
     */
    private String cameraIndexCodes;

    /**
     * 抓拍点名称
     */
    private String catPlace;


}
