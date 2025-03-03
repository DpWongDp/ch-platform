package com.sn.platform.module.energy.service.metering;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.energy.controller.admin.devicelevel.vo.DeviceLevelRespVO;
import com.sn.platform.module.energy.controller.admin.metering.vo.DeviceReportHistoryReqVO;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
@SpringBootTest
class MeteringServiceImplTest {

    @Autowired
    private MeteringService meteringService;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        Long tenantId = 1873561897519247362L;
        Long userId = 1873561899075334146L;
        TenantContextHolder.setTenantId(tenantId);
        SecurityFrameworkUtils.setLoginUserNoRequest(new LoginUser().setId(userId));
    }

    @Test
    void meteringDeviceReportHistory() {
        assertNotNull(meteringService);
        String params = mockParams();
        DeviceReportHistoryReqVO reqVO = BeanUtil.toBean(params, DeviceReportHistoryReqVO.class);
        assertNotNull(reqVO);
        PageResult<DeviceLevelRespVO> pageResult = meteringService.meteringDeviceReportHistory(reqVO);
        assertNotNull(pageResult);
        assertEquals(pageResult.getTotal(), pageResult.getList().size());
    }

    @NotNull
    private static String mockParams() {
        return """
                {
                  "type": 1,
                  "name": "",
                  "dateType": "year",
                  "deviceIds": [
                    "1876112999313797121"
                  ],
                  "startTime": "2021-01-01 00:00:00",
                  "endTime": "2025-12-31 23:59:59",
                  "pageSize": 10000,
                  "pageNo": 1
                }
                """;
    }
}