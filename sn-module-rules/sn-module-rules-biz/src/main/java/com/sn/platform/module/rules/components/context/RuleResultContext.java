package com.sn.platform.module.rules.components.context;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

/**
 * <h1>结果上下文</h1>
 * @author laona
 * @since 2024/1/12
 */
@Getter
@Setter
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor(staticName = "of")
public class RuleResultContext {

    private String thingId;
    private String messageId;
    private String messageType;
    private Long timestamp;
    private Map<String, Object> external;
}
