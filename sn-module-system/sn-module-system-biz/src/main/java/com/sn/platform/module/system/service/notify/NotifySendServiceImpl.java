package com.sn.platform.module.system.service.notify;

import com.google.common.annotations.VisibleForTesting;
import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.system.api.notify.dto.SendResultDTO;
import com.sn.platform.module.system.dal.dataobject.notify.NotifyMessageDO;
import com.sn.platform.module.system.dal.dataobject.notify.NotifyTemplateDO;
import com.sn.platform.module.system.dal.mysql.notify.NotifyMessageMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.system.enums.ErrorCodeConstants.*;

/**
 * 站内信发送 Service 实现类
 *
 * @author xrcoder
 */
@Service
@Validated
@Slf4j
public class NotifySendServiceImpl implements NotifySendService {

    @Resource
    private NotifyTemplateService notifyTemplateService;

    @Resource
    private NotifyMessageService notifyMessageService;

    @Resource
    private NotifyMessageMapper notifyMessageMapper;

    @Override
    public Long sendSingleNotifyToAdmin(Long userId, String templateCode, Map<String, Object> templateParams) {
        return sendSingleNotify(userId, UserTypeEnum.ADMIN.getValue(), templateCode, templateParams);
    }

    @Override
    public Long sendSingleNotifyToMember(Long userId, String templateCode, Map<String, Object> templateParams) {
        return sendSingleNotify(userId, UserTypeEnum.MEMBER.getValue(), templateCode, templateParams);
    }

    @Override
    public Long sendSingleNotify(Long userId, Integer userType, String templateCode, Map<String, Object> templateParams) {
        // 校验模版
        NotifyTemplateDO template = validateNotifyTemplate(templateCode);
        if (Objects.equals(template.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
            log.info("[sendSingleNotify][模版({})已经关闭，无法给用户({}/{})发送]", templateCode, userId, userType);
            return null;
        }
        // 校验参数
        validateTemplateParams(template, templateParams);

        // 发送站内信
        String content = notifyTemplateService.formatNotifyTemplateContent(template.getContent(), templateParams);
        return notifyMessageService.createNotifyMessage(userId, userType, template, content, templateParams);
    }
    
    @Override
    public SendResultDTO sendBatchNotifyToAdmin(List<Long> userIds, String templateCode, Map<String, Object> templateParams) {
        if (CollectionUtils.isEmpty(userIds)) {
            throw exception(NOTIFY_SEND_USERID_MISS);
        }
        // 批量发送站内信给管理员后台用户
        Integer adminUserType = UserTypeEnum.ADMIN.getValue();
        // 校验模版
        NotifyTemplateDO template = validateNotifyTemplate(templateCode);
        if (Objects.equals(template.getStatus(), CommonStatusEnum.DISABLE.getStatus())) {
            log.info("[sendSingleNotify][模版({})已经关闭，无法给用户({}/{})发送]", templateCode, userIds, adminUserType);
            return SendResultDTO.of(Collections.emptyMap(),
                    userIds.stream().collect(Collectors.toMap(String::valueOf,
                            id -> String.format("模版(%s)已经关闭，无法给用户(%s)发送", templateCode, id)))
            );
        }
        // 校验参数
        validateTemplateParams(template, templateParams);
        Map<String, String> successMap = new ConcurrentHashMap<>();
        Map<String, String> failMap = new ConcurrentHashMap<>();
        userIds.forEach(id -> {
            try {
                // 发送站内信
                String content = notifyTemplateService.formatNotifyTemplateContent(template.getContent(), templateParams);
                Long notifyMessage = notifyMessageService.createNotifyMessage(
                        id, adminUserType, template, content, templateParams);
                successMap.put(String.valueOf(id), String.valueOf(notifyMessage));
            } catch (Exception e) {
                failMap.put(String.valueOf(id), e.getLocalizedMessage());
            }
        });
        return SendResultDTO.of(successMap, failMap);
    }
    
    @VisibleForTesting
    public NotifyTemplateDO validateNotifyTemplate(String templateCode) {
        // 获得站内信模板。考虑到效率，从缓存中获取
        NotifyTemplateDO template = notifyTemplateService.getNotifyTemplateByCodeFromCache(templateCode);
        // 站内信模板不存在
        if (template == null) {
            throw exception(NOTICE_NOT_FOUND);
        }
        return template;
    }

    /**
     * 校验站内信模版参数是否确实
     *
     * @param template 邮箱模板
     * @param templateParams 参数列表
     */
    @VisibleForTesting
    public void validateTemplateParams(NotifyTemplateDO template, Map<String, Object> templateParams) {
        template.getParams().forEach(key -> {
            Object value = templateParams.get(key);
            if (value == null) {
                throw exception(NOTIFY_SEND_TEMPLATE_PARAM_MISS, key);
            }
        });
    }

    @Override
    public Set<String> getExistingNotifyOrderIds(Long userId, String templateCode, List<String> orderIds) {
        if (CollectionUtils.isEmpty(orderIds)) {
            return Collections.emptySet();
        }

        List<NotifyMessageDO> messages = notifyMessageMapper.selectList(
                new LambdaQueryWrapperX<NotifyMessageDO>()
                        .eq(NotifyMessageDO::getUserId, userId)
                        .eq(NotifyMessageDO::getTemplateCode, templateCode)
        );

        return messages.stream()
                .map(msg -> extractOrderIdFromParams(msg.getTemplateParams()))
                .filter(orderIds::contains)
                .collect(Collectors.toSet());
    }

    private String extractOrderIdFromParams(Map<String, Object> params) {
        return params != null ? (String) params.get("orderId") : null;
    }
}
