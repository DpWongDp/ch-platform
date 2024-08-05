package com.sn.platform.module.bpm.enums.task;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.util.ObjectUtils;

/**
 * 任务节点审核结果枚举类
 * @author LLD
 * @date 2023/11/3
 */
@Getter
@AllArgsConstructor
public enum TaskResultEnum {

    /**
     * 审核结果
     */
    REJECT(0, "不通过") {
        @Override
        public Boolean eq(Integer code) {
            return ObjectUtils.nullSafeEquals(REJECT.getResult(), code);
        }
    },

    APPROVE(1, "通过") {
        @Override
        public Boolean eq(Integer code) {
            return ObjectUtils.nullSafeEquals(APPROVE.getResult(), code);
        }
    };

    /**
     * 结果
     */
    private final Integer result;
    /**
     * 描述
     */
    private final String desc;

    /**
     * 审批结果是否通过
     * @param code 结果编码
     * @return true: 通过， false: 不通过
     */
    abstract public Boolean eq(Integer code);

}
