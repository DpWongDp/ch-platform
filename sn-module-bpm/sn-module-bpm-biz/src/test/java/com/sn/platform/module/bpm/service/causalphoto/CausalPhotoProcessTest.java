package com.sn.platform.module.bpm.service.causalphoto;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.controller.admin.task.vo.instance.BpmProcessInstanceCreateReqVO;
import com.sn.platform.module.bpm.service.definition.BpmFormService;
import com.sn.platform.module.bpm.service.definition.BpmProcessDefinitionService;
import com.sn.platform.module.bpm.service.task.BpmActivityService;
import com.sn.platform.module.bpm.service.task.BpmProcessInstanceService;
import com.sn.platform.module.bpm.service.task.BpmTaskService;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.repository.ProcessDefinition;
import org.flowable.engine.runtime.ProcessInstance;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * <h1>随手拍工作流测试类</h1>
 * @author laona
 * @since 2023/10/31
 */
@Slf4j
@SpringBootTest
public class CausalPhotoProcessTest {

    @Autowired
    BpmProcessInstanceService instanceService;
    @Autowired
    BpmActivityService activityService;
    @Autowired
    BpmTaskService taskService;
    @Autowired
    BpmFormService formService;
    @Autowired
    BpmProcessDefinitionService definitionService;
    @Resource
    private RuntimeService runtimeService;


    @Test
    void context() {

    }

    @Test
    void updateProc_byHttpClient_success() {
        // 已经创建的 ProcessInstance 对象
        final String procInstanceId = "f3464c58-77cf-11ee-a705-e0be037beb4e";
        ProcessInstance processInstance = instanceService.getProcessInstance(procInstanceId);

    }


    // http 方法创建工作流实例
    @Test
    void startProc_byHttpClient_success() {
        final Long userId = 124L;
        final String processDefinitionKey = "proc-002";

        ProcessDefinition processDefinition = definitionService.getActiveProcessDefinition(processDefinitionKey);

        BpmProcessInstanceCreateReqVO createReqVO = new BpmProcessInstanceCreateReqVO();
        createReqVO.setProcessDefinitionId(processDefinition.getId());

        HttpRequest request = HttpUtil.createPost("http://192.168.1.86:48080/admin-api/bpm/process-instance/create");
        request.body(JSONObject.toJSONString(createReqVO));
        request.header("Authorization", "Bearer test1");
        request.header("Tenant-Id", String.valueOf(1));
        HttpResponse response = request.execute();

        assertEquals(response.getStatus(), HttpStatus.HTTP_OK);
        System.out.println("post admin-api/bpm/process-instance/create result: " + JSONObject.toJSON(response));
        String body = response.body();
        System.out.println("response body: " + body);

        assertNotNull(BeanUtil.toBean(JSONUtil.parseObj(body), CommonResult.class).getData());
    }

    // FIXME: 内部方法创建工作流实例
    @Test
    void startProc_byInnerCall() {
        final Long userId = 124L;
        final String processDefinitionKey = "proc-002";

        ProcessDefinition processDefinition = definitionService.getActiveProcessDefinition(processDefinitionKey);

        BpmProcessInstanceCreateReqVO createReqVO = new BpmProcessInstanceCreateReqVO();
        createReqVO.setProcessDefinitionId(processDefinition.getId());
        HashMap<String, Object> variables = new HashMap<>();
        variables.put("startUserId", userId);
        createReqVO.setVariables(variables);

        String instanceId = instanceService.createProcessInstance(userId, createReqVO);
        ProcessInstance processInstance = instanceService.getProcessInstance(instanceId);

        assertNotNull(processInstance);

    }

    // FIXME: 编码实现工作流启动
    @Test
    void startProc_byCode() {
        final Long userId = 124L;
        final String processDefinitionKey = "proc-002";

        ProcessDefinition processDefinition = definitionService.getActiveProcessDefinition(processDefinitionKey);

        BpmProcessInstanceCreateReqDTO instanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
        instanceCreateReqDTO.setBusinessKey("mock_business_key");
        instanceCreateReqDTO.setProcessDefinitionKey(processDefinition.getKey());

        Map<String, Object> variables = new HashMap<>();
        variables.put("startUserId", userId);
        instanceCreateReqDTO.setVariables(variables);

        runtimeService.startProcessInstanceById(processDefinition.getId());

        String instanceId = instanceService.createProcessInstance(userId, instanceCreateReqDTO);
        ProcessInstance processInstance = instanceService.getProcessInstance(instanceId);

        assertNotNull(processInstance);
    }
}
