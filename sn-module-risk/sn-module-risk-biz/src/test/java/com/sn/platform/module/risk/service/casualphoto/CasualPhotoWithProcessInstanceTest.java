package com.sn.platform.module.risk.service.casualphoto;

import cn.hutool.core.map.MapUtil;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.web.core.util.WebFrameworkUtils;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmProcessInstanceApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceRespDTO;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoCreateReqVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.UUID;

import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

/**
 * <h1>随手拍工作流测试类</h1>
 * @author laona
 * @since 2023/10/27
 */
@Slf4j
@Import(BpmInstanceBizApi.class)
@SpringBootTest
public class CasualPhotoWithProcessInstanceTest {

    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;
//    @Resource
//    private CasualPhotoService casualPhotoService;

    @Test
    void test_GetBmpInstance_rpc_success() {
        CommonResult<BpmProcessInstanceRespDTO> result = bpmInstanceBizApi
                .getMyProcessInstance("7139eb4c-7208-11ee-81d0-e2762e458bba");
        assertTrue(result.isSuccess());
        Assertions.assertNotNull(result.getData());
    }

    @Test
    void test_createBmpInstance_rpc_success() {
        LoginUser loginUser = mockLoginUser();
        SecurityFrameworkUtils.setLoginUser(loginUser, WebFrameworkUtils.getRequest());

        BpmProcessInstanceCreateReqDTO instanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        instanceCreateReqDTO.setBusinessKey(UUID.randomUUID().toString());
        instanceCreateReqDTO.setProcessDefinitionKey("proc-002");
        instanceCreateReqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", loginUser.getId())));
        CommonResult<String> processInstance = bpmInstanceBizApi.createProcessInstance(loginUser.getId(), instanceCreateReqDTO);
        assertTrue(processInstance.isSuccess());
    }


    @Test
    void test_createBmpInstance_rpcOther_success() {
        LoginUser loginUser = mockLoginUser();
        SecurityFrameworkUtils.setLoginUser(loginUser, WebFrameworkUtils.getRequest());

        BpmProcessInstanceCreateReqDTO instanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        instanceCreateReqDTO.setBusinessKey(UUID.randomUUID().toString());
        instanceCreateReqDTO.setProcessDefinitionKey("proc-002");
        instanceCreateReqDTO.setVariables(MapUtil.of(TaskVariableEnum.ASSIGNS.getKey(), String.format("[%s]", loginUser.getId())));
        String processInstance = bpmProcessInstanceApi.createProcessInstance(loginUser.getId(), instanceCreateReqDTO);

    }

    @Test
    void test_createCasualPhotoAndCreateProcessInstance() {
        LoginUser loginUser = new LoginUser();
        loginUser.setId(1L);
        when(SecurityFrameworkUtils.getLoginUser())
                .thenReturn(loginUser);

        // 准备参数
        CasualPhotoCreateReqVO reqVO = randomPojo(CasualPhotoCreateReqVO.class);

        // 调用
//        Long casualPhotoId = casualPhotoService.createCasualPhoto(reqVO);
//        // 断言
//        assertNotNull(casualPhotoId);
//        // 校验记录的属性是否正确
//        CasualPhotoDO casualPhoto = casualPhotoService.getCasualPhoto(casualPhotoId);
//        assertPojoEquals(reqVO, casualPhoto);
    }

    private LoginUser mockLoginUser() {
        LoginUser loginUser = new LoginUser();
        loginUser.setId(1L);
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        loginUser.setTenantId(1L);
        return loginUser;
    }
}
