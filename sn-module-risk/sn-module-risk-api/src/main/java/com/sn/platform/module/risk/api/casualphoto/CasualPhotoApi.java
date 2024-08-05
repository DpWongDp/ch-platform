package com.sn.platform.module.risk.api.casualphoto;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoCntReqDTO;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoCntRespDTO;
import com.sn.platform.module.risk.api.casualphoto.dto.CasualPhotoRespDTO;
import com.sn.platform.module.risk.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <h1>随手拍 API 服务接口</h1>
 * @author laona
 * @since 2023/10/27
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 随手拍")
public interface CasualPhotoApi {

    String PREFIX = ApiConstants.PREFIX + "/casual-photo";
    
    /**
     * 通过时间获取安全随手拍
     * @param reqDTO 请求参数 DTO
     * @return 安全随手拍 {@linkplain  CasualPhotoCntReqDTO 安全随手拍响应 DTO}
     */
    @PostMapping(PREFIX + "/cnt")
    @Operation(summary = "获取安全随手拍统计")
    CommonResult<CasualPhotoCntRespDTO> countCasualPhoto(@RequestBody CasualPhotoCntReqDTO reqDTO);
    
    /**
     * 通过随手拍 ID 获取数据
     * @param id 随手拍 ID
     * @return 数据
     */
    @GetMapping(PREFIX + "/{id}/_query")
    @Operation(summary = "获取安全随手拍统计")
    CommonResult<CasualPhotoRespDTO> getCasualPhoto(@PathVariable("id") Long id);
}
