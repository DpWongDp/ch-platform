package com.sn.platform.module.security.controller.admin.faceinfo;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.*;
import com.sn.platform.module.security.convert.faceinfo.FaceInfoConvert;
import com.sn.platform.module.security.dal.dataobject.faceinfo.FaceInfoDO;
import com.sn.platform.module.security.service.faceinfo.FaceInfoService;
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

@Tag(name = "安全管理 - 人脸信息")
@RestController
@RequestMapping("/security/face-info")
@Validated
public class FaceInfoController {

    @Resource
    private FaceInfoService faceInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建人脸信息")
    @PreAuthorize("@ss.hasPermission('security:face-info:create')")
    public CommonResult<String> createFaceInfo(@Valid @RequestBody FaceInfoCreateReqVO createReqVO) {
        return success(faceInfoService.createFaceInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新人脸信息")
    @PreAuthorize("@ss.hasPermission('security:face-info:update')")
    public CommonResult<Boolean> updateFaceInfo(@Valid @RequestBody FaceInfoUpdateReqVO updateReqVO) {
        faceInfoService.updateFaceInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除人脸信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('security:face-info:delete')")
    public CommonResult<Boolean> deleteFaceInfo(@RequestParam("id") String id) {
        faceInfoService.deleteFaceInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得人脸信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('security:face-info:query')")
    public CommonResult<FaceInfoRespVO> getFaceInfo(@RequestParam("id") String id) {
        FaceInfoDO faceInfo = faceInfoService.getFaceInfo(id);
        return success(FaceInfoConvert.INSTANCE.convert(faceInfo));
    }

    @GetMapping("/list")
    @Operation(summary = "获得人脸信息列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('security:face-info:query')")
    public CommonResult<List<FaceInfoRespVO>> getFaceInfoList(@RequestParam("ids") Collection<String> ids) {
        List<FaceInfoDO> list = faceInfoService.getFaceInfoList(ids);
        return success(FaceInfoConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得人脸信息分页")
    @PreAuthorize("@ss.hasPermission('security:face-info:query')")
    public CommonResult<PageResult<FaceInfoRespVO>> getFaceInfoPage(@Valid FaceInfoPageReqVO pageVO) {
        PageResult<FaceInfoDO> pageResult = faceInfoService.getFaceInfoPage(pageVO);
        return success(FaceInfoConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出人脸信息 Excel")
    @PreAuthorize("@ss.hasPermission('security:face-info:export')")
    @OperateLog(type = EXPORT)
    public void exportFaceInfoExcel(@Valid FaceInfoExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<FaceInfoDO> list = faceInfoService.getFaceInfoList(exportReqVO);
        // 导出 Excel
        List<FaceInfoExcelVO> datas = FaceInfoConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "人脸信息.xls", "数据", FaceInfoExcelVO.class, datas);
    }

}
