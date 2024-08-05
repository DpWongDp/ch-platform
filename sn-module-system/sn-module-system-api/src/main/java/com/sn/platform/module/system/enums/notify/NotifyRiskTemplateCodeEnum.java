package com.sn.platform.module.system.enums.notify;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * <h1>通知-安全风险相关模板</h1>
 * @author laona
 * @since 2024-05-13
 */
@Getter
@AllArgsConstructor
public enum NotifyRiskTemplateCodeEnum {
    
    /**
     * 随手拍记录模板
     */
    template_casual_photo,
    
    /**
     * 安全检查记录模板
     */
    template_inspect_record,
    /**
     * 安全知识库-培训计划通知模板
     */
    template_train_info,
    /**
     * 安全知识库-考试计划通知模板
     */
    template_examine_info
    ;
    
    /**
     * 获取 ID
     */
    public String getId() {
        return name();
    }
}
