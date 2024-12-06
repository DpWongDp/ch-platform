package com.sn.platform.framework.common.message;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * 通用消息体
 * @author LLD
 * @date 2024/10/29
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseMessage implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 消息ID
     */
    private String messageId;

    /**
     * 消息类型
     */
    private String messageType;
    
    /**
     * 仪表类型(目前专用于能源仪表)
     */
    private String meterType;

    /**
     * 第三标识
     */
    private String thingId;

    /**
     * 数据 data
     */
    private Object payload;

    /**
     * 时间戳(当前消息生成的时间戳)
     */
    private Long timestamp;

    /**
     * 用户信息
     */
    private UserInfo userInfo;

    /**
     * 拓展字段
     */
    private Map<String, Object> extension;

    public static BaseMessage of() {
        return new BaseMessage();
    }

    /**
     * <h2>用户信息</h2>
     */
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class UserInfo {
        /**
         * 用户ID
         */
        private String userId;
        /**
         * 昵称
         */
        private String nickname;
        /**
         * 租户 ID
         */
        private String tenantId;

        public static UserInfo of() {
            return new UserInfo();
        }
    }
}
