package com.sn.platform.module.cockpit.service.cockpit;

import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.cockpit.controller.admin.cockpit.vo.*;
import com.sn.platform.module.risk.api.casualphoto.CasualPhotoApi;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoCntReqDTO;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoCntRespDTO;
import com.sn.platform.module.risk.api.inspectrecord.InspectRecordApi;
import com.sn.platform.module.risk.api.inspectrecord.dto.InspectRecordQuestionRateReqDTO;
import com.sn.platform.module.risk.api.inspectrecord.dto.InspectRecordQuestionRateRespDTO;
import com.sn.platform.module.risk.api.inspectrecord.dto.InspectRecordTaskReqDTO;
import com.sn.platform.module.risk.api.inspectrecord.dto.InspectRecordTaskRespDTO;
import com.sn.platform.module.risk.api.vulnerabilityhandling.VulnerabilityHandlingApi;
import com.sn.platform.module.risk.api.vulnerabilityhandling.dto.VulnerabilityHandlingCntReqDTO;
import com.sn.platform.module.risk.api.vulnerabilityhandling.dto.VulnerabilityHandlingCntRespDTO;
import com.sn.platform.module.risk.api.vulnerabilityrecord.VulnerabilityRecordApi;
import com.sn.platform.module.risk.api.vulnerabilityrecord.dto.VulnerabilityRecordOutOfDateRespDTO;
import com.sn.platform.module.risk.api.vulnerabilityrecord.dto.VulnerabilityRecordReqDTO;
import com.sn.platform.module.risk.api.vulnerabilityrecord.dto.VulnerabilityRecordRespDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;

/**
 * <h1>驾驶舱 - 生产安全事件统计实现类</h1>
 * @author laona
 * @since 2023/12/5
 */
@Slf4j
@Service
@Validated
public class CockpitRiskServiceImpl implements CockpitRiskService {
    
    @Resource
    private InspectRecordApi inspectRecordApi;
    @Resource
    private VulnerabilityHandlingApi handlingApi;
    @Resource
    private CasualPhotoApi casualPhotoApi;
    @Resource
    private VulnerabilityRecordApi recordApi;
    
    @Override
    public InspectRecordTaskRespVO countInspectTaskByTime(LocalDateTime[] today) {
        InspectRecordTaskReqDTO reqDTO = new InspectRecordTaskReqDTO();
        reqDTO.setCreateTime(today);
        CommonResult<InspectRecordTaskRespDTO> commonResult = inspectRecordApi.countInspectRecord(reqDTO);
        InspectRecordTaskRespVO result = InspectRecordTaskRespVO.defaultInspectRecordTaskRespVO();
        if (commonResult.isError()) {
            log.error("RPC 远程调用失败: [/rpc-api/risk/inspect-record] - [{}] - [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            return result;
        }
        BeanUtils.copyProperties(commonResult.getData(), result);
        return result;
    }
    
    @Override
    public VulnerabilityHandlingRespVO countVulnerabilityHandlingByTime(LocalDateTime[] today) {
        VulnerabilityHandlingCntReqDTO reqDTO = new VulnerabilityHandlingCntReqDTO();
        reqDTO.setCreateTime(today);
        CommonResult<VulnerabilityHandlingCntRespDTO> commonResult = handlingApi.countVulnerabilityHanding(reqDTO);
        VulnerabilityHandlingRespVO result = VulnerabilityHandlingRespVO.defaultVulnerabilityHandlingRespVO();
        if (commonResult.isError()) {
            log.error("RPC 远程调用失败: [/rpc-api/risk/vulnerability-handling] - [{}] - [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            return result;
        }
        BeanUtils.copyProperties(commonResult.getData(), result);
        return result;
    }
    
    @Override
    public InspectRecordQuestionRateRespVO countInspectQuestionRateByTime(LocalDateTime[] today) {
        InspectRecordQuestionRateReqDTO reqDTO = new InspectRecordQuestionRateReqDTO();
        reqDTO.setCreateTime(today);
        CommonResult<InspectRecordQuestionRateRespDTO> commonResult = inspectRecordApi.countRecordQuestionRate(reqDTO);
        InspectRecordQuestionRateRespVO result = InspectRecordQuestionRateRespVO.defaultInspectRecordQuestionRateRespVO();
        if (commonResult.isError()) {
            log.error("RPC 远程调用失败: [/rpc-api/risk/inspect-record] - [{}] - [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            return result;
        }
        BeanUtils.copyProperties(commonResult.getData(), result);
        return result;
    }
    
    @Override
    public CasualPhotoRespVO countCasualPhotoByTime(LocalDateTime[] today) {
        CasualPhotoCntReqDTO reqDTO = new CasualPhotoCntReqDTO();
        reqDTO.setCreateTime(today);
        CommonResult<CasualPhotoCntRespDTO> commonResult = casualPhotoApi.countCasualPhoto(reqDTO);
        CasualPhotoRespVO result = CasualPhotoRespVO.defaultCasualPhotoRespVO();
        if (commonResult.isError()) {
            log.error("RPC 远程调用失败: [/rpc-api/risk/casual-photo] - [{}] - [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            return result;
        }
        BeanUtils.copyProperties(commonResult.getData(), result);
        return result;
    }
    
    @Override
    public VulnerabilityRecordOutOfDateRespVO countVulnerabilityReformOutOfDate() {
        CommonResult<VulnerabilityRecordOutOfDateRespDTO> commonResult = recordApi.countInspectRecordOutOfDate();
        VulnerabilityRecordOutOfDateRespVO result = VulnerabilityRecordOutOfDateRespVO.defaultVulnerabilityRecordOutOfDateRespVO();
        if (commonResult.isError()) {
            log.error("RPC 远程调用失败: [/rpc-api/risk/casual-photo] - [{}]", commonResult.getMsg());
            return result;
        }
        BeanUtils.copyProperties(commonResult.getData(), result);
        return result;
    }
    
    @Override
    public VulnerabilityRecordRespVO countVulnerabilityExecuteStateByTime(LocalDateTime[] today) {
        VulnerabilityRecordReqDTO reqDTO = new VulnerabilityRecordReqDTO();
        reqDTO.setCreateTime(today);
        VulnerabilityRecordRespVO result = VulnerabilityRecordRespVO.defaultVulnerabilityRecordRespVO();
        CommonResult<VulnerabilityRecordRespDTO> commonResult = recordApi.countInspectRecord(reqDTO);
        if (commonResult.isError()) {
            log.error("RPC 远程调用失败: [/rpc-api/risk/inspect-record] - [{}] - [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            return result;
        }
        BeanUtils.copyProperties(commonResult.getData(), result);
        return result;
    }
    
}
