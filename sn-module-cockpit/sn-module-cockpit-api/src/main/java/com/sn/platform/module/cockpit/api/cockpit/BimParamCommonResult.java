package com.sn.platform.module.cockpit.api.cockpit;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants;
import lombok.Data;

import java.io.Serializable;

/**
 * 数字孪生体平台图表属性通用返回
 *
 * @param <T> 数据泛型
 */
@Data
public class BimParamCommonResult<T> implements Serializable {

    /**
     * 错误码
     *
     * @see ErrorCode#getCode()
     */
    private Integer code;
    /**
     * 返回数据
     */
    private T data;

    private String status;

    public static <T> BimParamCommonResult<T> success(T data) {
        BimParamCommonResult<T> result = new BimParamCommonResult<>();
        result.code = GlobalErrorCodeConstants.SUCCESS.getCode();
        result.data = data;
        return result;
    }

}
