package com.sn.platform.module.system.api.tenant;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import com.sn.platform.module.system.api.tenant.dto.TenantSimpleRespDTO;
import com.sn.platform.module.system.dal.dataobject.tenant.TenantDO;
import com.sn.platform.module.system.dal.mysql.tenant.TenantMapper;
import com.sn.platform.module.system.enums.tenant.TenantTypeEnum;
import com.sn.platform.module.system.service.tenant.TenantService;
import jakarta.annotation.Resource;
import org.dromara.hutool.core.bean.BeanUtil;
import org.dromara.hutool.core.collection.CollUtil;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class TenantApiImpl implements TenantApi {

    @Resource
    private TenantService tenantService;

    @Resource
    private TenantMapper tenantMapper;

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
    
    @Override
    public CommonResult<List<TenantSimpleRespDTO>> getTenantList() {
        List<TenantDO> tenantList = tenantService.getTenantList();
        if (CollUtil.isEmpty(tenantList)) {
            return success(List.of());
        }
        List<TenantSimpleRespDTO> resultList = new ArrayList<>();
        for (TenantDO tenantDO : tenantList) {
            TenantSimpleRespDTO tenantRespDTO = BeanUtil.copyProperties(tenantDO, TenantSimpleRespDTO.class);
            if (ObjectUtil.isNull(tenantRespDTO) || ObjectUtil.isNull(tenantRespDTO.getId())) {
                continue;
            }
            resultList.add(tenantRespDTO);
        }
        return success(resultList);
    }

    @Override
    public CommonResult<List<TenantSimpleRespDTO>> getParkList(Long id) {
        List<TenantDO> tenantDOList = tenantService.getTenantAndChildrenById(id);
        List<TenantSimpleRespDTO> resultList = tenantDOList.stream()
                .filter(tenant -> TenantTypeEnum.PARK.getValue().equals(tenant.getType()))
                .map(
                        tenant -> new TenantSimpleRespDTO(
                                tenant.getId(),
                                tenant.getName(),
                                tenant.getStatus(),
                                tenant.getType(),
                                tenant.getThirdId()
                        )
                ).collect(Collectors.toList());
        return success(resultList);
    }

    @Override
    public CommonResult<TenantRespDTO> getTenantById(Long id) {
        TenantDO tenantDO = tenantMapper.selectOne(TenantDO::getId, id);
        return success(BeanUtil.toBean(tenantDO,TenantRespDTO.class));
    }
}
