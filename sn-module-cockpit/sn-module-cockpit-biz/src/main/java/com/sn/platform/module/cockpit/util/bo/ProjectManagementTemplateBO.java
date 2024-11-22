package com.sn.platform.module.cockpit.util.bo;

import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企dp-screen-api接口响应模板类
 * @date 2024/11/22
 */
@Data
public class ProjectManagementTemplateBO {

    /**
     * 响应码
     */
    private String code;

    /**
     * 时间戳
     */
    private Long time;

    /**
     * 信息
     */
    private String msg;

    /**
     * 附件
     */
    private String annex;

    /**
     * 是否成功
     */
    private Boolean success;

    /**
     * 是否完成
     */
    private Boolean ok;

}
