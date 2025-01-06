package com.sn.platform.module.assets.api.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.assets.api.device.dto.DeviceBimSpaceStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatisticsRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceProductCountRespDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceProductCountRespVO;
import com.sn.platform.module.assets.controller.admin.device.vo.ProductDeviceAlarmAnalysisRespVO;
import com.sn.platform.module.assets.controller.admin.device.vo.ProductDeviceRunBimRespVO;
import com.sn.platform.module.assets.convert.device.DeviceOverviewConvert;
import com.sn.platform.module.assets.service.device.DeviceReportService;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @author LLD
 * @date 2024/1/12
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class DeviceOverviewApiImpl implements DeviceOverviewApi{

    @Resource
    private DeviceService deviceService;

    @Resource
    private DeviceReportService deviceReportService;

    @Resource
    private RedisUtil redisUtil;

    private static final String SBGZGJ = "SBGZGJ";

    @Override
    public CommonResult<List<DeviceProductCountRespDTO>> getProductDeviceCount(String categoryCode) {
        List<DeviceProductCountRespVO> list = deviceService.getProductDeviceCount(categoryCode);
        return CommonResult.success(DeviceOverviewConvert.INSTANCE.convertList(list));
    }

    @Override
    public CommonResult<List<DeviceBimStatisticsRespDTO>> getProductDeviceStatistics(String categoryCode) {
        List<DeviceBimStatisticsRespDTO> list = new ArrayList<>();
        Object re = redisUtil.get(SBGZGJ);
        if (re == null) {
            ProductDeviceRunBimRespVO respVO=deviceService.getBIMProductDeviceRunOverview(categoryCode);
            DeviceBimStatisticsRespDTO dto=new DeviceBimStatisticsRespDTO();
            dto.setName("平均运行");
            dto.setValue(new BigDecimal(String.valueOf(respVO.getWorkDate())).divide(new BigDecimal(60), 2, RoundingMode.HALF_UP).toString());
            dto.setUnit("h");
            DeviceBimStatisticsRespDTO dto1=new DeviceBimStatisticsRespDTO();
            dto1.setName("稼动率");
            dto1.setValue(new BigDecimal(String.valueOf(respVO.getUtilizationRateDate())).setScale(2, RoundingMode.HALF_UP).toString());
            dto1.setUnit("%");
            DeviceBimStatisticsRespDTO dto2=new DeviceBimStatisticsRespDTO();
            dto2.setName("平均故障时长");
            dto2.setValue(new BigDecimal(String.valueOf(respVO.getFaultDate())).divide(new BigDecimal(60), 2, RoundingMode.HALF_UP).toString());
            dto2.setUnit("h");
            DeviceBimStatisticsRespDTO dto3=new DeviceBimStatisticsRespDTO();
            dto3.setName("故障率");
            dto3.setValue(new BigDecimal(String.valueOf(respVO.getFailureRateDate())).setScale(2, RoundingMode.HALF_UP).toString());
            dto3.setUnit("%");
            list.add(dto);
            list.add(dto1);
            list.add(dto2);
            list.add(dto3);
            redisUtil.set(SBGZGJ, list, 60*30);
        }else {
            list = (List<DeviceBimStatisticsRespDTO>) re;
        }
        return CommonResult.success(list);
    }

    @Override
    public CommonResult<List<DeviceBimSpaceStatisticsRespDTO>> getProductDeviceSpaceStatistics(String categoryCode) {
        List<DeviceBimSpaceStatisticsRespDTO> respDTO = new ArrayList<>();
        List<Map<String, Object>> bimCount = deviceService.getBIMCount(categoryCode);
        if (bimCount.size() > 0) {
            bimCount.forEach(co ->{
                DeviceBimSpaceStatisticsRespDTO temp = new DeviceBimSpaceStatisticsRespDTO();
                temp.setSpaceName(co.get("spaceName").toString());
                temp.setCount((Long) co.get("countNum"));
                respDTO.add(temp);
            });
        }
        return CommonResult.success(respDTO);
    }

    @Override
    public CommonResult<List<DeviceBimStatisticsRespDTO>> getProductDeviceAlarmAnalysis(String categoryCode) {
        ProductDeviceAlarmAnalysisRespVO respVO = deviceService.getProductDeviceAlarmAnalysis(categoryCode);
        List<DeviceBimStatisticsRespDTO> list=new ArrayList<>();
        final DecimalFormat decimalFormat = new DecimalFormat("#.##");
        DeviceBimStatisticsRespDTO dto=new DeviceBimStatisticsRespDTO();
        dto.setName("今日告警数");
        dto.setUnit("次");
        dto.setValue(String.valueOf(respVO.getAlarmTotal()));
        DeviceBimStatisticsRespDTO dto1=new DeviceBimStatisticsRespDTO();
        dto1.setName("告警环比");
        dto1.setUnit("%");
        dto1.setValue(decimalFormat.format(rate(new BigDecimal(respVO.getAlarmTotal()), new BigDecimal(respVO.getYesterAlarmTotal()))));
        DeviceBimStatisticsRespDTO dto2=new DeviceBimStatisticsRespDTO();
        dto2.setName("今日故障数");
        dto2.setUnit("次");
        dto2.setValue(String.valueOf(respVO.getFaultTotal()));
        DeviceBimStatisticsRespDTO dto3=new DeviceBimStatisticsRespDTO();
        dto3.setName("故障数环比");
        dto3.setUnit("%");
        dto3.setValue(decimalFormat.format(rate(new BigDecimal(respVO.getFaultTotal()), new BigDecimal(respVO.getYesterFaultTotal()))));
        list.add(dto);
        list.add(dto1);
        list.add(dto2);
        list.add(dto3);
        return CommonResult.success(list);
    }

    @TenantIgnore
    @Override
    public CommonResult<List<DeviceBimStatusDTO>> countDeviceRunStatusByDeviceTypes(String tenantId, List<String> deviceTypeCodes) {
        List<DeviceBimStatusDTO> statuList = deviceReportService.countDeviceStateByLocation(tenantId, deviceTypeCodes);
        return CommonResult.success(statuList);
    }

    private BigDecimal rate(BigDecimal current, BigDecimal previous) {
        if (BigDecimal.ZERO.equals(previous)) {
            if (current.compareTo(BigDecimal.ZERO) > 0) {
                return BigDecimal.valueOf(100);
            }
            return BigDecimal.ZERO;
        }
        try {
            current = Optional.ofNullable(current).orElse(BigDecimal.ZERO);
            return current.subtract(previous).multiply(BigDecimal.valueOf(100)).divide(previous, 2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
}
