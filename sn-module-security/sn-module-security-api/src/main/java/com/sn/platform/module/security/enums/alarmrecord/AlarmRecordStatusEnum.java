package com.sn.platform.module.security.enums.alarmrecord;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 告警处理状态枚举类
 *
 * @author LLD
 * @date 2024/10/30
 */
@Getter
@AllArgsConstructor
public enum AlarmRecordStatusEnum {

    unconfirmed("未确认"),
    confirmed("已确认");

    private final String label;

    private static final Map<Integer, AlarmRecordStatusEnum> CODE_MAP =
            Arrays.stream(values())
                    .collect(Collectors.toMap(
                            AlarmRecordStatusEnum::getCode,
                            status -> status
                    ));

    /**
     * 获取枚举的序号值 (0或1)
     */
    public Integer getCode() {
        return this.ordinal();
    }

    /**
     * 根据整数值获取中文标签
     * @param code 枚举的序号 (0:未确认, 1:已确认)
     * @return 对应的中文标签，无效时返回null
     */
    public static String getLabelByCode(Integer code) {
        AlarmRecordStatusEnum status = CODE_MAP.get(code);
        return status != null ? status.getLabel() : null;
    }
}