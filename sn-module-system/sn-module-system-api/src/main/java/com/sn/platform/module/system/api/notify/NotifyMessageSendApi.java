package com.sn.platform.module.system.api.notify;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToBatchUserReqDTO;
import com.sn.platform.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import com.sn.platform.module.system.api.notify.dto.SendResultDTO;
import com.sn.platform.module.system.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;

@FeignClient(name = ApiConstants.NAME) // TODO 芋艿：fallbackFactory =
@Tag(name = "RPC 服务 - 站内信发送")
public interface NotifyMessageSendApi {

    String PREFIX = ApiConstants.PREFIX + "/notify/send";

    @PostMapping(PREFIX + "/send-single-admin")
    @Operation(summary = "发送单条站内信给 Admin 用户")
    CommonResult<Long> sendSingleMessageToAdmin(@Valid @RequestBody NotifySendSingleToUserReqDTO reqDTO);

    @PostMapping(PREFIX + "/send-single-member")
    @Operation(summary = "发送单条站内信给 Member 用户")
    CommonResult<Long> sendSingleMessageToMember(@Valid @RequestBody NotifySendSingleToUserReqDTO reqDTO);

    @PostMapping(PREFIX + "/send-batch-admin")
    @Operation(summary = "发送站内信给多个 Admin 用户")
    CommonResult<SendResultDTO> sendSingleMessageToBatchAdmin(@Valid @RequestBody NotifySendSingleToBatchUserReqDTO reqDTO);

    @GetMapping(PREFIX + "/get-exist-notify")
    @Operation(summary = "批量检查是否已存在相同工单的提醒")
    CommonResult<Set<String>> getExistingNotifyOrderIds(@RequestParam(value = "userId") Long userId,
                                                        @RequestParam(value = "templateCode") String templateCode,
                                                        @RequestParam(value = "orderIds") List<String> orderIds);


}
