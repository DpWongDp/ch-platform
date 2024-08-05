package com.sn.platform.module.emergency.api.emergency;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.emergency.api.emergency.dto.DrillLogsRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyInfoRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyMiddleInfoRespDTO;
import com.sn.platform.module.emergency.service.drilllogs.DrillLogsService;
import com.sn.platform.module.emergency.service.proposal.ProposalService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class EmergencyApiImpl implements EmergencyApi {
    @Resource
    private ProposalService proposalService;
    @Resource
    private DrillLogsService drillLogsService;

    @Override
    public CommonResult<List<EmergencyInfoRespDTO>> getEmergencyInfo() {
        return CommonResult.success(proposalService.getEmergencyInfo());
    }

    @Override
    public CommonResult<EmergencyMiddleInfoRespDTO> getEmergencyMiddleInfo() {
        return CommonResult.success(drillLogsService.getEmergencyMiddleInfo());
    }

    @Override
    public CommonResult<DrillLogsRespDTO> getEmergencyById(Long id) {
        return CommonResult.success(drillLogsService.getDrillLogsDTO(id));
    }
}
