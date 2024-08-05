package com.sn.platform.module.system.api.notify.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Map;

/**
 * <h1>批量发送结果</h1>
 * @author laona
 * @since 2024/5/13
 */
@Getter
@Setter
@NoArgsConstructor(staticName = "of")
@AllArgsConstructor(staticName = "of")
public class SendResultDTO implements Serializable {
    /**
     * 发送成功 ID
     */
    private Map<String, String> successLog;
    /**
     * 发送失败 ID 和原因
     */
    private Map<String, String> failIdWithLog;
}
