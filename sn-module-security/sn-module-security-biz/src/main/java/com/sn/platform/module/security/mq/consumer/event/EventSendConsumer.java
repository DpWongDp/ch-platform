package com.sn.platform.module.security.mq.consumer.event;

import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.security.mq.message.event.EventSendMessage;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.function.Consumer;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 针对 {@link EventSendConsumer} 的消费者
 */
@Component
@Slf4j
public class EventSendConsumer implements Consumer<EventSendMessage> {

    @Value("${alarm.user}")
    private Integer userId ;
    @Resource
    private CenterOrderApi centerOrderApi;

    @Override
    public void accept(EventSendMessage message) {
        log.info("[accept][消息内容({})]", message);
        CenterOrderBusinessReqDTO updateReqDTO = new CenterOrderBusinessReqDTO().setStatus(message.getStatus()).setEventType(message.getEventType()).setBusinessKey(message.getBusinessKey()).setDeviceCode(message.getDeviceCode()).setDeviceId(message.getDeviceId());
        LoginUser loginUser = new LoginUser();
        loginUser.setId(Long.valueOf(userId));
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        loginUser.setTenantId(Long.valueOf(userId));
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        CommonResult<String> update = centerOrderApi.updateBusiness(updateReqDTO);
        if (update.isError() || StringUtils.isBlank(update.getData())) {
            throw exception("更新事件状态失败！");
        }
        log.error("[修改事件中心状态][消息内容({})]", message);
    }

}
