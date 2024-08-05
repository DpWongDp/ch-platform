package com.sn.platform.module.security.controller.admin.facelist;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeployVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.*;
import com.sn.platform.module.security.convert.facelist.FacelistConvert;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import com.sn.platform.module.security.dal.dataobject.facelist.FacelistDO;
import com.sn.platform.module.security.service.deploydevicerelation.DeployDeviceRelationService;
import com.sn.platform.module.security.service.facelist.FacelistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import com.github.xiaoymin.knife4j.annotations.Ignore;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "安全管理 - 人脸列")
@RestController
@RequestMapping("/security/facelist")
@Validated
@Slf4j
public class FacelistController {

    @Resource
    private FacelistService facelistService;

    @Resource
    private DeployDeviceRelationService deployDeviceRelService;

    @PostMapping("/create")
    @Operation(summary = "创建人脸列")
    @PreAuthorize("@ss.hasPermission('security:facelist:create')")
    public CommonResult<String> createFacelist(@Valid @RequestBody FacelistCreateReqVO createReqVO) {
        return success(facelistService.createFacelist(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新人脸列")
    @PreAuthorize("@ss.hasPermission('security:facelist:update')")
    public CommonResult<Boolean> updateFacelist(@Valid @RequestBody FacelistUpdateReqVO updateReqVO) {
        facelistService.updateFacelist(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除人脸列")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:facelist:delete')")
    public CommonResult<Boolean> deleteFacelist(@RequestParam("id") String id) {
        facelistService.deleteFacelist(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人脸列")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:facelist:query')")
    public CommonResult<FacelistRespVO> getFacelist(@RequestParam("id") String id) {
        FacelistDO facelist = facelistService.getFacelist(id);
        return success(FacelistConvert.INSTANCE.convert(facelist));
    }

    @GetMapping("/list")
    @Operation(summary = "获得人脸列列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:facelist:query')")
    public CommonResult<List<FacelistRespVO>> getFacelistList(@RequestParam("ids") Collection<String> ids) {
        List<FacelistDO> list = facelistService.getFacelistList(ids);
        return success(FacelistConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人脸列分页")
    @PreAuthorize("@ss.hasPermission('security:facelist:query')")
    public CommonResult<PageResult<FacelistRespVO>> getFacelistPage(@Valid FacelistPageReqVO pageVO) {
        PageResult<FacelistDO> pageResult = facelistService.getFacelistPage(pageVO);
        return success(FacelistConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人脸列 Excel")
    @PreAuthorize("@ss.hasPermission('security:facelist:export')")
    @OperateLog(type = EXPORT)
    public void exportFacelistExcel(@Valid FacelistExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<FacelistDO> list = facelistService.getFacelistList(exportReqVO);
        // 导出 Excel
        List<FacelistExcelVO> datas = FacelistConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "人脸列.xls", "数据", FacelistExcelVO.class, datas);
    }

    /**
     * 新增人脸组布控
     *
     * @param faceGroupDeploy
     * @param request
     * @return
     */
    @Operation(summary =  "新增人脸组布控")
    @PostMapping("/insertFaceList")
    @Parameters({
            @Parameter(name = "name", description = "布控名称"),
            @Parameter(name = "taskType", description = "任务类型"),
            @Parameter(name = "groupType", description = "黑/白名单组"),
            @Parameter(name = "groupId", description = "黑/白名单组id"),
            @Parameter(name = "deployPeriod", description = "布控时段"),
            @Parameter(name = "similarity", description = "相似度"),
            @Parameter(name = "alarmLevel", description = "告警级别"),
            @Parameter(name = "alarmType", description = "告警类型"),
    })
    public CommonResult<String> insertFaceList(@RequestBody @Ignore FaceGroupDeployVO faceGroupDeploy, HttpServletRequest request) {
        try {
            String result = facelistService.insertFaceList(faceGroupDeploy);
            return CommonResult.success(result);
        } catch (Exception e) {
            log.error("新增人脸组布控异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }
    /**
     * 删除人脸组布控
     *
     * @param id
     * @return
     */
    @Operation(summary =  "删除人脸组布控")
    @DeleteMapping("/deleteFaceList")
    @Parameters({
            @Parameter(name = "id", description ="id", required = true)
    })
    public CommonResult<Boolean> deleteFaceList(String id) {
        try {
            Boolean b = facelistService.deleteFaceList(id);
            if (b) {
                return CommonResult.success(b);
            }
            return CommonResult.error( 500,"删除人脸组布控失败");
        } catch (Exception e) {
            log.error("删除人脸组布控异常", e);
            return CommonResult.error( 500,e.getMessage());
        }
    }



    @Operation(summary =  "新增人脸组布控与设备关系")
    @PostMapping("/insertDeployDeviceRelation")
    public CommonResult<String> insertDeployDeviceRelation(@RequestBody DeployDeviceRelationDO deviceRelation) {
        try {
            deployDeviceRelService.insertDeployDeviceRel(deviceRelation);
            return CommonResult.success("新增人脸组布控与设备关系成功");
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return CommonResult.error( 500,"新增人脸组布控与设备关系异常");
        }
    }


    @Operation(summary =  "删除人脸组布控与设备关系")
    @DeleteMapping("/deleteDeployDeviceRelation")
    public CommonResult<String> deleteDeployDeviceRelation(@RequestBody DeployDeviceRelationDO deviceRelation) {
        try {
            deployDeviceRelService.deleteDeployDeviceRel(deviceRelation);
            return CommonResult.success("删除人脸组布控与设备关系成功");
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return CommonResult.error( 500,"删除人脸组布控与设备关系异常");
        }
    }

    @Operation(summary ="查询人脸组布控分页")
    @PostMapping("/sync-deploy-page")
    public CommonResult<PageResult<FacelistRespVO>> syncDeployPage(@RequestBody FaceGroupDeployPage faceGroupDeploy) throws Exception {
        try {
            PageResult<FacelistRespVO> deployPage = deployDeviceRelService.syncDeployPage(faceGroupDeploy);
            return CommonResult.success(deployPage);
        } catch (Exception e) {
            log.error("分页查询异常",e);
            return CommonResult.error( 500,e.getMessage());
        }
    }

}
