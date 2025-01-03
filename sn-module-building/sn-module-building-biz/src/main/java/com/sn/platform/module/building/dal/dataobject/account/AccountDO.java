package com.sn.platform.module.building.dal.dataobject.account;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.building.dal.dataobject.labelconfig.LabelConfigDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产台账管理 DO
 *
 * @author 顺德农商行
 */
@TableName("building_account")
@KeySequence("building_account_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 资产编号
     */
    private String propertyCode;
    /**
     * 资产品类
     */
    private Long propertyTypeId;
    /**
     * 资产名称
     */
    private String propertyName;
    /**
     * 是否入库(0:否,1:是)
     */
    private Integer storeStatus;
    /**
     * 资产使用状态(0:已登记,1:闲置中,2:在用中,3:维修中,4:已报废,5:已报丢)
     */
    private Integer status;
    /**
     * 位置id
     */
    private Long spaceId;
    /**
     * 是否正在执行(0:没有,1:有)针对仓管工单
     */
    private Integer executeStatus;

    /**
     * 位置
     */
    private String spaceName;
    /**
     * 配置
     */
    private String configName;
    /**
     * 原值
     */
    private String originalValue;
    /**
     * 采购日期
     */
    private LocalDateTime purchaseTime;
    /**
     * 保修期(月)
     */
    private Integer warrantyTime;
    /**
     * 最小残值(保留两位小数)
     */
    private BigDecimal lowerSalvageValue;
    /**
     * 摊销时间(月)
     */
    private Integer amortizationTime;
    /**
     * 资产标签
     */
    private Long propertyLabelId;
    /**
     * 资产照片
     */
    private String propertyPicture;
    /**
     * 选件描述
     */
    private String remarks;
    /**
     * 挂账人
     */
    private Long userId;
    /**
     * RFID编号
     */
    private Long rfidId;
    /**
     * 摄像头id(多选)
     */
    private String cameraIds;
    /**
     * 挂账人账号
     */
    private String userName;
    /**
     * 挂账人名字
     */
    private String nickname;
    /**
     * 挂账人所属部门名字
     */
    private String userDeptName;
    /**
     * 挂账人所属部门id
     */
    private Long userDeptId;
    /**
     * 品类信息
     */
    @TableField(exist = false)
    private RcategoryConfigDO rcategoryConfigDO;
    /**
     * RFID编号信息
     */
    @TableField(exist = false)
    private RfidConfigDO rfidConfigDO;
    /**
     * 标签信息
     */
    @TableField(exist = false)
    private LabelConfigDO labelConfigDO;
    /**
     * 摄像头信息
     */
    @TableField(exist = false)
    private List<DeviceRespDTO> assetsList;
    /**
     * 新的位置id
     */
    @TableField(exist = false)
    private Long newSpaceId;
    /**
     * 新的位置
     */
    @TableField(exist = false)
    private String newSpaceName;
}