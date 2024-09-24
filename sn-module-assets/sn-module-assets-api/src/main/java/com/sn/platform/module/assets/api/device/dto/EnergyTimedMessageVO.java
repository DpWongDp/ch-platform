package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用于能源MQ推送 VO
 * @author LLD
 * @date 2024/9/10
 */
@Data
public class EnergyTimedMessageVO {

    public EnergyTimedMessageVO(String redisKey) {
        this.redisKey = redisKey;
    }

    @Schema(description = "RedisKey")
    private String redisKey;
}
