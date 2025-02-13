package com.sn.platform.module.rule.controller.admin.scenetrigger.bo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author laona
 * @since 2025/1/17
 */
@Data
public class TriggerBO implements Serializable {
    @Serial
    private static final long serialVersionUID = -6672891718826835449L;
    /**
     * 主键ID
     */
    private String id;
    /**
     * 场景ID
     */
    private String sceneId;
    /**
     * 类型名称
     */
    private String name;
    /**
     * 设备触发(json,[type]为[device]时不能为空)
     */
    private DeviceTriggerBO device;
    /**
     * 定时器触发(json,[type]为[timer]时不能为空)
     */
    private TimerTriggerBO timer;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 类型(device,timer,manual)
     */
    private String type;
    /**
     * 产品ID
     */
    private String productId;
    /**
     * 手动触发(json,[type]为[manual时不能为空])
     */
    private String manual;
    /**
     * 防抖配置(n秒内只处理第一次)
     */
    private Long shakeLimit;

}
