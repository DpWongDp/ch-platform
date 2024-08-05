package com.sn.platform.module.risk.controller.admin.form;

import cn.hutool.core.date.DateField;
import cn.hutool.core.util.RandomUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.risk.controller.admin.form.vo.*;
import com.sn.platform.module.risk.controller.admin.project.vo.CheckProjectRespVO;
import com.sn.platform.module.risk.convert.form.FormInfoConvert;
import com.sn.platform.module.risk.convert.project.CheckProjectConvert;
import com.sn.platform.module.risk.dal.dataobject.form.FormInfoDO;
import com.sn.platform.module.risk.dal.dataobject.project.CheckProjectDO;
import com.sn.platform.module.risk.service.form.FormInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.IMPORT;

@Tag(name = "管理后台 - 风险检查表管理")
@RestController
@RequestMapping("/risk/form-info")
@Validated
public class FormInfoController {

    @Resource
    private FormInfoService formInfoService;
    @Resource
    private DeviceApi deviceApi;

    @PostMapping("/create")
    @Operation(summary = "创建风险检查表")
    @PreAuthorize("@ss.hasPermission('risk:form-info:create')")
    public CommonResult<Long> createFormInfo(@Valid @RequestBody FormInfoCreateReqVO createReqVO) {
        return success(formInfoService.createFormInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新风险检查表")
    @PreAuthorize("@ss.hasPermission('risk:form-info:update')")
    public CommonResult<Boolean> updateFormInfo(@Valid @RequestBody FormInfoUpdateReqVO updateReqVO) {
        formInfoService.updateFormInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除风险检查表")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('risk:form-info:delete')")
    public CommonResult<Boolean> deleteFormInfo(@RequestParam("id") Long id) {
        formInfoService.deleteFormInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得风险检查表")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('risk:form-info:query')")
    public CommonResult<FormInfoRespVO> getFormInfo(@RequestParam("id") Long id) {
        FormInfoDO formInfo = formInfoService.getFormInfo(id);
        return success(FormInfoConvert.INSTANCE.convert(formInfo));
    }
    
    @GetMapping("/get-all")
    @Operation(summary = "获得所有风险检查表")
    @PreAuthorize("@ss.hasPermission('risk:form-info:query')")
    public CommonResult<List<FormInfoRespVO>> getFormInfo() {
        List<FormInfoDO> list = formInfoService.getFormInfoList(new FormInfoExportReqVO());
        return success(FormInfoConvert.INSTANCE.convertList(list));
    }
    
    @GetMapping("/project/get")
    @Operation(summary = "通过检查表ID获得检查项目")
    @Parameter(name = "formIds", description = "检查表ids列表", required = true, example = "[1, 2, 3]")
    @PreAuthorize("@ss.hasPermission('risk:form-info:query')")
    public CommonResult<List<CheckProjectRespVO>> getFormInfo(@RequestParam("formIds") Collection<Long> formIds) {
        List<CheckProjectDO> list = formInfoService.getProjectsByFormId(formIds);
        return success(CheckProjectConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得风险检查表列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('risk:form-info:query')")
    public CommonResult<List<FormInfoRespVO>> getFormInfoList(@RequestParam("ids") Collection<Long> ids) {
        List<FormInfoDO> list = formInfoService.getFormInfoList(ids);
        return success(FormInfoConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得风险检查表分页")
    @PreAuthorize("@ss.hasPermission('risk:form-info:query')")
    public CommonResult<PageResult<FormInfoRespVO>> getFormInfoPage(@Valid FormInfoPageReqVO pageVO) {
        PageResult<FormInfoDO> pageResult = formInfoService.getFormInfoPage(pageVO);
        return success(FormInfoConvert.INSTANCE.convertPage(pageResult));
    }


    @GetMapping("/get-import-template")
    @Operation(summary = "获得导入检查表模板")
    public void importTemplate(HttpServletResponse response) throws IOException {
        List<FormInfoImportExcelVO> list = Arrays.asList(
                generateImportExcelVO(),
                generateImportExcelVO()
        );
        ExcelUtils.write(response, "检查表模板.xls", "检查表", FormInfoImportExcelVO.class, list);
    }

    private static FormInfoImportExcelVO generateImportExcelVO() {
        return FormInfoImportExcelVO
                .builder()
                .code(RandomUtil.randomString(4))
                .name("检查表名称")
                .type(RandomUtil.randomEle(Arrays.asList(1, 2)))
                .deviceType("设备类型")
                .enabled(RandomUtil.randomInt(0, 1))
                .description("描述。。。。")
                .createTime(RandomUtil.randomDate(new Date(), DateField.DAY_OF_YEAR, -100, 100)
                                      .toLocalDateTime())
                .build();
    }


    @PostMapping("/import")
    @Operation(summary = "导入风险检查表Excel")
    @PreAuthorize("@ss.hasPermission('risk:form-info:import')")
    @OperateLog(type = IMPORT)
    @Parameters({
            @Parameter(name = "file", description = "Excel 文件", required = true),
            @Parameter(name = "updateSupport", description = "是否支持更新，默认为 false", example = "true")
    })
    public CommonResult<FormInfoImportRespVO> importFormInfoExcel(@Valid @RequestParam("file") MultipartFile file,
                                    @RequestParam(value = "updateSupport", required = false, defaultValue = "false") Boolean updateSupport) throws Exception {
        List<FormInfoImportExcelVO> list = ExcelUtils.read(file, FormInfoImportExcelVO.class);
        // 导入 Excel
        return success(formInfoService.importFormInfoList(list, updateSupport));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出风险检查表 Excel")
    @PreAuthorize("@ss.hasPermission('risk:form-info:export')")
    @OperateLog(type = EXPORT)
    public void exportFormInfoExcel(@Valid FormInfoExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<FormInfoDO> list = formInfoService.getFormInfoList(exportReqVO);
        // 导出 Excel
        List<FormInfoExcelVO> datas = FormInfoConvert.INSTANCE.convertList02(list);
        // 将 deviceType 的 ID 转换成 name
        datas.forEach(this::fillDeviceTypeName);
        ExcelUtils.write(response, "风险检查.xls", "数据", FormInfoExcelVO.class, datas);
    }
    
    private void fillDeviceTypeName(FormInfoExcelVO formInfoExcelVO) {
        // 类型(1作业/岗位隐患排查, 2设备隐患排查)
        if (formInfoExcelVO.getType() == 2) {
            CommonResult<ProductSimpleInfoDTO> productInfo
                    = deviceApi.getProductInfo(Long.valueOf(formInfoExcelVO.getDeviceType()));
            ProductSimpleInfoDTO productSimpleInfoDTO = productInfo.getCheckedData();
            formInfoExcelVO.setDeviceType(productSimpleInfoDTO.getProductName());
        }
    }
    
    @GetMapping("/export-select-excel")
    @Operation(summary = "导出选中风险检查表 Excel")
    @PreAuthorize("@ss.hasPermission('risk:form-info:export')")
    @OperateLog(type = EXPORT)
    public void exportFormInfoExcel(@Valid @RequestParam("ids") Collection<Long> ids, HttpServletResponse response) throws IOException {
        List<FormInfoDO> list = formInfoService.getFormInfoList(ids);
        // 导出 Excel
        List<FormInfoExcelVO> datas = FormInfoConvert.INSTANCE.convertList02(list);
        // 将 deviceType 的 ID 转换成 name
        datas.forEach(this::fillDeviceTypeName);
        ExcelUtils.write(response, "风险检查.xls", "数据", FormInfoExcelVO.class, datas);
    }

}
