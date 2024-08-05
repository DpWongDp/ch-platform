package com.sn.platform.module.maintenance.utils;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 判定指定参数非空的工具
 * 使用方法: CheckParametersUtil.getInstance().put(object,"参数名").put(object,"参数名")***.checkParameter();
 * 依次put需要校验的参数
 */
public class CheckParametersUtil {
    Map<String, Object> map = new HashMap<>();

    public CheckParametersUtil put(Object object, String parameterName) {
        map.put(parameterName, object);
        return this;
    }
    public static CheckParametersUtil getInstance(){
        return new CheckParametersUtil();
    }
    public void checkParameter() {
        this.checkParameter2(null);
    }

    public void checkParameter2(String errorTitle) {
        errorTitle = null == errorTitle ? "请求参数" : errorTitle;
        for(Map.Entry<String, Object> entry : map.entrySet()) {
            if(isEmpty(entry.getValue())){
                throw exception(errorTitle + entry.getKey() + "不可为空" );
            }
        }
    }
    public String toString(Object object) {
        return object == null ? "" : object.toString();
    }

    public boolean isEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public boolean isEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public boolean isEmpty(String string) {
        return toString(string).isEmpty();
    }

    public boolean isEmptyTrim(String string) {
        return toString(string).trim().isEmpty();
    }

    public boolean isEmpty(Object object) {
        return toString(object).isEmpty();
    }

    public boolean isEmptyTrim(Object object) {
        return toString(object).trim().isEmpty();
    }

    public <T> boolean isEmpty(T[] array) {
        return array == null || array.length == 0;
    }
}
