package com.sn.platform.module.assets.api.space;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.space.dto.SpaceDeviceReqDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDeviceRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpacePageReqDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.assets.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author lidongming
 */
@FeignClient(name = ApiConstants.NAME)
@Tag(name = "RPC 服务 - 空间")
public interface SpaceApi {

    String PREFIX = ApiConstants.PREFIX + "/space";

    @GetMapping(PREFIX + "/tree")
    @Operation(summary = "获得空间树")
    @Parameter(name = "id", description = "空间id", example = "1024")
    CommonResult<List<SpaceRespDTO>> getTree(@RequestParam("id") String id);

    @GetMapping(PREFIX + "/tree-device")
    @Operation(summary = "获得空间设备树")
    @Parameter(name = "id", description = "空间id", example = "1024")
    CommonResult<List<SpaceDeviceRespDTO>> getDeviceTree(@Valid SpaceDeviceReqDTO deviceReqDTO);

    @PostMapping(PREFIX + "/tree-page")
    @Operation(summary = "根据父id查询子类(分页)")
    @Parameter(name = "id", description = "空间id", example = "1024")
    CommonResult<PageResult<SpaceRespDTO>> getTreePage(@RequestBody SpacePageReqDTO spacePageReqDTO);

    @GetMapping(PREFIX + "/getSpaceById")
    @Operation(summary = "获得空间详细信息")
    @Parameter(name = "id", description = "空间id", example = "1024")
    CommonResult<SpaceRespDTO> getSpaceById(@RequestParam("id") String id);

    @GetMapping(PREFIX + "/getSpaceByCode")
    @Operation(summary = "获得空间详细信息")
    @Parameter(name = "id", description = "空间Code", example = "1024")
    CommonResult<SpaceRespDTO> getSpaceByCode(@RequestParam("code") String code);

    @GetMapping(PREFIX + "/_query")
    @Operation(summary = "获得子集空间设备信息")
    @Parameter(name = "parentId", description = "父级空间id")
    CommonResult<List<SpaceRespDTO>> getSpacesByParentId(@RequestParam("parentId") Long parentId);

    @GetMapping(PREFIX + "/getSpaceByCode/ignoreTenant")
    @Operation(summary = "获得空间详细信息(忽略租户)")
    @Parameter(name = "id", description = "空间Code", example = "1024")
    CommonResult<SpaceRespDTO> getSpaceByCodeIgnoreTenant(@RequestParam("code") String code);
}
