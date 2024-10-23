package com.sn.platform.module.system.api.tenant;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.system.dal.dataobject.tenant.TenantDO;
import com.sn.platform.module.system.service.tenant.TenantService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class TenantApiImpl implements TenantApi {

    @Resource
    private TenantService tenantService;

    @Override
    public CommonResult<List<Long>> getTenantIdList() {
        return success(tenantService.getTenantIdList());
    }

    @Override
    public CommonResult<Boolean> validTenant(Long id) {
        tenantService.validTenant(id);
        return success(true);
    }

    @Override
    public CommonResult<List<Long>> getTenantAndChildrenIdList(Long id) {
        List<TenantDO> tenantTreeById = tenantService.getTenantAndChildrenById(id);
        List<Long> idList = tenantTreeById.stream()
                .map(TenantDO::getId)
                .collect(Collectors.toList());
        return success(idList);
    }

}
