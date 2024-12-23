package com.sn.platform.module.energy.dal.dataobject.productdevicerelation;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 设备用能配置和设备关联 DO
 *
 * @author 生产安全
 */
@TableName("energy_product_device_relation")
@KeySequence("energy_product_device_relation_seq")
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDeviceRelationDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 产品id或者设备id
     */
    private Long productId;
    /**
     * 产品/设备名称
     */
    private String productName;
    /**
     * 设备ID(电表)
     */
    private String deviceId;
    /**
     * 绑定设备名称
     */
    private String deviceName;
    /**
     * (区分产品或设备)1.产品,2.设备
     */
    private Integer type;

}
