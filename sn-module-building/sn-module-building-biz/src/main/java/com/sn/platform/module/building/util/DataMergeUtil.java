package com.sn.platform.module.building.util;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

/**
 * 合并数据工具类
 *
 * @author lidongming
 */
public class DataMergeUtil {

    /**
     * <h3>合并物模型数据</h3>
     * @param source 设备派生物模型-Json格式
     * @param target 产品物模型-Json格式
     * @return {@link String}
     */
    public static String mergeData(String source,String target){
        if(ObjectUtil.isNull(source)){
            return target;
        }
        if(ObjectUtil.isNull(target)){
            return source;
        }

        return JSONUtil.toJsonStr(
                jsonMerge(JSONUtil.parseObj(source), JSONUtil.parseObj(target))
        );
    }

    private static JSONObject jsonMerge(JSONObject source,JSONObject target){

        target.putAll(source);

        /*for (String key : source.keySet()) {
            Object value = source.get(key);
            if (!target.containsKey(key)) {
                target.set(key, value);
            } else {
                if (value instanceof JSONObject) {
                    JSONObject valueJson = (JSONObject) value;
                    JSONObject targetValue = jsonMerge(valueJson, target.getJSONObject(key));
                    target.set(key, targetValue);
                } else if (value instanceof JSONArray) {
                    JSONArray valueArray = (JSONArray) value;
                    for (int i = 0; i < valueArray.size(); i++) {
                        JSONObject obj = (JSONObject) valueArray.get(i);
                        JSONObject targetValue = jsonMerge(obj, (JSONObject) target.getJSONArray(key).get(i));
                        target.getJSONArray(key).set(i, targetValue);
                    }
                } else {
                    target.set(key, value);
                }
            }
        }*/
        return target;
    }
}
