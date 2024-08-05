package com.sn.platform.module.risk.service.notify;

/**
 * <h1>站内信类</h1>
 * @author laona
 * @since 2024-05-13
 */
public interface NotifyMessageService {
    
    /**
     * 发送安全检查记录待处理站内信
     * <p>
     * 生成安全检查记录的时候触发
     * @param planId 安全检查计划 ID
     * @param inspectName 安全检查记录名称
     */
    void sendInspectRecordMessage(Long planId, String inspectName);
    
    /**
     * 发送安全随手拍待处理站内信
     * <p>
     * 通过随手拍审核时候触发
     * @param id 随手拍记录 ID
     * @param casualPhotoName 随手拍记录名称
     */
    void sendCasualPhotoMessage(Long id, String casualPhotoName);
    
}
