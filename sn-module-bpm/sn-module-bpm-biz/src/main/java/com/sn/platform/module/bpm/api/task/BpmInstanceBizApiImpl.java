package com.sn.platform.module.bpm.api.task;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceRespDTO;
import com.sn.platform.module.bpm.convert.task.BpmProcessInstanceConvert;
import com.sn.platform.module.bpm.service.task.BpmProcessInstanceService;
import jakarta.annotation.Resource;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * 流程实例 RPC 实现类
 * @author laona
 * @since 2023/10/27
 */
@RestController
@Validated
public class BpmInstanceBizApiImpl implements BpmInstanceBizApi {

    @Resource
    private BpmProcessInstanceService instanceService;

    @Override
    public CommonResult<BpmProcessInstanceRespDTO> getMyProcessInstance(String id) {
        ProcessInstance processInstance = instanceService.getProcessInstance(id);
        return success(BpmProcessInstanceConvert.INSTANCE.convert(processInstance));
    }

    @Override
    public CommonResult<String> createProcessInstance(Long userId, BpmProcessInstanceCreateReqDTO instanceCreateReqDTO) {
        return success(instanceService.createProcessInstance(userId, instanceCreateReqDTO));
    }

    @Override
    public CommonResult<Boolean> deleteProcessInstance(String instanceId) {
        return success(instanceService.deleteProcessInstance(instanceId));
    }
}
