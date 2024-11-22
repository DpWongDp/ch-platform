package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企dp-screen-api接口响应模板类
 * @date 2024/11/21
 */
@Data
public class DpScreenRespTemplateBO {

    /**
     * 响应码
     */
    private String code;

    /**
     * 执行路径
     */
    private String action;

    /**
     * 信息
     */
    private String msg;

}
