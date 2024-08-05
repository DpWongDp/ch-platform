package com.sn.platform.module.assets.job;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.hk.HkBaseApi;
import com.sn.platform.module.assets.api.hk.vo.CameraV2DTO;
import com.sn.platform.module.assets.api.hk.vo.DeviceReqVO;
import com.sn.platform.module.assets.controller.admin.device.vo.DevicePageReqVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ZHH
 * @description 根据第三方标识更新设备名称
 * @date 2024/1/29 10:23
 */
@Component
@Slf4j
public class UpdateVideoNameByCodeJob {

    @Resource
    private DeviceService deviceService;

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private HkBaseApi hkBaseApi;

    @XxlJob("updateVideoNameByCodeJob")
    public void updateVideoNameByCodeJob(){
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
        } catch (Exception e) {
            log.error("根据第三方标识更新设备名称失败", e);
        }
    }
}
