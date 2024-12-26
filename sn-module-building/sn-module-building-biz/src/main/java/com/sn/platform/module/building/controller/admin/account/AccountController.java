package com.sn.platform.module.building.controller.admin.account;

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
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.building.controller.admin.account.vo.*;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.rcategoryconfig.RcategoryConfigMapper;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.util.CustomCellWriteUtil;
import com.sn.platform.module.building.util.EasyExcelUtil;
import com.sn.platform.module.building.util.excel.hander.AccountConfigHandler;
import com.sn.platform.module.building.util.excel.listen.AccountImportListener;
import com.sn.platform.module.building.util.qrcode.QRcodeImageFont;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.infra.api.file.dto.FileCreateReqDTO;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 资产台账管理")
@RestController
@RequestMapping("/building/property/account")
@Validated
@Slf4j
public class AccountController {
    @Resource
    private FileApi fileApi;
    @Resource
    private AccountService accountService;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private RcategoryConfigMapper rcategoryConfigMapper;
    @Value("classpath:PingFangSCRegular.ttf")
    org.springframework.core.io.Resource resourceFile_PingFangSCRegular;

    @Value("classpath:QR.png")
    org.springframework.core.io.Resource QR;

    @PostMapping("/create")
    @Operation(summary = "创建资产台账管理")
    @PreAuthorize("@ss.hasPermission('property:account:create')")
    public CommonResult<Long> createAccount(@Valid @RequestBody AccountSaveReqVO createReqVO) {
        return success(accountService.createAccountData(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新资产台账管理")
    @PreAuthorize("@ss.hasPermission('property:account:update')")
    public CommonResult<Boolean> updateAccount(@Valid @RequestBody AccountSaveReqVO updateReqVO) {
        accountService.updateAccount(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除资产台账管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:account:delete')")
    public CommonResult<Boolean> deleteAccount(@RequestParam("id") Long id) {
        accountService.deleteAccount(id);
        return success(true);
    }

    @DeleteMapping("/delete-all")
    @Operation(summary = "批量删除资产台账管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('property:account:delete')")
    public CommonResult<Boolean> deleteAllAccount(@RequestParam("ids") Set<Long> ids) {
        accountService.deleteBatchAccount(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得资产台账管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:account:query')")
    public CommonResult<AccountRespVO> getAccount(@RequestParam("id") Long id) {
        AccountDO account = accountService.getAccount(id);
        return success(BeanUtils.toBean(account, AccountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得资产台账管理分页")
    @PreAuthorize("@ss.hasPermission('property:account:query')")
    public CommonResult<PageResult<AccountRespVO>> getAccountPage(@Valid AccountPageReqVO pageReqVO) {
        PageResult<AccountDO> pageResult = accountService.getAccountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AccountRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出资产台账管理 Excel")
    @PreAuthorize("@ss.hasPermission('property:account:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAccountExcel(@Valid AccountPageReqVO pageReqVO,
                                   HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AccountExcelRespVO> list = accountService.getAccountList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "资产台账管理.xls", "数据", AccountExcelRespVO.class,
                list);
    }

    @PostMapping("/importExcel")
    @Operation(summary = "导入资产台账管理 Excel")
    public CommonResult<Object> upload(MultipartFile file, HttpServletRequest servletRequest) {
        try {
            if (file == null) {
                throw new RuntimeException("文件是空");
            }
            //创建、更新用户和时间
            AccountDO device = new AccountDO();
            //查询设备编号
            AccountPageReqVO exportReqVO = new AccountPageReqVO();
            List<String> deviceCodeList = accountService.getAccountList(exportReqVO).stream().map(AccountExcelRespVO::getPropertyCode).collect(Collectors.toList());
            EasyExcel.read(file.getInputStream(),
                    AccountTemplateExcelRespVO.class,
                    new AccountImportListener(accountService, deviceCodeList, rcategoryConfigMapper, adminUserApi, deptApi)
            ).sheet().doRead();
            return CommonResult.success("设备导入成功！");
        } catch (ServiceException e) {
            log.error(e.getMessage());
            return error(500, "设备导入出错，原因：" + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/getAccountInfo")
    @Operation(summary = "获得资产台账轨迹详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:account:query')")
    public CommonResult<List<StoreResourceDO>> getAccountInfo(@RequestParam("id") Long id) {
        List<StoreResourceDO> account = accountService.getAccountInfo(id);
        return success(account);
    }

    @GetMapping("/get-device")
    @Operation(summary = "获得资产设备中资产关联的摄像头设备管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('property:event-alarm:query')")
    public CommonResult<List<DeviceRespDTO>> getDeviceInfo(@RequestParam("id") Long id) {
        List<DeviceRespDTO> deviceInfo = accountService.getDeviceInfo(id);
        return success(deviceInfo);
    }

    //获取根据资产id去资产标签
    @Operation(summary = "根据文件名下载图片")
    @Parameters({
            @Parameter(name = "fileName", description = "文件名", required = true),
    })
    @GetMapping(value = "/downloadByFileName")
    public void downloadByFileName(HttpServletRequest request, HttpServletResponse response, String fileName) {
        OutputStream outputStream = null;
        try {
            response.setHeader("content-disposition", "attachement;filename=" + URLEncoder.encode(fileName, "utf-8"));
            response.setContentType("application/octet-stream;charset=UTF-8");
            byte[] bytes = fileApi.getByteByName(fileName).getData();
            outputStream = new BufferedOutputStream(response.getOutputStream());
            outputStream.write(bytes);
            //写图片
            outputStream.flush();
        } catch (Exception e) {
            //log.error("根据文件名下载时异常",e);
        } finally {
            try {
                Objects.requireNonNull(outputStream).close();
            } catch (IOException e) {
                //  log.error("根据文件名下载时异常",e);
            }
        }
    }

    @Operation(summary = "根据设备Id生成二维码")
    @Parameters({
            @Parameter(name = "id", description = "设备Id", required = true, example = "1024,2048"),
    })
    @PostMapping("createQRCodeById")
    public CommonResult<Object> createQRCodeById(String id) {
        try {
            InputStream pngInStream = QR.getInputStream();
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] bytes = IOUtils.toByteArray(pngInStream);
            AccountDO device = accountService.getAccountById(Long.valueOf(id));
            fileApi.deleteByName(device.getId() + ".png");
            BufferedImage imageBuff = QRcodeImageFont.convert(device, bytes, resourceFile_PingFangSCRegular.getInputStream());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ImageIO.write(imageBuff, "png", outputStream);
            InputStream inputStream = new ByteArrayInputStream(outputStream.toByteArray());
            FileCreateReqDTO createReqDTO = new FileCreateReqDTO();
            createReqDTO.setName(device.getId() + ".png");
            createReqDTO.setPath(device.getId() + ".png");
            createReqDTO.setContent(IOUtils.toByteArray(inputStream));
            fileApi.createFilesOrigin(createReqDTO);
            return CommonResult.success("成功！");
        } catch (Exception e) {
            return error(300, e.getMessage());
        }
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
            String fileName = URLEncoder.encode("资产台账导入模板", "UTF-8");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
            response.flushBuffer();
            fileOutputStream = response.getOutputStream();
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream, AccountTemplateExcelRespVO.class)
                    .registerWriteHandler(new AccountConfigHandler(map))
                    .registerWriteHandler(new CustomCellWriteUtil())
                    .registerWriteHandler(EasyExcelUtil.getStyleStrategy()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "资产台账导入模板").build();
            List<AccountTemplateExcelRespVO> data = new ArrayList<>();
            excelWriter.write(data, sheet);
            excelWriter.finish();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            //log.error("设备管理导入模板出错，原因：{}", e.getMessage());
        }
    }

}