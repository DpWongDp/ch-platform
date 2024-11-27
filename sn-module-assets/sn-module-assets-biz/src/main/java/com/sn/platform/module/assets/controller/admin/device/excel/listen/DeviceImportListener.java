package com.sn.platform.module.assets.controller.admin.device.excel.listen;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.sn.platform.framework.common.exception.ServiceException;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceImportVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductExportReqVO;
import com.sn.platform.module.assets.controller.admin.space.vo.SpaceExportReqVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.product.ProductService;
import com.sn.platform.module.assets.service.space.SpaceService;
import com.sn.platform.module.assets.util.CheckParametersUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

@Slf4j
public class DeviceImportListener extends AnalysisEventListener<DeviceImportVO> {
    private DeviceService deviceService;
    private SpaceService spaceService;
    private ProductService productService;
    private DeviceDO device;
    private List<DeviceDO> list = new ArrayList<>();
    private List<String> deviceCodeList;

    private List<String> execlDeviceCodeList = new ArrayList<>();
    /**
     * 批处理阈值500
     */
    private static final int BATCH_COUNT = 100;

    private static boolean unImport = true;
    private static StringBuffer exceptionStringBuffer = new StringBuffer();

    public DeviceImportListener(DeviceService deviceService, SpaceService spaceService, ProductService productService, DeviceDO device, List<String> deviceCodeList) {
        this.deviceService = deviceService;
        this.spaceService = spaceService;
        this.productService = productService;
        this.device = device;
        this.deviceCodeList = deviceCodeList;
    }

    @Override
    public void invoke(DeviceImportVO deviceVo, AnalysisContext analysisContext) {
        try {
            CheckParametersUtil.getInstance()
                    .put(deviceVo.getDeviceName(), "设备名称")
                    .put(deviceVo.getDeviceCode(), "设备编码")
                    .put(deviceVo.getSpaceCode(), "空间位置编码")
                    .put(deviceVo.getProductName(), "产品名称").checkParameter();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-M-d H:m:s");
            if (StringUtils.isNotBlank(deviceVo.getInstallationDate())) {
                device.setInstallationDate(LocalDateTime.parse(deviceVo.getInstallationDate().replace("/","-").concat(" 00:00:00"), formatter));
            }
            if (StringUtils.isNotBlank(deviceVo.getProductionDate())) {
                device.setProductionDate(LocalDateTime.parse(deviceVo.getProductionDate().replace("/","-").concat(" 00:00:00"), formatter));
            }
            BeanUtils.copyProperties(deviceVo, device);
            DeviceDO importDevice = new DeviceDO();
            BeanUtils.copyProperties(device, importDevice);
            String deviceCode = deviceVo.getDeviceCode();

            boolean contains = deviceCodeList.contains(deviceCode);
            if (contains) {
                exceptionStringBuffer.append(deviceCode).append("设备编号已存在!\n");
                unImport = false;
            }
            if (execlDeviceCodeList.contains(deviceCode)) {
                exceptionStringBuffer.append(deviceCode).append("设备编号已重复存在文件中!\n");
                unImport = false;
            } else {
                execlDeviceCodeList.add(deviceCode);
            }

            //通过设备区域名称 获取设备区域id
            System.out.println(deviceVo.getSpaceCode());
            SpaceExportReqVO query = new SpaceExportReqVO();
            query.setSpaceCode(deviceVo.getSpaceCode());
            List<SpaceDO> deviceLocation = spaceService.getSpaceList(query);

            if (deviceLocation.size() == 0) {
                exceptionStringBuffer.append(deviceVo.getSpaceCode()).append("位置不存在\n");
                unImport = false;
            } else {
                importDevice.setSpaceId(String.valueOf(deviceLocation.get(0).getId()));
                importDevice.setSpaceName(String.valueOf(deviceLocation.get(0).getSpaceName()));
            }
            ProductExportReqVO exportReqVO = new ProductExportReqVO();
            exportReqVO.setProductName(deviceVo.getProductName());
            //通过产品类型名称 获取产品类型id
            List<ProductDO>  deviceTemplate = productService.getProductList(exportReqVO);
            if (deviceTemplate.size() == 0) {
                exceptionStringBuffer.append(deviceVo.getProductName()).append("产品名称不存在，请选择其它产品!\n");
                unImport = false;
            } else {
                ProductDO productDO = deviceTemplate.get(0);
                String metadata = productDO.getMetadata();
                if (StringUtils.isBlank(metadata)){
                    exceptionStringBuffer.append(deviceVo.getProductName()).append("该产品没有对应物模型，请添加完物模型后，重新导入\n");
                    unImport = false;
                }
                importDevice.setProductId(String.valueOf(deviceTemplate.get(0).getId()));
                importDevice.setPhotoUrl(deviceTemplate.get(0).getPhotoUrl());
                importDevice.setDeriveMetadata(deviceTemplate.get(0).getMetadata());
                importDevice.setDeviceType(deviceTemplate.get(0).getDeviceType());
            }
            //将数据添加到List集合
            list.add(importDevice);
        } catch (Exception e) {
            releaseResources();
            e.printStackTrace();
            throw new ServiceException(300, e.getMessage());
        }
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        try {
            log.debug("开始保存数据");
            if (list.size() > 0 && unImport) {
                list = list.stream().filter(Objects::nonNull).collect(Collectors.toList());
                int insert = deviceService.insertBatch(list);
                return;
            }
            exceptionStringBuffer.append("请重新检查文件后再导入");
            throw exception(exceptionStringBuffer.toString());
        } finally {
            releaseResources();
        }
    }
    /**
     *
     * */
    private void releaseResources(){
        exceptionStringBuffer.delete(0, exceptionStringBuffer.length());
        unImport = true;
        this.list.clear();
    }
}
