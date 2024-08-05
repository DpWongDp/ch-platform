package com.sn.platform.module.security.controller.admin.deploydevicerelation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.*;
import com.sn.platform.module.security.convert.deploydevicerelation.DeployDeviceRelationConvert;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import com.sn.platform.module.security.service.deploydevicerelation.DeployDeviceRelationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "安全管理 - 人员与人脸组关系")
@RestController
@RequestMapping("/security/deploy-device-relation")
@Validated
public class DeployDeviceRelationController {

    @Resource
    private DeployDeviceRelationService deployDeviceRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建人员与人脸组关系")
    @PreAuthorize("@ss.hasPermission('security:deploy-device-relation:create')")
    public CommonResult<String> createDeployDeviceRelation(@Valid @RequestBody DeployDeviceRelationCreateReqVO createReqVO) {
        return success(deployDeviceRelationService.createDeployDeviceRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新人员与人脸组关系")
    @PreAuthorize("@ss.hasPermission('security:deploy-device-relation:update')")
    public CommonResult<Boolean> updateDeployDeviceRelation(@Valid @RequestBody DeployDeviceRelationUpdateReqVO updateReqVO) {
        deployDeviceRelationService.updateDeployDeviceRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除人员与人脸组关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:deploy-device-relation:delete')")
    public CommonResult<Boolean> deleteDeployDeviceRelation(@RequestParam("id") String id) {
        deployDeviceRelationService.deleteDeployDeviceRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人员与人脸组关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:deploy-device-relation:query')")
    public CommonResult<DeployDeviceRelationRespVO> getDeployDeviceRelation(@RequestParam("id") String id) {
        DeployDeviceRelationDO deployDeviceRelation = deployDeviceRelationService.getDeployDeviceRelation(id);
        return success(DeployDeviceRelationConvert.INSTANCE.convert(deployDeviceRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得人员与人脸组关系列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:deploy-device-relation:query')")
    public CommonResult<List<DeployDeviceRelationRespVO>> getDeployDeviceRelationList(@RequestParam("ids") Collection<String> ids) {
        List<DeployDeviceRelationDO> list = deployDeviceRelationService.getDeployDeviceRelationList(ids);
        return success(DeployDeviceRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人员与人脸组关系分页")
    @PreAuthorize("@ss.hasPermission('security:deploy-device-relation:query')")
    public CommonResult<PageResult<DeployDeviceRelationRespVO>> getDeployDeviceRelationPage(@Valid DeployDeviceRelationPageReqVO pageVO) {
        PageResult<DeployDeviceRelationDO> pageResult = deployDeviceRelationService.getDeployDeviceRelationPage(pageVO);
        return success(DeployDeviceRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人员与人脸组关系 Excel")
    @PreAuthorize("@ss.hasPermission('security:deploy-device-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportDeployDeviceRelationExcel(@Valid DeployDeviceRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeployDeviceRelationDO> list = deployDeviceRelationService.getDeployDeviceRelationList(exportReqVO);
        // 导出 Excel
        List<DeployDeviceRelationExcelVO> datas = DeployDeviceRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "人员与人脸组关系.xls", "数据", DeployDeviceRelationExcelVO.class, datas);
    }

}
