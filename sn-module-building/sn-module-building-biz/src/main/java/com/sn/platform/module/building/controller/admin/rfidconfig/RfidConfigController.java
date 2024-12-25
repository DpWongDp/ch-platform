package com.sn.platform.module.building.controller.admin.rfidconfig;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.sn.platform.framework.apilog.core.annotation.ApiAccessLog;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigRespVO;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.service.rfidconfig.RfidConfigService;
import com.sn.platform.module.building.util.CustomCellWriteUtil;
import com.sn.platform.module.building.util.EasyExcelUtil;
import com.sn.platform.module.building.util.excel.hander.RcategoryConfigHandler;
import com.sn.platform.module.building.util.excel.listen.RfidImportListener;
import com.sn.platform.module.building.util.excel.vo.RfidConfigImportVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - RFID信息管理")
@RestController
@RequestMapping("/property/rfid-config")
@Validated
public class RfidConfigController {

    @Resource
    private RfidConfigService rfidConfigService;
    @Resource
    private SpaceApi spaceApi;
    @PostMapping("/create")
    @Operation(summary = "创建RFID信息管理")
    @PreAuthorize("@ss.hasPermission('property:rfid-config:create')")
    public CommonResult<Long> createRfidConfig(@Valid @RequestBody RfidConfigSaveReqVO createReqVO) {
        return success(rfidConfigService.createRfidConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新RFID信息管理")
    @PreAuthorize("@ss.hasPermission('property:rfid-config:update')")
    public CommonResult<Boolean> updateRfidConfig(@Valid @RequestBody RfidConfigSaveReqVO updateReqVO) {
        rfidConfigService.updateRfidConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除RFID信息管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:rfid-config:delete')")
    public CommonResult<Boolean> deleteRfidConfig(@RequestParam("id") Long id) {
        rfidConfigService.deleteRfidConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得RFID信息管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:rfid-config:query')")
    public CommonResult<RfidConfigRespVO> getRfidConfig(@RequestParam("id") Long id) {
        RfidConfigDO rfidConfig = rfidConfigService.getRfidConfig(id);
        return success(BeanUtils.toBean(rfidConfig, RfidConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得RFID信息管理分页")
    @PreAuthorize("@ss.hasPermission('property:rfid-config:query')")
    public CommonResult<PageResult<RfidConfigRespVO>> getRfidConfigPage(@Valid RfidConfigPageReqVO pageReqVO) {
        PageResult<RfidConfigDO> pageResult = rfidConfigService.getRfidConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RfidConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出RFID信息管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:rfid-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRfidConfigExcel(@Valid RfidConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RfidConfigDO> list = rfidConfigService.getRfidConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "RFID信息管理.xls", "数据", RfidConfigRespVO.class,
                        BeanUtils.toBean(list, RfidConfigRespVO.class));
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
            String fileName = URLEncoder.encode("RFID信息管理导入模板", "UTF-8");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
            response.flushBuffer();
            fileOutputStream = response.getOutputStream();
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream, RfidConfigImportVO.class)
                    .registerWriteHandler(new RcategoryConfigHandler(map))
                    .registerWriteHandler(new CustomCellWriteUtil())
                    .registerWriteHandler(EasyExcelUtil.getStyleStrategy()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "RFID信息导入模板").build();
            List<RfidConfigImportVO> data = new ArrayList<>();
            excelWriter.write(data, sheet);
            excelWriter.finish();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            //log.error("设备管理导入模板出错，原因：{}", e.getMessage());
        }
    }
    @Operation(summary = "数据导入")
    @PostMapping("/importExcel")
    public CommonResult<Object> upload(MultipartFile file, HttpServletRequest servletRequest) {
        try {
            if (file == null) {
                throw new RuntimeException("文件是空");
            }
            //创建、更新用户和时间
            RcategoryConfigDO device = new RcategoryConfigDO();
            RfidConfigDO rfidConfigDO=new RfidConfigDO();
            List<String> rfidConfigCodeList = rfidConfigService.getRfidConfigList(rfidConfigDO).stream().map(RfidConfigDO::getRfidCode).collect(Collectors.toList());
            //查询设备编号
//            DeviceExportReqVO exportReqVO = new DeviceExportReqVO();
//            List<String> deviceCodeList = deviceService.getDeviceList(exportReqVO).stream().map(DeviceDO::getDeviceCode).collect(Collectors.toList());
            EasyExcel.read(file.getInputStream(),
                    RfidConfigImportVO.class,
                    new RfidImportListener(rfidConfigService,spaceApi,rfidConfigCodeList)
            ).sheet().doRead();
            return CommonResult.success("数据导入成功！");
        } catch (ServiceException e) {
            return error(500, "数据导入出错，原因：" + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}