package com.sn.platform.module.security.controller.admin.personnel;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.personnel.vo.*;
import com.sn.platform.module.security.convert.personnel.PersonnelConvert;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import com.sn.platform.module.security.service.personnel.PersonnelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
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

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "安全管理 - 人员信息")
@RestController
@RequestMapping("/security/personnel")
@Validated
@Slf4j
public class PersonnelController {

    @Resource
    private PersonnelService personnelService;


    @PostMapping("/create")
    @Operation(summary = "创建人员信息")
    @PreAuthorize("@ss.hasPermission('security:personnel:create')")
    public CommonResult<String> createPersonnel(@Valid @RequestBody PersonnelCreateReqVO createReqVO) throws Exception {
        return success(personnelService.createPersonnel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新人员信息")
    @PreAuthorize("@ss.hasPermission('security:personnel:update')")
    public CommonResult<Boolean> updatePersonnel(@Valid @RequestBody PersonnelUpdateReqVO updateReqVO) throws Exception {
        personnelService.updatePersonnel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除人员信息")
    @Parameters({
        @Parameter(name = "id", description = "id", required = true),
        @Parameter(name = "groupId", description = "组id", required = true)
    })
    @PreAuthorize("@ss.hasPermission('security:personnel:delete')")
    public CommonResult<Boolean> deletePersonnel(@RequestParam("id") String id, @RequestParam("groupId") String groupId) throws Exception {
        personnelService.deletePersonnel(id, groupId);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人员信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:personnel:query')")
    public CommonResult<PersonnelRespVO> getPersonnel(@RequestParam("id") String id) {
        PersonnelDO personnel = personnelService.getPersonnel(id);
        return success(PersonnelConvert.INSTANCE.convert(personnel));
    }

    @GetMapping("/list")
    @Operation(summary = "获得人员信息列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:personnel:query')")
    public CommonResult<List<PersonnelRespVO>> getPersonnelList(@RequestParam("ids") Collection<String> ids) {
        List<PersonnelDO> list = personnelService.getPersonnelList(ids);
        return success(PersonnelConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人员信息分页")
    @PreAuthorize("@ss.hasPermission('security:personnel:query')")
    public CommonResult<PageResult<PersonnelRespVO>> getPersonnelPage(@Valid PersonnelPageReqVO pageVO) {
        PageResult<PersonnelDO> pageResult = personnelService.getPersonnelPage(pageVO);
        return success(PersonnelConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人员信息 Excel")
    @PreAuthorize("@ss.hasPermission('security:personnel:export')")
    @OperateLog(type = EXPORT)
    public void exportPersonnelExcel(@Valid PersonnelExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<PersonnelDO> list = personnelService.getPersonnelList(exportReqVO);
        // 导出 Excel
        List<PersonnelExcelVO> datas = PersonnelConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "人员信息.xls", "数据", PersonnelExcelVO.class, datas);
    }

    @Operation(summary =  "分页查询所有人员信息")
    @GetMapping(value ="/find-page-list")
    @Parameters({
            @Parameter(name = "name", description ="姓名"),
            @Parameter(name = "gender", description ="性别"),
            @Parameter(name = "certificateNumber", description ="证件号码"),
            @Parameter(name = "groupId", description ="组id")
    })
    public CommonResult<PageResult<PersonnelDO>> findList(@Ignore PersonnelPageReqVO personnel, PageParam pageModel) {
        try {
            PageResult<PersonnelDO>  personnelDOPageResult =  personnelService.findListPage(personnel,pageModel);
            return CommonResult.success(personnelDOPageResult);
        } catch (Exception e) {
            log.error("分页查询异常",e);
            return CommonResult.error( 500,e.getMessage());
        }

    }

}
