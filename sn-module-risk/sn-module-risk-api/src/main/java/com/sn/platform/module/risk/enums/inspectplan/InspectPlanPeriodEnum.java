package com.sn.platform.module.risk.enums.inspectplan;

import com.sn.platform.framework.common.exception.ServiceException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.util.ObjectUtils;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;

/**
 * <h1>检查计划周期枚举类</h1>
 * @author laona
 * @since 2023/11/7
 */
@Getter
@AllArgsConstructor
public enum InspectPlanPeriodEnum {
    //2024.08.28修改：按字典进行修改

    /**
     * 按照循环
     */
    WEEK(3, "按周循环"),
    /**
     * 按月循环
     */
    MONTH(2, "按月循环"),
    /**
     * 立即执行
     */
    RIGHT_NOW(1, "立即执行"),
    ;

    private final Integer code;
    private final String msg;

    public static InspectPlanPeriodEnum valueOf(Integer code) {
        for (InspectPlanPeriodEnum periodEnum : values()) {
            if (ObjectUtils.nullSafeEquals(periodEnum.getCode(), code)) {
                return periodEnum;
            }
        }
        throw new ServiceException(INTERNAL_SERVER_ERROR.getCode(), "检查计划周期不存在");
    }
}
