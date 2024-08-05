package com.sn.platform.module.maintenance.controller.admin.rotaduty;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.excel.hander.RotaDutyHandler;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.excel.listen.RotaDutyImportListener;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.*;
import com.sn.platform.module.maintenance.convert.rotaduty.RotaDutyConvert;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import com.sn.platform.module.maintenance.dal.mysql.rotaduty.RotaDutyMapper;
import com.sn.platform.module.maintenance.service.rotaduty.RotaDutyService;
import com.sn.platform.module.maintenance.service.rotatype.RotaTypeService;
import com.sn.platform.module.maintenance.utils.CustomCellWriteUtil;
import com.sn.platform.module.maintenance.utils.EasyExcelUtil;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.*;

import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;

@Tag(name = "管理后台 -值班人员 - 值班管理")
@RestController
@RequestMapping("/maintenance/rota-duty")
@Validated
@Slf4j
public class RotaDutyController {

    @Resource
    private RotaDutyService rotaDutyService;

    @Resource
    private AdminUserApi userApi;

    @Resource
    private DeptApi deptApi;

    @Resource
    private RotaDutyMapper rotaDutyMapper;

    @Resource
    private RotaTypeService rotaTypeService;

    @PostMapping("/create")
    @Operation(summary = "创建值班管理")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:create')")
    public CommonResult<Long> createRotaDuty(@Valid @RequestBody RotaDutyCreateReqVO createReqVO) {
        System.out.println(createReqVO);
        return success(rotaDutyService.createRotaDuty(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新值班管理")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:update')")
    public CommonResult<Boolean> updateRotaDuty(@Valid @RequestBody RotaDutyUpdateReqVO updateReqVO) {
        rotaDutyService.updateRotaDuty(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除值班管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:delete')")
    public CommonResult<Boolean> deleteRotaDuty(@RequestParam("id") Long id) {
        rotaDutyService.deleteRotaDuty(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量值班管理")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:delete')")
    public CommonResult<Boolean> deleteBatchRotaDuty(@RequestParam("ids") Set<Long> ids) {
        rotaDutyService.deleteBatchRotaDuty(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得值班管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:query')")
    public CommonResult<RotaDutyRespVO> getRotaDuty(@RequestParam("id") Long id) {
        RotaDutyDO rotaDuty = rotaDutyService.getRotaDuty(id);
        return success(RotaDutyConvert.INSTANCE.convert(rotaDuty));
    }

    @GetMapping("/get-all")
    @Operation(summary = "获得所有值班管理")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:query')")
    public CommonResult<List<RotaDutyRespVO>> getAllRotaDuty() {
        List<RotaDutyDO> list = rotaDutyService.getAllRotaDutyList();
        return success(RotaDutyConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得值班管理列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:query')")
    public CommonResult<List<RotaDutyRespVO>> getRotaDutyList(@RequestParam("ids") Collection<Long> ids) {
        List<RotaDutyDO> list = rotaDutyService.getRotaDutyList(ids);
        return success(RotaDutyConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得值班管理分页")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:query')")
    public CommonResult<PageResult<RotaDutyRespVO>> getRotaDutyPage(@Valid RotaDutyPageReqVO pageVO) {
        return success(rotaDutyService.getRotaDutyPageByRespVO(pageVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出值班管理 Excel")
    @PreAuthorize("@ss.hasPermission('maintenance:rota-duty:export')")
    @OperateLog(type = EXPORT)
    public void exportRotaDutyExcel(@Valid RotaDutyExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<RotaDutyDO> list = rotaDutyService.getRotaDutyList(exportReqVO);
        // 导出 Excel
        List<RotaDutyExcelVO> datas = RotaDutyConvert.INSTANCE.convertList02(list);
        ExcelUtils.write(response, "值班管理.xls", "数据", RotaDutyExcelVO.class, datas);
    }

    @Operation(summary = "下载导入模板")
    @GetMapping("/dropDownTemplate")
    public void downTemplate(HttpServletResponse response) {
        try {
            // 响应字段对应的下拉集合
            Map<Integer, String[]> map = new HashMap<>();
            //文件以流形式返回前端下载
            OutputStream fileOutputStream = null;
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            // 这里URLEncoder.encode可以防止中文乱码，所有通过后端的文件下载都可以如此处理
            String fileName = URLEncoder.encode("值班信息导入模板", "UTF-8");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
            response.flushBuffer();
            fileOutputStream = response.getOutputStream();
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream, RotaDutyImportVO.class)
                    .registerWriteHandler(new RotaDutyHandler(map))
                    .registerWriteHandler(new CustomCellWriteUtil())
                    .registerWriteHandler(EasyExcelUtil.getStyleStrategy()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "值班信息导入模板").build();
            List<RotaDutyImportVO> data = new ArrayList<>();
            excelWriter.write(data, sheet);
            excelWriter.finish();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            log.error("值班信息导入模板出错，原因：{}", e.getMessage());
        }
    }
    @Operation(summary = "值班信息导入")
    @PostMapping("/importExcel")
    public CommonResult<Object> upload(MultipartFile file, HttpServletRequest servletRequest) {
        try {
            if (file == null) {
                throw new RuntimeException("文件是空");
            }
            //创建、更新用户和时间
            RotaDutyDO device = new RotaDutyDO();
            EasyExcel.read(file.getInputStream(),
                    RotaDutyImportVO.class,
                    new RotaDutyImportListener(userApi, deptApi, device, rotaDutyMapper, rotaTypeService)
            ).sheet().doRead();
            return CommonResult.success("值班信息导入成功！");
        } catch (ServiceException e) {
            return error(500, "值班信息导入出错，原因：" + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
