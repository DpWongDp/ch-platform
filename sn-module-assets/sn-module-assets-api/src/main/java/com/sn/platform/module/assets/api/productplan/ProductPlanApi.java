package com.sn.platform.module.assets.api.productplan;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.productplan.dto.ProductPlanReqDTO;
import com.sn.platform.module.assets.api.productplan.dto.ProductPlanRespDTO;
import com.sn.platform.module.assets.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * @author lidongming
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 生产计划")
public interface ProductPlanApi {

    String PREFIX = ApiConstants.PREFIX + "/product/plan";

    @PostMapping(PREFIX + "/getList")
    @Operation(summary = "获得生产计划列表")
    CommonResult<List<ProductPlanRespDTO>> getList(@RequestBody ProductPlanReqDTO reqVO);
}
