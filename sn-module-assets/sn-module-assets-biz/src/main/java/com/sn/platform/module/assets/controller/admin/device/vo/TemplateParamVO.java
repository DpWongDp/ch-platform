package com.sn.platform.module.assets.controller.admin.device.vo;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.module.assets.enums.device.DeviceDataTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author ZHH
 * @description 属性
 * @date 2023/11/21 20:47
 */
@Data
@Slf4j
public class TemplateParamVO {

    @Schema(description = "服务")
    private List<ServerTemplateParamVO> service;

    @Schema(description = "事件")
    private List<EventTemplateParamVO> event;

    @Schema(description = "属性")
    private List<PropertyTemplateParamVO> property;

    /**
     * 获取属性对应数值
     * 枚举则返回对应枚举的中文描述，其他相关按解析类型返回对应属性值
     * @param key 待查询标识
     * @param value 实际物模型值
     * @return 转换后的数据值
     */
    public Object getPropertyValue(String key, Object value) throws Exception{
        if(StrUtil.isEmpty(key)){
            throw new Exception("待查询标识key不能为空");
        }
        List<PropertyTemplateParamVO> property = this.getProperty();
        if(null == property || property.size() <= 0){
            throw new Exception("获取属性值失败！物模型属性配置未定义");
        }
        PropertyTemplateParamVO templateParam = property.stream()
                .filter(item -> item.getPropertyCode().equals(key)).findFirst()
                .orElse(null);
        if(null == templateParam){
            throw new Exception("获取属性值失败！无当前查询标识配置");
        }
        Integer dataType = Integer.valueOf(templateParam.getDataType());
        // 开始解析数据
        if(DeviceDataTypeEnum.TEXT.getValue().equals(dataType)){
            return value;
        }else if(DeviceDataTypeEnum.ENUM.getValue().equals(dataType)){
            JSONObject specs = JSONUtil.parseObj(templateParam.getSpecs());
            return specs.getStr(String.valueOf(value));
        }else if(DeviceDataTypeEnum.BOOLEAN.getValue().equals(dataType)){
            JSONObject specs = JSONUtil.parseObj(templateParam.getSpecs());
            return specs.getStr(String.valueOf(value));
        }else if(DeviceDataTypeEnum.INT.getValue().equals(dataType)){
            return String.valueOf(value);
        }else if(DeviceDataTypeEnum.LONG.getValue().equals(dataType)){
            return String.valueOf(value);
        }else if(DeviceDataTypeEnum.FLOAT.getValue().equals(dataType)){
            return String.valueOf(value);
        }else if (DeviceDataTypeEnum.DOUBLE.getValue().equals(dataType)){
            return String.valueOf(value);
        }else {
            throw new Exception("未知或属于未解析数据类型，请联系系统管理员");
        }
    }

    /**
     * 获取属性详细信息
     * @param key 待查询标识
     * @return 属性详细信息对象
     * @throws Exception
     */
    public PropertyTemplateParamVO getPropertySingle(String key) throws Exception{
        if(StrUtil.isEmpty(key)){
            throw new Exception("待查询标识key不能为空");
        }
        List<PropertyTemplateParamVO> property = this.getProperty();
        if(null == property || property.size() <= 0){
            throw new Exception("获取属性值失败！物模型属性配置未定义");
        }
        PropertyTemplateParamVO templateParam = property.stream()
                .filter(item -> item.getPropertyCode().equals(key)).findFirst()
                .orElse(null);
        if(null == templateParam){
            throw new Exception("获取属性值失败！无当前查询标识配置");
        }
        return templateParam;
    }


}
