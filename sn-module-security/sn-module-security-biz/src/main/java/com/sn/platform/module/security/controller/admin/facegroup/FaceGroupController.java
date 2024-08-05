package com.sn.platform.module.security.controller.admin.facegroup;

import com.github.xiaoymin.knife4j.annotations.Ignore;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.facegroup.vo.*;
import com.sn.platform.module.security.convert.facegroup.FaceGroupConvert;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import com.sn.platform.module.security.service.facegroup.FaceGroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "安全管理 - 人脸组管理")
@RestController
@RequestMapping("/security/face-group")
@Validated
@Slf4j
public class FaceGroupController {

    @Resource
    private FaceGroupService faceGroupService;

    @PostMapping("/create")
    @Operation(summary = "创建人脸组管理")
    @PreAuthorize("@ss.hasPermission('security:face-group:create')")
    public CommonResult<String> createFaceGroup(@Valid @RequestBody FaceGroupCreateReqVO createReqVO) {
        return success(faceGroupService.createFaceGroup(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新人脸组管理")
    @PreAuthorize("@ss.hasPermission('security:face-group:update')")
    public CommonResult<Boolean> updateFaceGroup(@Valid @RequestBody FaceGroupUpdateReqVO updateReqVO) {
        faceGroupService.updateFaceGroup(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除人脸组管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:face-group:delete')")
    public CommonResult<Boolean> deleteFaceGroup(@RequestParam("id") String id) {
        faceGroupService.deleteFaceGroup(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人脸组管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:face-group:query')")
    public CommonResult<FaceGroupRespVO> getFaceGroup(@RequestParam("id") String id) {
        FaceGroupDO faceGroup = faceGroupService.getFaceGroup(id);
        return success(FaceGroupConvert.INSTANCE.convert(faceGroup));
    }

    @GetMapping("/list")
    @Operation(summary = "获得人脸组管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:face-group:query')")
    public CommonResult<List<FaceGroupRespVO>> getFaceGroupList(@RequestParam("ids") Collection<String> ids) {
        List<FaceGroupDO> list = faceGroupService.getFaceGroupList(ids);
        return success(FaceGroupConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人脸组管理分页")
    @PreAuthorize("@ss.hasPermission('security:face-group:query')")
    public CommonResult<PageResult<FaceGroupRespVO>> getFaceGroupPage(@Valid FaceGroupPageReqVO pageVO) {
        PageResult<FaceGroupDO> pageResult = faceGroupService.getFaceGroupPage(pageVO);
        return success(FaceGroupConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/group-list")
    @Operation(summary = "获得人脸组管理列表")
    @PreAuthorize("@ss.hasPermission('security:face-group:query')")
    public CommonResult<List<FaceGroupRespVO>> getFaceGroupListQuery(FaceGroupExportReqVO exportReqVO) {
        List<FaceGroupDO> list = faceGroupService.getFaceGroupList(exportReqVO);
        return success(FaceGroupConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人脸组管理 Excel")
    @PreAuthorize("@ss.hasPermission('security:face-group:export')")
    @OperateLog(type = EXPORT)
    public void exportFaceGroupExcel(@Valid FaceGroupExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<FaceGroupDO> list = faceGroupService.getFaceGroupList(exportReqVO);
        // 导出 Excel
        List<FaceGroupExcelVO> datas = FaceGroupConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "人脸组管理.xls", "数据", FaceGroupExcelVO.class, datas);
    }


    @Operation(summary = "添加人员到人脸组")
    @PostMapping("/addPersonnelToGroup")
    @Parameters({
            @Parameter(name = "personnelIds", description = "人员id,多个id用逗号隔开", required = true),
            @Parameter(name = "groupId", description = "人脸组id", required = true),
    })
    public CommonResult<Boolean> addPersonnelToGroup(String personnelIds, String groupId) {
        try {
            faceGroupService.addPersonnelToGroup(personnelIds, groupId);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("添加人员到人脸组异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @Operation(summary = "将人员从人脸组中移除")
    @DeleteMapping("/deletePersonnelFromGroup")
    @Parameters({
            @Parameter(name = "personnelIds", description = "人员id,多个id用逗号隔开", required = true),
            @Parameter(name = "groupId", description = "人脸组id", required = true),
    })
    public CommonResult<Boolean> deletePersonnelFromGroup(String personnelIds, String groupId){

        try {
            faceGroupService.deletePersonnelFromGroup(personnelIds, groupId);
            return CommonResult.success(true);
        } catch (Exception e) {
            log.error("将人员从人脸组中移除异常",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }


    @Operation(summary = "查询人脸组里的人员信息")
    @GetMapping("/findAllPersonInGroup")
    @Parameters({
            @Parameter(name = "groupId", description = "人脸组id", required = true),
            @Parameter(name = "pageNum", description = "当前页数"),
            @Parameter(name = "pageSize", description = "每页显示条数")
    })
    public CommonResult<PageResult> findAllPersonInGroup(@Ignore PersonnelGroupRelationDO relation, @Ignore PageParam pageModel) {
        try {
            PageResult allPersonInGroup = faceGroupService.findAllPersonInGroup(relation, pageModel);
            return CommonResult.success(allPersonInGroup);
        } catch (Exception e) {
            log.error("查询人脸组人员信息异常", e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

}
