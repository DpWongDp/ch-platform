package com.sn.platform.module.assets.api.driver.model;

import com.google.common.collect.Lists;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class ProductModel implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 5016992789068541487L;

    private String productKey;//产品Key
    private List<PropertyTemplateParamDTO> propertys = Lists.newArrayList();//属性
    private List<ServerTemplateParamDTO> services = Lists.newArrayList();//服务
    private List<EventTemplateParamDTO> events = Lists.newArrayList();//事件


}
