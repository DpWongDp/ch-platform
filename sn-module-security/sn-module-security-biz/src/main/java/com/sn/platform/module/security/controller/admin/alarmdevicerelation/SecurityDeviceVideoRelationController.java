package com.sn.platform.module.security.controller.admin.alarmdevicerelation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationPageVO;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationReqVO;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationRespVO;
import com.sn.platform.module.security.service.alarmdevicerelation.SecurityDeviceVideoRelationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;
import java.util.List;

/**
 * 管理后台 - 设备与摄像头绑定
 */
@Tag(name = "管理后台 - 设备与摄像头绑定")
@RestController
@RequestMapping("/security/device-video-relation")
@Validated
@Slf4j
public class SecurityDeviceVideoRelationController {

    @Resource
    private SecurityDeviceVideoRelationService relationService;

    /**
     * 创建设备与摄像头绑定信息
     *
     * @param relationVO 绑定信息的请求 VO，包含设备区域ID和设备第三方标识
     * @return 操作结果，成功则返回"创建成功"提示信息
     */
    @PostMapping("/create")
    @Operation(summary = "创建设备与摄像头绑定信息")
    @PreAuthorize("@ss.hasPermission('security:device-video-relation:create')")
    public CommonResult<String> createRelation(@Valid @RequestBody SecurityDeviceVideoRelationReqVO relationVO) {
        log.info("接收到创建设备与摄像头绑定信息请求: {}", relationVO);
        boolean result = relationService.createRelation(relationVO);
        return result ? CommonResult.success("创建成功") : CommonResult.success("创建失败");
    }

    /**
     * 更新设备与摄像头绑定信息
     *
     * @param relationVO 绑定信息的请求 VO，必须包含主键 id 以及待更新字段信息
     * @return 操作结果，返回 true 表示更新成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新设备与摄像头绑定信息")
    @PreAuthorize("@ss.hasPermission('security:device-video-relation:update')")
    public CommonResult<Boolean> updateRelation(@Valid @RequestBody SecurityDeviceVideoRelationReqVO relationVO) {
        log.info("接收到更新设备与摄像头绑定信息请求: {}", relationVO);
        boolean result = relationService.updateRelation(relationVO);
        return CommonResult.success(result);
    }

    /**
     * 删除设备与摄像头绑定信息
     *
     * @param id 绑定信息的主键 id
     * @return 操作结果，返回 true 表示删除成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除设备与摄像头绑定信息")
    @Parameter(name = "id", description = "主键id", required = true)
    @PreAuthorize("@ss.hasPermission('security:device-video-relation:delete')")
    public CommonResult<Boolean> deleteRelation(@RequestParam("id") Long id) {
        log.info("接收到删除设备与摄像头绑定信息请求, id: {}", id);
        relationService.deleteRelation(id);
        return CommonResult.success(true);
    }

    /**
     * 获取设备与摄像头绑定信息
     *
     * @param id 绑定信息的主键 id，示例值：1024
     * @return 返回绑定信息的响应 VO
     */
    @GetMapping("/get")
    @Operation(summary = "获取设备与摄像头绑定信息")
    @Parameter(name = "id", description = "主键id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:device-video-relation:query')")
    public CommonResult<SecurityDeviceVideoRelationRespVO> getRelation(@RequestParam("id") Long id) {
        log.info("接收到查询设备与摄像头绑定信息请求, id: {}", id);
        SecurityDeviceVideoRelationRespVO respVO = relationService.getRelationById(id);
        return CommonResult.success(respVO);
    }

    /**
     * 分页获取设备与摄像头绑定信息列表
     *
     * @param pageVO 分页查询参数，继承自 PageParam
     * @return 返回封装分页数据的响应 VO 对象，包括总记录数、当前页码、每页条数以及数据列表
     */
    @PostMapping("/get-page")
    @Operation(summary = "分页获取设备与摄像头绑定信息列表")
    @PreAuthorize("@ss.hasPermission('security:device-video-relation:query')")
    public CommonResult<PageResult<SecurityDeviceVideoRelationRespVO>> getRelationPage(@Valid @RequestBody SecurityDeviceVideoRelationPageVO pageVO) {
        log.info("接收到分页查询设备与摄像头绑定信息请求: {}", pageVO);
        PageResult<SecurityDeviceVideoRelationRespVO> pageResult = relationService.getRelationPage(pageVO);
        return CommonResult.success(pageResult);
    }
}
