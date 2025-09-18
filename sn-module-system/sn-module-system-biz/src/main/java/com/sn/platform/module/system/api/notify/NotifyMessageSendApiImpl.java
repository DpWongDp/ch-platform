package com.sn.platform.module.system.api.notify;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToBatchUserReqDTO;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import com.sn.platform.module.system.api.notify.dto.SendResultDTO;
import com.sn.platform.module.system.service.notify.NotifySendService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class NotifyMessageSendApiImpl implements NotifyMessageSendApi {

    @Resource
    private NotifySendService notifySendService;

    @Override
    public CommonResult<Long> sendSingleMessageToAdmin(NotifySendSingleToUserReqDTO reqDTO) {
        return success(notifySendService.sendSingleNotifyToAdmin(reqDTO.getUserId(),
                reqDTO.getTemplateCode(), reqDTO.getTemplateParams()));
    }
    
    @Override
    public CommonResult<SendResultDTO> sendSingleMessageToBatchAdmin(NotifySendSingleToBatchUserReqDTO reqDTO) {
        return success(notifySendService.sendBatchNotifyToAdmin(
                reqDTO.getUserIds(), reqDTO.getTemplateCode(), reqDTO.getTemplateParams()));
    }
    
    @Override
    public CommonResult<Long> sendSingleMessageToMember(NotifySendSingleToUserReqDTO reqDTO) {
        return success(notifySendService.sendSingleNotifyToMember(reqDTO.getUserId(),
                reqDTO.getTemplateCode(), reqDTO.getTemplateParams()));
    }

    @Override
    public CommonResult<Set<String>> getExistingNotifyOrderIds(Long userId, String templateCode, List<String> orderIds) {
        return CommonResult.success(notifySendService.getExistingNotifyOrderIds(userId, templateCode, orderIds));
    }
}
