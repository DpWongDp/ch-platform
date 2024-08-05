package com.sn.platform.module.risk.service.notify;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import com.sn.platform.module.risk.dal.dataobject.inspectplan.InspectPlanDO;
import com.sn.platform.module.risk.service.casualphoto.CasualPhotoService;
import com.sn.platform.module.risk.service.inspectplan.InspectPlanService;
import com.sn.platform.module.system.api.notify.NotifyMessageSendApi;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToBatchUserReqDTO;
import com.sn.platform.module.system.enums.notify.NotifyRiskTemplateCodeEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.groovy.util.Maps;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.CASUAL_PHOTO_NOT_EXISTS;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_PLAN_NOT_EXISTS;

/**
 * @author laona
 * @since 2024-05-13
 */
@Slf4j
@Component
public class NotifyMessageServiceImpl implements NotifyMessageService {
    
    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;
    @Resource
    @Lazy
    private InspectPlanService planService;
    @Resource
    @Lazy
    private CasualPhotoService casualPhotoService;
    
    @Override
    public void sendInspectRecordMessage(Long planId, String inspectName) {
        try {
            // 发送站内信给相关人员
            InspectPlanDO planDO = planService.getInspectPlan(planId);
            if (ObjectUtil.isNull(planDO)) {
                throw exception(INSPECT_PLAN_NOT_EXISTS);
            }
            Set<Long> userIds = new HashSet<>();
            if (ObjectUtil.isNotNull(planDO.getLeaderId())) {
                userIds.add(planDO.getLeaderId());
            }
            if (StringUtils.isNotBlank(planDO.getInspectorId())) {
                String[] split = planDO.getInspectorId().split(",");
                Arrays.stream(split).filter(StrUtil::isNotBlank).map(Long::valueOf).forEach(userIds::add);
            }
            NotifySendSingleToBatchUserReqDTO sendSingleToBatchUserReqDTO = new NotifySendSingleToBatchUserReqDTO();
            sendSingleToBatchUserReqDTO.setUserIds(new ArrayList<>(userIds));
            sendSingleToBatchUserReqDTO.setTemplateCode(NotifyRiskTemplateCodeEnum.template_inspect_record.getId());
            sendSingleToBatchUserReqDTO.setTemplateParams(Maps.of("name", inspectName));
            notifyMessageSendApi.sendSingleMessageToBatchAdmin(sendSingleToBatchUserReqDTO);
        } catch (Exception e) {
            log.error("安全检查计划({})，安全检查记录名称({})发送站内信失败: [{}]", planId, inspectName, e.getLocalizedMessage(), e);
        }
    }
    
    @Override
    public void sendCasualPhotoMessage(Long id, String casualPhotoName) {
        try {
            // 发送站内信给相关人员
            CasualPhotoDO casualPhotoDO = casualPhotoService.getCasualPhoto(id);
            if (ObjectUtil.isNull(casualPhotoDO)) {
                throw exception(CASUAL_PHOTO_NOT_EXISTS);
            }
            NotifySendSingleToBatchUserReqDTO sendSingleToBatchUserReqDTO = new NotifySendSingleToBatchUserReqDTO();
            sendSingleToBatchUserReqDTO.setUserIds(Collections.singletonList(casualPhotoDO.getReformId()));
            sendSingleToBatchUserReqDTO.setTemplateCode(NotifyRiskTemplateCodeEnum.template_casual_photo.getId());
            sendSingleToBatchUserReqDTO.setTemplateParams(Maps.of("name", casualPhotoName));
            notifyMessageSendApi.sendSingleMessageToBatchAdmin(sendSingleToBatchUserReqDTO);
        } catch (Exception e) {
            log.error("安全随手拍({})，发送站内信失败: [{}]", casualPhotoName, e.getLocalizedMessage(), e);
        }
    }
}
