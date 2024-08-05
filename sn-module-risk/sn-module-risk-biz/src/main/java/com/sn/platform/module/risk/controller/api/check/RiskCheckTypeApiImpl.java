package com.sn.platform.module.risk.controller.api.check;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.check.RiskCheckTypeApi;
import com.sn.platform.module.risk.api.check.dto.CheckTypeRespDTO;
import com.sn.platform.module.risk.convert.check.CheckTypeConvert;
import com.sn.platform.module.risk.dal.dataobject.check.CheckTypeDO;
import com.sn.platform.module.risk.service.check.CheckTypeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author LLD
 * @date 2024/4/23
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
@Slf4j
public class RiskCheckTypeApiImpl implements RiskCheckTypeApi {

    @Resource
    private CheckTypeService checkTypeService;

    @Override
    public CommonResult<CheckTypeRespDTO> getCheckType(Long id) {
        CheckTypeDO checkType = checkTypeService.getCheckType(id);
        return success(CheckTypeConvert.INSTANCE.convertDto(checkType));
    }
}
