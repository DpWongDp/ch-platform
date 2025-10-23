package com.sn.platform.module.building.controller.admin.rcategoryconfig;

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
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.*;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.mysql.typeconfig.TypeConfigMapper;
import com.sn.platform.module.building.service.rcategoryconfig.RcategoryConfigService;
import com.sn.platform.module.building.util.CustomCellWriteUtil;
import com.sn.platform.module.building.util.EasyExcelUtil;
import com.sn.platform.module.building.util.excel.hander.RcategoryConfigHandler;
import com.sn.platform.module.building.util.excel.listen.RcategoryImportListener;
import com.sn.platform.module.building.util.excel.vo.RcategoryConfigImportVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产品类管理")
@RestController
@RequestMapping("/building/property/rcategory-config")
@Validated
public class RcategoryConfigController {

    @Resource
    private RcategoryConfigService rcategoryConfigService;
    @Resource
    private TypeConfigMapper typeConfigMapper;

    @PostMapping("/create")
    @Operation(summary = "创建资产品类管理")
    public CommonResult<Long> createRcategoryConfig(@Valid @RequestBody RcategoryConfigSaveReqVO createReqVO) {
        return success(rcategoryConfigService.createRcategoryConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产品类管理")
    public CommonResult<Boolean> updateRcategoryConfig(@Valid @RequestBody RcategoryConfigSaveReqVO updateReqVO) {
        rcategoryConfigService.updateRcategoryConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产品类管理")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteRcategoryConfig(@RequestParam("id") Long id) {
        rcategoryConfigService.deleteRcategoryConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产品类管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<RcategoryConfigRespVO> getRcategoryConfig(@RequestParam("id") Long id) {
        RcategoryConfigDO rcategoryConfig = rcategoryConfigService.getRcategoryConfig(id);
        return success(BeanUtils.toBean(rcategoryConfig, RcategoryConfigRespVO.class));
    }

    @GetMapping("/list/no-paging")
    @Operation(summary = "获得全部资产品类管理列表")
    public CommonResult<List<RcategoryConfigRespVO>> getAllRcategoryConfigList(@Valid RcategoryConfigPageReqVO pageReqVO) {
        List<RcategoryConfigDO> result = rcategoryConfigService.getAllRcategoryConfigList(pageReqVO);
        return success(BeanUtils.toBean(result, RcategoryConfigRespVO.class));
    }

    @GetMapping("/list/no-depreciation")
    @Operation(summary = "获得全部资产品类管理列表(除折旧方案外)")
    public CommonResult<List<RcategoryConfigRespVO>> getAllRcategoryConfigWithDepreciationList(@Valid RcategoryConfigPageReqVO pageReqVO) {
        List<RcategoryConfigDO> result = rcategoryConfigService.getAllRcategoryConfigWithDepreciationList(pageReqVO);
        return success(BeanUtils.toBean(result, RcategoryConfigRespVO.class));
    }
    @GetMapping("/list/no-related")
    @Operation(summary = "获得全部资产品类管理列表(未关联折旧方案)")
    public CommonResult<List<RcategoryConfigRespVO>> getAllRcategoryConfigNoRelatedList(@Valid RcategoryConfigPageReqVO pageReqVO) {
        List<RcategoryConfigDO> result = rcategoryConfigService.getAllRcategoryConfigNoRelatedList(pageReqVO);
        return success(BeanUtils.toBean(result, RcategoryConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产品类管理分页")
    public CommonResult<PageResult<RcategoryConfigRespVO>> getRcategoryConfigPage(@Valid RcategoryConfigPageReqVO pageReqVO) {
        PageResult<RcategoryConfigDO> pageResult = rcategoryConfigService.getRcategoryConfigPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RcategoryConfigRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产品类管理 Excel")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRcategoryConfigExcel(@Valid RcategoryConfigPageReqVO pageReqVO,
                                           HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RcategoryConfigDO> list = rcategoryConfigService.getRcategoryConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "资产品类管理.xls", "数据", RcategoryConfigRespVO.class,
                BeanUtils.toBean(list, RcategoryConfigRespVO.class));
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新资产品类管理状态")
    public CommonResult<Boolean> updateRcategoryConfigStatus(@Valid @RequestBody RcategoryConfigSaveReqVO updateReqVO) {
        rcategoryConfigService.updateRcategoryConfigStatus(updateReqVO);
        return success(true);
    }

    @GetMapping("/real-time-page")
    @Operation(summary = "获得实时入库管理分页")
    public CommonResult<PageResult<RcategoryConfigRealTimeRespVO>> getRcategoryRealTimeConfigPage(@Valid RcategoryConfigPageReqVO pageReqVO) {
        PageResult<RcategoryConfigRealTimeRespVO> pageResult = rcategoryConfigService.getRcategoryRealTimeConfigPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/real-time-get")
    @Operation(summary = "获得实时入库管理详情")
    public CommonResult<RcategoryConfigRealTimeRespVO> getRcategoryRealTimeConfigInfo(@RequestParam("id") Long id) {
        RcategoryConfigRealTimeRespVO pageResult = rcategoryConfigService.getRcategoryReadTimeConfig(id);
        return success(pageResult);
    }

    @GetMapping("/real-time-export-excel")
    @Operation(summary = "获得实时入库管理导出")
    @ApiAccessLog(operateType = EXPORT)
    public void exportRcategoryRealTimeConfigPage(@Valid RcategoryConfigPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RcategoryConfigRealTimeRespVO> list = Optional.ofNullable(rcategoryConfigService.getRcategoryRealTimeConfigPage(pageReqVO))
                .map(PageResult::getList)
                .orElse(List.of());
        // 导出 Excel
        ExcelUtils.write(response, "实时入库管理.xls", "数据", RcategoryConfigExcelRespVO.class,
                BeanUtils.toBean(list, RcategoryConfigExcelRespVO.class));
    }

    @Operation(summary = "下载导入模板")
    @GetMapping("/dropDownTemplate")
    public void downTemplate(HttpServletResponse response) {
        try {
            // 响应字段对应的下拉集合
            Map<Integer, String[]> map = new HashMap<>();
            //文件以流形式返回前端下载
            OutputStream fileOutputStream;
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            // 这里URLEncoder.encode可以防止中文乱码，所有通过后端的文件下载都可以如此处理
            String fileName = URLEncoder.encode("资产品类管理导入模板", StandardCharsets.UTF_8);
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
            response.flushBuffer();
            fileOutputStream = response.getOutputStream();
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream, RcategoryConfigImportVO.class)
                    .registerWriteHandler(new RcategoryConfigHandler(map))
                    .registerWriteHandler(new CustomCellWriteUtil())
                    .registerWriteHandler(EasyExcelUtil.getStyleStrategy()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "资产品类管理导入模板").build();
            List<RcategoryConfigImportVO> data = new ArrayList<>();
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
    public CommonResult<Object> upload(MultipartFile file) {
        try {
            if (file == null) {
                throw new RuntimeException("文件是空");
            }
            //创建、更新用户和时间
            RcategoryConfigPageReqVO pageReqVO = new RcategoryConfigPageReqVO();
            List<String> deviceCodeList = rcategoryConfigService.getRcategoryConfigList(pageReqVO).stream()
                    .map(RcategoryConfigDO::getRcategoryCode)
                    .toList();
            EasyExcel.read(file.getInputStream(),
                    RcategoryConfigImportVO.class,
                    new RcategoryImportListener(rcategoryConfigService, typeConfigMapper, deviceCodeList)
            ).sheet().doRead();
            return CommonResult.success("数据导入成功！");
        } catch (ServiceException e) {
            return error(500, "数据导入出错，原因：" + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}