package com.sn.platform.module.cockpit.service.convenientPassage.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceTenantRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.convenientPassage.req.ComGoByDayReqVO;
import com.sn.platform.module.cockpit.service.convenientPassage.BimConvenientPassageService;
import com.sn.platform.module.security.api.personnelaccess.PersonnelAccessReportApi;
import com.sn.platform.module.security.api.personnelaccess.dto.req.ComeGoByDayReqDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoByDayRespDTO;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.ComeGoStatisticsRespDTO;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelAccessTypeEnum;
import com.sn.platform.module.security.enums.personnelaccess.PersonnelTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: bim-便捷通行分析 Service 接口实现类
 * @date 2025/1/3
 */
@Service
public class BimConvenientPassageServiceImpl implements BimConvenientPassageService {

    @Resource
    private DeviceApi deviceApi;

    @Resource
    private PersonnelAccessReportApi personnelAccessReportApi;

    @Override
    public ComeGoStatisticsRespDTO countComeGoStatistics(String deviceLocationCode) {
        // 根据 deviceLocationCode 是否为空，查询设备列表
        List<String> deviceIdList = getDeviceIdList(deviceLocationCode);
        // 统计人员进出数据
        return personnelAccessReportApi.getComeGoStatisticsByDeviceIdList(deviceIdList).getCheckedData();
    }

    @Override
    public List<Map<String, Object>> countComeGoByDay(ComGoByDayReqVO reqVO) {
        List<Map<String, Object>> resultList = CollUtil.newArrayList();
        //根据区域code过滤设备列表
        if (ObjectUtil.isNotNull(reqVO)){
            List<String> deviceIdList = getDeviceIdList(reqVO.getDeviceLocationCode());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            Integer accessType = Integer.valueOf(reqVO.getType());
            if ("1".equals(reqVO.getType())){
                //进
                accessType = PersonnelAccessTypeEnum.ENTER.getCode();
            }else if ("2".equals(reqVO.getType())){
                //出
                accessType = PersonnelAccessTypeEnum.EXIT.getCode();
            }
            if (CollUtil.isNotEmpty(deviceIdList)){
                ComeGoByDayReqDTO reqDTO = ComeGoByDayReqDTO.builder()
                        .startTime(LocalDateTime.parse(reqVO.getStartTime(), formatter))
                        .endTime(LocalDateTime.parse(reqVO.getEndTime(), formatter))
                        .accessType(accessType)
                        .personnelType(PersonnelTypeEnum.VISITOR.getCode())
                        .deviceIdList(deviceIdList).build();
                List<ComeGoByDayRespDTO> countList = personnelAccessReportApi.countComeGoByDay(reqDTO).getCheckedData();
                //数据处理
                if (CollUtil.isNotEmpty(countList)){
                    for (int i = 0; i < countList.size(); i++) {
                        Map<String, Object> countData = new HashMap<>();
                        countData.put("data",i+1);
                        countData.put("total",countList.get(i).getValue());
                        resultList.add(countData);
                    }
                }
            }
        }
        return resultList;
    }

    /**
     * 根据空间编码查询设备id集合
     * @param deviceLocationCode 空间编码
     * @return 设备id集合
     */
    private List<String> getDeviceIdList(String deviceLocationCode) {
        List<DeviceTenantRespDTO> deviceList = StrUtil.isBlank(deviceLocationCode)
                //查全部
                ? deviceApi.getDeviceIgnoreTenant("doorSystem").getCheckedData()
                //过滤区域条件
                : deviceApi.getDeviceListBySpaceAndCategory("doorSystem", deviceLocationCode).getCheckedData();
        return CollUtil.isNotEmpty(deviceList)
                ? deviceList.stream().map(DeviceTenantRespDTO::getId).toList()
                : Collections.emptyList();
    }
}
