package com.sn.platform.module.security.api.visitrecord;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.security.service.visitrecord.VisitorVisitReportService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 访客记录报表api实现类
 * @date 2025/1/7
 */
@RestController
@Validated
public class VisitRecordReportApiImpl implements VisitRecordReportApi {

    @Resource
    private VisitorVisitReportService visitorVisitReportService;

    @Override
    @TenantIgnore
    public CommonResult<Long> countRecord(String passAddress) {
        return success(visitorVisitReportService.countRecord(passAddress));
    }
}
