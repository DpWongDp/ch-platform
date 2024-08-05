package com.sn.platform.module.assets.api.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.dto.EventAlarmPointRunCountRespDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceRunOverviewVO;
import com.sn.platform.module.assets.controller.admin.eventalarm.vo.EventAlarmPointRunCountRespVO;
import com.sn.platform.module.assets.convert.device.DeviceLowCarbonConvert;
import com.sn.platform.module.assets.service.device.DeviceService;
import org.apache.commons.lang.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @author LLD
 * @date 2024/1/12
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class DeviceLowCarbonApiImpl implements DeviceLowCarbonApi{

    @Resource
    private DeviceService deviceService;

    @Override
    public CommonResult<EventAlarmPointRunCountRespDTO> pointRoomEventAlarmStatistics(@RequestParam("spaceId")  String spaceId, @RequestParam("categoryCode") String categoryCode) {
        DeviceRunOverviewVO vo = new DeviceRunOverviewVO();
        vo.setSpaceId(spaceId);
        if (StringUtils.isNotBlank(categoryCode)) {
            vo.setCategoryCode(categoryCode);
        }
        EventAlarmPointRunCountRespVO result = deviceService.pointRoomDeviceRunStatistics(vo);
        return CommonResult.success(DeviceLowCarbonConvert.INSTANCE.convert(result));
    }
}
