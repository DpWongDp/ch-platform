package com.sn.platform.module.building.api.account;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.building.api.meeting.AccountApi;
import com.sn.platform.module.building.api.meeting.dto.AccountRespDTO;
import com.sn.platform.module.building.api.meeting.dto.RcategoryConfigDTO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.service.account.AccountService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RestController;

@RestController // 提供 RESTful API 接口，给 Feign 调用

public class AccountApiImpl implements AccountApi {

    @Resource
    private AccountService accountService;

    @Override
    public CommonResult<AccountRespDTO> getDetailsByDeviceCode(String deviceCode) {
        AccountDO accountDO = accountService.getAccountByPropertyCode(deviceCode);
        AccountRespDTO dto = BeanUtil.toBean(accountDO, AccountRespDTO.class);
        if (ObjectUtil.isNotNull(accountDO) && ObjectUtil.isNotNull(accountDO.getRcategoryConfigDO())){
            RcategoryConfigDO rcategoryConfigDO = accountDO.getRcategoryConfigDO();
            dto.setRcategoryConfigDTO(BeanUtil.toBean(rcategoryConfigDO, RcategoryConfigDTO.class));
        }
        return CommonResult.success(dto);
    }
}
