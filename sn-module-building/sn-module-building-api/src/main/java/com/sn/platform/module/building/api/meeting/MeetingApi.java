package com.sn.platform.module.building.api.meeting;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.building.api.storage.StoreBillDTO;
import com.sn.platform.module.building.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;


/**
 * @author ZHH
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 安全管理")
public interface MeetingApi {

    String PREFIX = ApiConstants.PREFIX + "/storage";

    /**
     * 今日出入库资产统计
     * @return 结果
     */
    @PostMapping(PREFIX + "/getTodayStorageList")
    @Operation(summary = "维修任务量统计(忽略租户)")
    CommonResult<List<StoreBillDTO>> getTodayStorageList();
}
