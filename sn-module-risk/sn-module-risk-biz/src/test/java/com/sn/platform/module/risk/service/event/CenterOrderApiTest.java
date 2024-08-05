package com.sn.platform.module.risk.service.event;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.RandomUtil;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.web.core.util.WebFrameworkUtils;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.risk.controller.admin.vulnerabilityhandling.vo.VulnerabilityHandlingExportReqVO;
import com.sn.platform.module.risk.convert.vulnerabilityrecord.VulnerabilityRecordConvert;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.dataobject.vulnerabilityhandling.VulnerabilityHandlingDO;
import com.sn.platform.module.risk.event.enums.RecordEventTypeEnum;
import com.sn.platform.module.risk.event.inspectrecord.InspectRecordEvent;
import com.sn.platform.module.risk.event.vulberability.VulnerabilityRecordEvent;
import com.sn.platform.module.risk.service.inspectrecord.InspectRecordService;
import com.sn.platform.module.risk.service.vulnerabilityhandling.VulnerabilityHandlingService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * <h1>事件中心响应测试类</h1>
 * @author laona
 * @since 2023/12/13
 */
@Slf4j
@SpringBootTest
public class CenterOrderApiTest {
    
    @Autowired
    private CenterOrderApi centerOrderApi;
    @Autowired
    private InspectRecordService inspectRecordService;
    @Autowired
    private VulnerabilityHandlingService handlingService;
    @Autowired
    private ApplicationEventPublisher eventPublisher;
    
    @Test
    void test_RPC_calling() {
        LoginUser loginUser = new LoginUser();
        loginUser.setId(1L);
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        loginUser.setTenantId(1L);
        SecurityFrameworkUtils.setLoginUser(loginUser, WebFrameworkUtils.getRequest());
        
        CenterOrderBusinessReqDTO reqDTO = new CenterOrderBusinessReqDTO();
        reqDTO.setBusinessKey(RandomUtil.randomNumbers(6));
        reqDTO.setStatus(RandomUtil.randomInt(1, 99));
        EventTypeEnum[] eventTypeEnums = EventTypeEnum.values();
        reqDTO.setEventType(eventTypeEnums[RandomUtil.randomInt(eventTypeEnums.length)].getValue());
        CommonResult<String> result = centerOrderApi.updateBusiness(reqDTO);
        assertTrue(result.isSuccess());
        assertEquals(result.getCheckedData(), GlobalErrorCodeConstants.SUCCESS.getMsg());
    }
    
    @Test
    void test_rpc_calling_cycle() {
        IntStream.range(1, 10)
                .forEach(size -> test_RPC_calling());
    }
    
    @Test
    void test_eventVulnerabilityHandling() {
        VulnerabilityHandlingExportReqVO reqVO = new VulnerabilityHandlingExportReqVO();
        List<VulnerabilityHandlingDO> list = handlingService.getVulnerabilityHandlingList(reqVO);
        list.stream()
                .filter(r -> RandomUtil.randomBoolean())
                .forEach(r -> {
                    VulnerabilityRecordEvent event = VulnerabilityRecordConvert.INSTANCE.convert(r);
                    // 设置事件类型
                    event.setEventType(RecordEventTypeEnum.UPDATE);
                    eventPublisher.publishEvent(event);
                    log.info("publish: [{}]", JSONObject.toJSON(event));
                });
        
        
    }
    
    
    @Test
    void test_eventInspectRecord() {
        List<InspectRecordDO> list = inspectRecordService.list();
        list.stream()
                .filter(r -> RandomUtil.randomBoolean())
                .forEach(r -> {
                    InspectRecordEvent event = new InspectRecordEvent(r);
                    BeanUtil.copyProperties(r, event);
                    eventPublisher.publishEvent(event);
                    log.info("publish: [{}]", JSONObject.toJSON(event));
                });
        
    }
}
