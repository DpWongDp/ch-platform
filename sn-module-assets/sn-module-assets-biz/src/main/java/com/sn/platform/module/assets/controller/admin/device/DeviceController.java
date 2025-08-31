package com.sn.platform.module.assets.controller.admin.device;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.excel.core.util.ExcelUtils;
import com.sn.platform.framework.operatelog.core.annotations.OperateLog;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceControlRespMessageDTO;
import com.sn.platform.module.assets.api.hk.HkBaseApi;
import com.sn.platform.module.assets.api.hk.vo.CameraV2DTO;
import com.sn.platform.module.assets.api.hk.vo.DeviceReqVO;
import com.sn.platform.module.assets.controller.admin.device.excel.hander.DeviceHandler;
import com.sn.platform.module.assets.controller.admin.device.excel.listen.DeviceImportListener;
import com.sn.platform.module.assets.controller.admin.device.vo.*;
import com.sn.platform.module.assets.convert.device.DeviceConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.product.ProductService;
import com.sn.platform.module.assets.service.space.SpaceService;
import com.sn.platform.module.assets.util.CustomCellWriteUtil;
import com.sn.platform.module.assets.util.EasyExcelUtil;
import com.sn.platform.module.assets.util.message.MqttMessageGatewayUtil;
import com.sn.platform.module.assets.util.qrcode.QRcodeImageFont;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.infra.api.file.dto.FileCreateReqDTO;
import com.sn.platform.module.infra.api.websocket.WebSocketSenderApi;
import com.sn.platform.module.infra.enums.websocket.MessageTypeEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.pojo.CommonResult.error;
import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.operatelog.core.enums.OperateTypeEnum.EXPORT;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.*;

@Tag(name = "管理后台 - 设备信息")
@RestController
@RequestMapping("/assets/device")
@Validated
@Slf4j
public class DeviceController {

    @Resource
    private DeviceService deviceService;
    @Resource
    private DeviceMapper deviceMapper;
    @Resource
    private ProductService productService;
    @Resource
    private SpaceService spaceService;
    @Resource
    private FileApi fileApi;
    @Resource
    private HkBaseApi hkBaseApi;
    @Resource
    private MqttMessageGatewayUtil messageGatewayUtil;
    @Resource
    private WebSocketSenderApi webSocketSenderApi;

    @Value("classpath:PingFangSCRegular.ttf")
    org.springframework.core.io.Resource resourceFile_PingFangSCRegular;

    @Value("classpath:QR.png")
    org.springframework.core.io.Resource QR;

    @PostMapping("/create")
    @Operation(summary = "创建设备信息")
    @PreAuthorize("@ss.hasPermission('assets:device:create')")
    public CommonResult<Long> createDevice(@Valid @RequestBody DeviceCreateReqVO createReqVO) throws Exception {
        return success(deviceService.createDevice(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新设备信息")
    @PreAuthorize("@ss.hasPermission('assets:device:update')")
    public CommonResult<Boolean> updateDevice(@Valid @RequestBody DeviceUpdateReqVO updateReqVO) throws Exception {
        deviceService.updateDevice(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除设备信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device:delete')")
    public CommonResult<Boolean> deleteDevice(@RequestParam("id") String id) {
        deviceService.deleteDevice(id);
        return success(true);
    }

    @DeleteMapping("/delete-batch")
    @Operation(summary = "批量设备信息")
    @Parameter(name = "ids", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('assets:device:delete')")
    public CommonResult<Boolean> deleteBatchDevice(@RequestParam("ids") Set<String> ids) {
        deviceService.deleteBatchDevice(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得设备信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    @TenantIgnore
    public CommonResult<DeviceRespVO> getDevice(@RequestParam("id") String id) {
        DeviceDO device = deviceService.getDeviceById(id);
        return success(DeviceConvert.INSTANCE.convert(device));
    }
    
    @GetMapping("/list-by-space")
    @Operation(summary = "通过位置获得设备信息列表")
    @Parameter(name = "spaceId", description = "空间id", required = true, example = "2048")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<List<DeviceRespVO>> getDeviceListBySpace(Long spaceId) {
        List<DeviceDO> list = deviceService.getDeviceListBySpace(spaceId);
        return success(DeviceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/list")
    @Operation(summary = "获得设备信息列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<List<DeviceRespVO>> getDeviceList(@RequestParam("ids") Collection<String> ids) {
        List<DeviceDO> list = deviceService.getDeviceList(ids);
        return success(DeviceConvert.INSTANCE.convertList(list));
    }

    @GetMapping("/page")
    @Operation(summary = "获得设备信息分页")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<PageResult<DeviceRespVO>> getDevicePage(@Valid DevicePageReqVO pageVO) {
        PageResult<DeviceDO> pageResult = deviceService.getDevicePage(pageVO);
        return success(DeviceConvert.INSTANCE.convertPage(pageResult));
    }

    @GetMapping("/with-category/page")
    @Operation(summary = "获得设备信息分页")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<PageResult<DeviceRespVO>> getDeviceList(@Valid DevicePageReqVO pageVO) {
        PageResult<DeviceRespVO> pageResult = deviceService.getDeviceWithCategoryPage(pageVO);
        return success(pageResult);
    }

    @GetMapping("/batch/page")
    @Operation(summary = "批量获取设备信息分页")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<PageResult<DeviceRespVO>> getDevicePageBySpace(@Valid DevicePageReqVO pageVO){
        PageResult<DeviceRespVO> deviceList = deviceService.getDeviceListBatch(pageVO);
        return success(deviceList);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出设备信息 Excel")
    @PreAuthorize("@ss.hasPermission('assets:device:export')")
    @OperateLog(type = EXPORT)
    public void exportDeviceExcel(@Valid DeviceExportReqVO exportReqVO,
              HttpServletResponse response) throws IOException {
        List<DeviceDO> list = deviceService.getDeviceList(exportReqVO);
        // 导出 Excel
        List<DeviceExcelVO> datas = DeviceConvert.INSTANCE.convertList02(list);
        datas.forEach(device -> {
            if(ObjectUtil.isNotNull(device.getProductionDate())
                    && LocalDateTimeUtils.getTimestamp(device.getProductionDate()).compareTo(0L) <=0){
                device.setProductionDate(null);
            }
            if(ObjectUtil.isNotNull(device.getInstallationDate())
                    && LocalDateTimeUtils.getTimestamp(device.getInstallationDate()).compareTo(0L) <=0){
                device.setInstallationDate(null);
            }
        });
        ExcelUtils.write(response, "设备信息.xls", "数据", DeviceExcelVO.class, datas);
    }

    @GetMapping("/get-list")
    @Operation(summary = "获取设备列表")
    @PermitAll
    public CommonResult<List<DeviceRespVO>> getDeviceList(@Valid DeviceExportReqVO exportReqVO) {
        List<DeviceDO> list = deviceService.getDeviceList(exportReqVO);
        return success(DeviceConvert.INSTANCE.convertList(list));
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
            String fileName = URLEncoder.encode("设备管理导入模板", "UTF-8");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
            response.flushBuffer();
            fileOutputStream = response.getOutputStream();
            ExcelWriter excelWriter = EasyExcel.write(fileOutputStream, DeviceImportVO.class)
                    .registerWriteHandler(new DeviceHandler(map))
                    .registerWriteHandler(new CustomCellWriteUtil())
                    .registerWriteHandler(EasyExcelUtil.getStyleStrategy()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "设备管理导入模板").build();
            List<DeviceImportVO> data = new ArrayList<>();
            excelWriter.write(data, sheet);
            excelWriter.finish();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            log.error("设备管理导入模板出错，原因：{}", e.getMessage());
        }
    }
    @Operation(summary = "设备导入")
    @PostMapping("/importExcel")
    public CommonResult<Object> upload(MultipartFile file, HttpServletRequest servletRequest) {
        try {
            if (file == null) {
                throw new RuntimeException("文件是空");
            }
            //创建、更新用户和时间
            DeviceDO device = new DeviceDO();
            //查询设备编号
            DeviceExportReqVO exportReqVO = new DeviceExportReqVO();
            List<String> deviceCodeList = deviceService.getDeviceList(exportReqVO).stream().map(DeviceDO::getDeviceCode).collect(Collectors.toList());
            EasyExcel.read(file.getInputStream(),
                    DeviceImportVO.class,
                    new DeviceImportListener(deviceService, spaceService,
                            productService, device, deviceCodeList)
            ).sheet().doRead();
            return CommonResult.success("设备导入成功！");
        } catch (ServiceException e) {
            log.error(e.getMessage());
            return error(500, "设备导入出错，原因：" + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Operation(summary ="全部重新生成二维码")
    @PostMapping("createQRCode")
    @Scheduled(cron = "0 0 5 1 * ?")
    public CommonResult<Object> createQRCode() {
        try {
            deviceService.updateQrCode(null);
            return CommonResult.success("成功！");
        } catch (Exception e) {
            log.error("生成二维码失败", e);
            return error(300, e.getMessage());
        }
    }


    @Operation(summary ="根据设备Id生成二维码")
    @Parameters({
            @Parameter(name = "id", description = "设备Id", required = true, example = "1024,2048"),
    })
    @PostMapping("createQRCodeById")
    public CommonResult<Object> createQRCodeById(String id) {
        try {
            InputStream pngInStream = QR.getInputStream();
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] bytes = new byte[1024];
            int n;
            while ((n = pngInStream.read(bytes)) != -1) {
                out.write(bytes,0,n);
            }
            DeviceDO device = deviceService.getDeviceById(id);
            fileApi.deleteByName(device.getId() + ".png");
            BufferedImage imageBuff = QRcodeImageFont.drawString(device, bytes, resourceFile_PingFangSCRegular.getInputStream());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ImageIO.write(imageBuff, "png", outputStream);
            InputStream inputStream = new ByteArrayInputStream(outputStream.toByteArray());
            FileCreateReqDTO createReqDTO = new FileCreateReqDTO();
            createReqDTO.setName(device.getId()+".png");
            createReqDTO.setPath(device.getId()+".png");
            createReqDTO.setContent(IOUtils.toByteArray(inputStream));
            fileApi.createFilesOrigin(createReqDTO);
            return CommonResult.success("成功！");
        } catch (Exception e) {
            log.error("根据设备Id生成二维码失败", e);
            return error(300, e.getMessage());
        }
    }

    @Operation(summary ="摄像设备录入")
    @PostMapping("freshDevice")
    public CommonResult<Object> freshDevice() {
        try {
            DeviceReqVO requestVo = new DeviceReqVO();
            requestVo.setPageNo(1);
            requestVo.setPageSize(1000);
            requestVo.setResourceType("camera");
            String response = hkBaseApi.postJsonRequest("/api/resource/v2/camera/search", requestVo);
            JSONArray data = JSONUtil.parseObj(JSONUtil.parseObj(response).get("data")).getJSONArray("list");
            List<CameraV2DTO> cameraDTOS = new ArrayList<>(data.toList(CameraV2DTO.class));
            ProductDO product = productService.getProductById("5");
            List <DeviceDO> insert = new ArrayList<>();
            cameraDTOS.forEach(
                    cameraDTO -> {
                        DeviceDO deviceDO = new DeviceDO();
                        deviceDO.setDeviceName(cameraDTO.getName());
                        deviceDO.setDeviceCode(String.valueOf(cameraDTO.getIndexCode()));
                        deviceDO.setThirdId(String.valueOf(cameraDTO.getIndexCode()));
                        deviceDO.setDeviceType("device");
                        deviceDO.setDeriveMetadata(product.getMetadata());
                        deviceDO.setProductId("1");
                        deviceDO.setProductName("摄像机");
                        deviceDO.setState("offline");
                        deviceDO.setSpaceId("1");
                        deviceDO.setSpaceName("1");
                        DevicePageReqVO qu = new DevicePageReqVO();
                        qu.setThirdId(deviceDO.getThirdId());
                        PageResult<DeviceDO> devicePage = deviceService.getDevicePage(qu);
                        if (devicePage.getList().size() == 0) {
                            insert.add(deviceDO);
                        }
                    }
            );
            deviceService.insertBatch(insert);
            return CommonResult.success("成功！");
        } catch (Exception e) {
            log.error("根据设备Id生成二维码失败", e);
            return error(300, e.getMessage());
        }
    }

    @Operation(summary ="根据摄像设备名称第三方标识更新")
    @PostMapping("freshDeviceThirdId")
    public CommonResult<Object> freshDeviceThirdId() {
        try {
            DeviceReqVO requestVo = new DeviceReqVO();
            requestVo.setPageNo(1);
            requestVo.setPageSize(1000);
            requestVo.setResourceType("camera");
            String response = hkBaseApi.postJsonRequest("/api/resource/v2/camera/search", requestVo);
            JSONArray data = JSONUtil.parseObj(JSONUtil.parseObj(response).get("data")).getJSONArray("list");
            List<CameraV2DTO> cameraDTOS = new ArrayList<>(data.toList(CameraV2DTO.class));
            cameraDTOS.forEach(
                    cameraDTO -> {
                        DevicePageReqVO qu = new DevicePageReqVO();
                        qu.setDeviceName(cameraDTO.getName());
                        PageResult<DeviceDO> devicePage = deviceService.getDevicePage(qu);
                        if (devicePage.getList().size() == 1) {
                            devicePage.getList().get(0).setThirdId(cameraDTO.getIndexCode());
                            devicePage.getList().get(0).setDeviceCode(cameraDTO.getIndexCode());
                            deviceMapper.updateById(devicePage.getList().get(0));
                        }
                    }
            );
            return CommonResult.success("成功！");
        } catch (Exception e) {
            log.error("根据设备Id生成二维码失败", e);
            return error(300, e.getMessage());
        }
    }

    @Operation(summary = "根据文件名下载图片")
    @Parameters({
            @Parameter(name = "fileName", description = "文件名", required = true),
    })
    @GetMapping(value = "/downloadByFileName")
    public void downloadByFileName(HttpServletRequest request, HttpServletResponse response, String fileName) {
        try {
            byte[] bytes = fileApi.getByteByName(fileName).getData();
            response.setHeader("content-disposition", "attachement;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            response.setContentType("application/octet-stream;charset=UTF-8");
            try (OutputStream outputStream = new BufferedOutputStream(response.getOutputStream())) {
                outputStream.write(bytes);
                //写图片
                outputStream.flush();
            }
        } catch (Exception e) {
            log.error("根据文件名: [{}] 下载时异常", fileName, e);
        }
    }

    @GetMapping("/test-websocket")
    @Operation(summary = "低碳工厂-重点设备房-websocket设备推送")
    public CommonResult<List<DeviceRespVO>> getDeviceListWebsocket(@Valid DeviceExportReqVO exportReqVO) {
        List<DeviceDO> list = deviceService.getDeviceList(exportReqVO);
        webSocketSenderApi.sendObject(UserTypeEnum.ADMIN.getValue(), MessageTypeEnum.DEVICE_SAND.getValue(), list);
        return success(DeviceConvert.INSTANCE.convertList(list));
    }

    @Operation(summary ="摄像设备更新地点")
    @PostMapping("freshDevicePlace")
    public CommonResult<Object> freshDevicePlace() {
        try {
            DeviceReqVO requestVo = new DeviceReqVO();
            requestVo.setPageNo(1);
            requestVo.setPageSize(1000);
            requestVo.setParentIndexCode("b4940e12-e449-4b6a-b79f-97cf090836de");
            requestVo.setSubRegion(false);
            requestVo.setPageSize(1000);
            requestVo.setResourceType("camera");
            String response = hkBaseApi.postJsonRequest("/api/irds/v2/region/nodesByParams", requestVo);
            JSONArray data = JSONUtil.parseObj(JSONUtil.parseObj(response).get("data")).getJSONArray("list");
            List<CameraV2DTO> cameraDTOS = new ArrayList<>(data.toList(CameraV2DTO.class));
            cameraDTOS.forEach(
                    cameraDTO -> {
                        DevicePageReqVO qu = new DevicePageReqVO();
                        qu.setDeviceName(cameraDTO.getName());
                        PageResult<DeviceDO> devicePage = deviceService.getDevicePage(qu);
                        if (devicePage.getList().size() == 1) {
                            devicePage.getList().get(0).setThirdId(cameraDTO.getIndexCode());
                            devicePage.getList().get(0).setDeviceCode(cameraDTO.getIndexCode());
                            deviceMapper.updateById(devicePage.getList().get(0));
                        }
                    }
            );
            return CommonResult.success("成功！");
        } catch (Exception e) {
            log.error("摄像设备更新地点", e);
            return error(300, e.getMessage());
        }
    }

    @Operation(summary ="根据第三方标识更新摄像设备名称")
    @PostMapping("freshDeviceName")
    public CommonResult<Object> freshDeviceName() {
        try {
            DeviceReqVO requestVo = new DeviceReqVO();
            requestVo.setPageNo(1);
            requestVo.setPageSize(1000);
            requestVo.setResourceType("camera");
            String response = hkBaseApi.postJsonRequest("/api/resource/v2/camera/search", requestVo);
            JSONArray data = JSONUtil.parseObj(JSONUtil.parseObj(response).get("data")).getJSONArray("list");
            List<CameraV2DTO> cameraDTOS = new ArrayList<>(data.toList(CameraV2DTO.class));
            cameraDTOS.forEach(
                    cameraDTO -> {
                        DevicePageReqVO qu = new DevicePageReqVO();
                        qu.setThirdId(cameraDTO.getIndexCode());
                        PageResult<DeviceDO> devicePage = deviceService.getDevicePage(qu);
                        if (devicePage.getList().size() == 1) {
                            devicePage.getList().get(0).setThirdId(cameraDTO.getIndexCode());
                            devicePage.getList().get(0).setDeviceName(cameraDTO.getName());
                            devicePage.getList().get(0).setDeviceCode(cameraDTO.getIndexCode());
                            deviceMapper.updateById(devicePage.getList().get(0));
                        }
                    }
            );
            return CommonResult.success("成功！");
        } catch (Exception e) {
            log.error("根据设备Id生成二维码失败", e);
            return error(300, e.getMessage());
        }
    }

    @Operation(summary = "根据设备id和物模型参数获取实时物模型数据")
    @PostMapping("/get-real-time-meta")
    public CommonResult<List<DeviceMetaVO>> getRealTimeMetaData(@Valid @RequestBody DeviceMetaReqVO deviceMetaReq){
        try{
            List<DeviceMetaVO> deviceMetaList = deviceService.getDeviceMetaList(deviceMetaReq);
            return success(deviceMetaList);
        }catch (Exception e){
            log.error("实时物模型查询失败！",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @Operation(summary = "根据设备id和物模型参数获取实时物模型数据(从redis拿)")
    @PostMapping("/get-real-time-meta-redis")
    public CommonResult<List<DeviceMetaVO>> getRealTimeMetaDataRedis(@Valid @RequestBody DeviceMetaReqVO deviceMetaReq){
        try{
            List<DeviceMetaVO> deviceMetaList = deviceService.getDeviceMetaListFromRedis(deviceMetaReq);
            return success(deviceMetaList);
        }catch (Exception e){
            log.error("实时物模型查询失败！",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @Operation(summary = "批量查询设备指定物模型数据")
    @PostMapping("/get-meta-data-batch")
    public CommonResult<List<DeviceMetaRespVO>> getMetaDataBatch(@Valid @RequestBody List<DeviceMetaReqVO> deviceMetaReqVOList){
        List<DeviceMetaRespVO> deviceMetaRespVOList = new ArrayList<>();
        deviceMetaReqVOList.forEach(
                vo -> {
                    List<DeviceMetaVO> deviceMetaList = deviceService.getDeviceMetaList(vo);
                    //数据处理
                    DeviceMetaRespVO deviceMetaRespVO = new DeviceMetaRespVO();
                    deviceMetaRespVO.setDeviceId(vo.getDeviceId());
                    List<DeviceMetaPropertyVO> propertyList = new ArrayList<>();
                    deviceMetaList.forEach(
                            meta -> {
                                DeviceMetaPropertyVO deviceMeta = new DeviceMetaPropertyVO();
                                deviceMeta.setPropertyCode(meta.getProperty());
                                deviceMeta.setValue(meta.getValue());
                                deviceMeta.setStrValue(meta.getStrValue());
                                deviceMeta.setTimestamp(meta.getTimestamp());
                                deviceMeta.setPropertyName(meta.getPropertyName());
                                deviceMeta.setUnit(meta.getUnit());
                                propertyList.add(deviceMeta);
                            }
                    );
                    deviceMetaRespVO.setProperty(propertyList);
                    deviceMetaRespVOList.add(deviceMetaRespVO);
                }
        );
        return success(deviceMetaRespVOList);
    }

    @Operation(summary = "批量查询设备指定物模型数据(从redis拿)")
    @PostMapping("/get-meta-data-batch-redis")
    public CommonResult<List<DeviceMetaRespVO>> getMetaDataBatchRedis(@Valid @RequestBody List<DeviceMetaReqVO> deviceMetaReqVOList){
        List<DeviceMetaRespVO> deviceMetaRespVOList = new ArrayList<>();
        deviceMetaReqVOList.forEach(
                vo -> {
                    List<DeviceMetaVO> deviceMetaList = deviceService.getDeviceMetaListFromRedis(vo);
                    //数据处理
                    DeviceMetaRespVO deviceMetaRespVO = new DeviceMetaRespVO();
                    deviceMetaRespVO.setDeviceId(vo.getDeviceId());
                    List<DeviceMetaPropertyVO> propertyList = new ArrayList<>();
                    deviceMetaList.forEach(
                            meta -> {
                                DeviceMetaPropertyVO deviceMeta = new DeviceMetaPropertyVO();
                                deviceMeta.setPropertyCode(meta.getProperty());
                                deviceMeta.setValue(meta.getValue());
                                deviceMeta.setStrValue(meta.getStrValue());
                                deviceMeta.setTimestamp(meta.getTimestamp());
                                deviceMeta.setPropertyName(meta.getPropertyName());
                                deviceMeta.setUnit(meta.getUnit());
                                propertyList.add(deviceMeta);
                            }
                    );
                    deviceMetaRespVO.setProperty(propertyList);
                    deviceMetaRespVOList.add(deviceMetaRespVO);
                }
        );
        return success(deviceMetaRespVOList);
    }

    /**
     * 低碳工厂-报修获取设备
     */
    @Operation(summary = "低碳工厂-根据报修类型获取设备")
    @GetMapping("/get-repair-device-page")
    public CommonResult<PageResult<DeviceRespVO>> getRepairDeviceDataPage( @Valid RepairDevicePageReqVO reqVO){
        try{
            return success(deviceService.getRepairDeviceDataPage(reqVO));
        }catch (Exception e){
            log.error("根据报修类型获取设备查询失败！",e);
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @Operation(summary = "统计设备状态")
    @GetMapping("/count-device-state")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<DeviceStatisticsRespVO> countDeviceState(@Valid DevicePageReqVO pageVO){
        return success(deviceService.countDeviceState(pageVO));
    }

    @Operation(summary = "获取多租户设备")
    @GetMapping("/tenant")
    @PreAuthorize("@ss.hasPermission('assets:device:query')")
    public CommonResult<PageResult<DeviceRespVO>> getDeviceByTenantId(@Valid DevicePageReqVO reqVO){
        return success(deviceService.getDeviceByTenantPage(reqVO));
    }

    @Operation(summary = "根据通道ID获取通道视频流")
    @GetMapping("/get-video-preview-url")
    public CommonResult<String> getVideoUrl(@RequestParam("deviceCode") String deviceCode){
        return success(deviceService.getVideoUrlByDeviceCode(deviceCode));
    }

    /**
     * 设备反控接口(同步接口，下发到子系统并获取结果)
     *
     * @param thirdId 设备三方标识(thirdId)
     * @return {@link DeviceControlRespMessageDTO} 反控消息响应
     */
    @GetMapping("/{thirdId}/function/invoke")
    @Operation(summary = "设备反控(同步)")
    public CommonResult<DeviceControlRespMessageDTO> deviceControlSync(
            @PathVariable("thirdId") String thirdId, DeviceControlReqMessageDTO controlMessage) {
        DeviceControlRespMessageDTO messageDTO = messageGatewayUtil.sendControlSync(thirdId, controlMessage);
        if (ObjectUtils.isEmpty(messageDTO)) {
            // 下发失败
            return error(ServiceExceptionUtil.exception(DEVICE_FUNCTION_INVOKE_EXECUTED_EXCEPTION));
        }
        if (messageDTO.isFail()) {
            // 执行失败或者超时
            return error(ServiceExceptionUtil.exception(DEVICE_FUNCTION_INVOKE_RESPONSE_EXCEPTION));
        }
        // TODO 需要更改对应的物模型数据
        return CommonResult.success(messageDTO);
    }

    /**
     * 设备反控接口(异步接口，只下推送到 mqtt 没有结果)
     *
     * @param thirdId 设备三方标识(thirdId)
     * @return {@link DeviceControlRespMessageDTO} 反控消息响应
     */
    @GetMapping("/{thirdId}/function/invoke/async")
    @Operation(summary = "设备反控(异步)")
    public CommonResult<Boolean> deviceControlAsync(
            @PathVariable("thirdId") String thirdId, DeviceControlReqMessageDTO controlMessage){
        Boolean isSuccess = messageGatewayUtil.sendControlAsync(thirdId, controlMessage);
        return isSuccess ? success(true) : error(DEVICE_FUNCTION_INVOKE_EXCEPTION);
    }

    @GetMapping("/getMessageInfoSsoUrl")
    @Operation(summary = "获取信息发布免密登录URL")
    public CommonResult<String> getMessageInfoSsoUrl() throws UnsupportedEncodingException {
        String appid = "40E88161B7E3863F";
        String secret = "WBxzuUjtmlXnvVUVepmv4oDyFULC/SeBe871FILa5EA=";
        String userid = "0";
        String roleid = "1";
        String ts = System.currentTimeMillis()/1000 + "";
        String redirectUrl = "http://192.168.7.51:5000";
        // 第一步，构建待签名字符串，按照参数名称 ASCII 码递增排序（字母升序排序），如果遇到相同字符则按照第二个字符的键值 ASCII 码递增排序，以此类推
        String buildString = "appid=" + appid + "&redirect_url=" + redirectUrl + "&ts=" + ts + "&userid=" + userid;
        // 第二步，用secret对上一步得到的待签名字符串进行HMAC-SHA1哈希运算，并用Base64的方式编码
        byte[] valSha1 = hmacSha1(buildString, secret);
        String valBase64 = Base64.getEncoder().encodeToString(valSha1);
        // 第三步，对上一步的结果进行urlencode得到sig参数的最终值
        String sig = URLEncoder.encode(valBase64, "utf-8");
        // 将sig拼接到请求url
        String ssoUrl = "http://192.168.7.51:5000/sso?" + buildString + "&sig=" + sig;
        return CommonResult.success(ssoUrl);
    }

    private static byte[] hmacSha1(String src, String key) {
        try {
            SecretKeySpec signingKey = new SecretKeySpec(key.getBytes("utf-8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(signingKey);
            byte[] rawHmac = mac.doFinal(src.getBytes("utf-8"));
            return rawHmac;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
