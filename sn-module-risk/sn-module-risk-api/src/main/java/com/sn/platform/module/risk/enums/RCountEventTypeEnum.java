package com.sn.platform.module.risk.enums;

import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>报表统计类型枚举类</h1>
 * @author laona
 * @since 2023/12/18
 */
@AllArgsConstructor
@Getter
public enum RCountEventTypeEnum {
    /**
     * 来源
     */
    SOURCE("source"),
    /**
     * 区域/位置
     */
    LOCATION("location"),
    /**
     * 级别
     */
    LEVEL("level"),
    /**
     * 部门
     */
    DEPARTMENT("department"),
    
    /**
     * 岗位/场所
     */
    STATION("station"),
    /**
     * 设备设置
     */
    EQUIPMENT("equipment"),
    /**
     * 作业活动
     */
    OPERATION("operation")
    ;
    
    /**
     * 类型
     */
    private final String name;
    
    public static RCountEventTypeEnum of(String name) {
        for (RCountEventTypeEnum typeEnum : values()) {
            if (StrUtil.equals(typeEnum.getName(), name)) {
                return typeEnum;
            }
        }
        throw ServiceExceptionUtil.exception("报表统计类型不存在");
    }
    
    @Override
    public String toString() {
        return name();
    }
}
