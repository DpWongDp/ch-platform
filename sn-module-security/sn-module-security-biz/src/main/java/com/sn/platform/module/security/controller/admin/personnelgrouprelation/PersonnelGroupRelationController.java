package com.sn.platform.module.security.controller.admin.personnelgrouprelation;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.*;
import com.sn.platform.module.security.convert.personnelgrouprelation.PersonnelGroupRelationConvert;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import com.sn.platform.module.security.service.personnelgrouprelation.PersonnelGroupRelationService;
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
@RequestMapping("/security/personnel-group-relation")
@Validated
public class PersonnelGroupRelationController {

    @Resource
    private PersonnelGroupRelationService personnelGroupRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建人员与人脸组关系")
    @PreAuthorize("@ss.hasPermission('security:personnel-group-relation:create')")
    public CommonResult<String> createPersonnelGroupRelation(@Valid @RequestBody PersonnelGroupRelationCreateReqVO createReqVO) {
        return success(personnelGroupRelationService.createPersonnelGroupRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新人员与人脸组关系")
    @PreAuthorize("@ss.hasPermission('security:personnel-group-relation:update')")
    public CommonResult<Boolean> updatePersonnelGroupRelation(@Valid @RequestBody PersonnelGroupRelationUpdateReqVO updateReqVO) {
        personnelGroupRelationService.updatePersonnelGroupRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除人员与人脸组关系")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:personnel-group-relation:delete')")
    public CommonResult<Boolean> deletePersonnelGroupRelation(@RequestParam("id") String id) {
        personnelGroupRelationService.deletePersonnelGroupRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人员与人脸组关系")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:personnel-group-relation:query')")
    public CommonResult<PersonnelGroupRelationRespVO> getPersonnelGroupRelation(@RequestParam("id") String id) {
        PersonnelGroupRelationDO personnelGroupRelation = personnelGroupRelationService.getPersonnelGroupRelation(id);
        return success(PersonnelGroupRelationConvert.INSTANCE.convert(personnelGroupRelation));
    }

    @GetMapping("/list")
    @Operation(summary = "获得人员与人脸组关系列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:personnel-group-relation:query')")
    public CommonResult<List<PersonnelGroupRelationRespVO>> getPersonnelGroupRelationList(@RequestParam("ids") Collection<String> ids) {
        List<PersonnelGroupRelationDO> list = personnelGroupRelationService.getPersonnelGroupRelationList(ids);
        return success(PersonnelGroupRelationConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人员与人脸组关系分页")
    @PreAuthorize("@ss.hasPermission('security:personnel-group-relation:query')")
    public CommonResult<PageResult<PersonnelGroupRelationRespVO>> getPersonnelGroupRelationPage(@Valid PersonnelGroupRelationPageReqVO pageVO) {
        PageResult<PersonnelGroupRelationDO> pageResult = personnelGroupRelationService.getPersonnelGroupRelationPage(pageVO);
        return success(PersonnelGroupRelationConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人员与人脸组关系 Excel")
    @PreAuthorize("@ss.hasPermission('security:personnel-group-relation:export')")
    @OperateLog(type = EXPORT)
    public void exportPersonnelGroupRelationExcel(@Valid PersonnelGroupRelationExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<PersonnelGroupRelationDO> list = personnelGroupRelationService.getPersonnelGroupRelationList(exportReqVO);
        // 导出 Excel
        List<PersonnelGroupRelationExcelVO> datas = PersonnelGroupRelationConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "人员与人脸组关系.xls", "数据", PersonnelGroupRelationExcelVO.class, datas);
    }

}
