package com.sn.platform.module.building.api.meeting;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.building.api.storage.StoreBillDTO;
import com.sn.platform.module.building.dal.mysql.storebill.StoreBillMapper;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class MeetingApiImpl implements MeetingApi {

    @Resource
    private StoreBillMapper storeBillMapper;

    @TenantIgnore
    @PermitAll
    @Override
    public CommonResult<List<StoreBillDTO>> getTodayStorageList() {
        List<StoreBillDTO> storeBillDTOS = storeBillMapper.selectTodayStoreBills();
        return CommonResult.success(storeBillDTOS);
    }
}
