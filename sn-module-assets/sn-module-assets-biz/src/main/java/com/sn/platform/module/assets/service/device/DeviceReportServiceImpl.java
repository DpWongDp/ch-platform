package com.sn.platform.module.assets.service.device;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.dto.DeviceBimStatusDTO;
import com.sn.platform.module.assets.controller.admin.device.vo.HomeDeviceCountBySpaceRespVO;
import com.sn.platform.module.assets.controller.admin.device.vo.HomeDeviceStatusCountRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.space.SpaceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.space.SpaceMapper;
import com.sn.platform.module.assets.service.device.dto.DeviceStatisticsResultDTO;
import com.sn.platform.module.assets.service.space.SpaceService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 设备报表统计 Service 实现类
 * @date 2024/11/1
 */
@Service
public class DeviceReportServiceImpl implements DeviceReportService{

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private SpaceMapper spaceMapper;

    @Resource
    private SpaceService spaceService;

    @Override
    @TenantIgnore
    public List<DeviceStatisticsResultDTO> getStatusTotal(Long tenantId) {
        if(ObjectUtil.isNull(tenantId)){
            //如果入参为null,默认查全部
            TenantContextHolder.setIgnore(true);
        }else {
            //有入参则只查当前租户
            TenantContextHolder.setTenantId(tenantId);
            TenantContextHolder.setIgnore(false);
        }
        return deviceMapper.countStatusTotal();
    }

    @Override
    public HomeDeviceStatusCountRespVO countStatusTotalHome() {
        HomeDeviceStatusCountRespVO result = HomeDeviceStatusCountRespVO.of();
        Long total = deviceMapper.selectCount();
        Long online = deviceMapper.selectCount(DeviceDO::getState, "online");
        Long offline = deviceMapper.selectCount(DeviceDO::getState, "offline");
        result.setTotalCount(total);
        result.setOnlineCount(online);
        result.setOfflineCount(offline);
        return result;
    }

    @Override
    public HomeDeviceCountBySpaceRespVO countBySpace() {
        //获取第三次的区域id
        List<String> parentIdList = new ArrayList<>();
        List<SpaceDO> spaceList = new ArrayList<>();
        parentIdList.add("0");
        for (int i = 1; i <= 3; i++) {
            spaceList = spaceMapper.selectListByParentId(parentIdList);
            if (CollUtil.isEmpty(spaceList)) {
                return HomeDeviceCountBySpaceRespVO.builder().build();
            }
            parentIdList = spaceList.stream().map(SpaceDO::getId).toList();
        }

        //响应数据准备
        HomeDeviceCountBySpaceRespVO result = HomeDeviceCountBySpaceRespVO.of(spaceList);
        //获取所有设备
        List<DeviceDO> deviceList = deviceMapper.selectList();
        //根据区域过滤
        List<HomeDeviceCountBySpaceRespVO.DeviceSpaceData> dataList = result.getData();
        dataList.forEach(
                data -> {
                    //查询当前区域的子区域
                    List<String> childSpaceIdList = new ArrayList<>(spaceService.getChildSpaceList(data.getSpaceId()).stream()
                            .map(spaceDO -> String.valueOf(spaceDO.getId()))
                            .toList());
                    childSpaceIdList.add(String.valueOf(data.getSpaceId()));
                    long count = deviceList.stream()
                            .filter(deviceDO -> childSpaceIdList.contains(deviceDO.getSpaceId()))
                            .count();
                    data.setCount(count);
                }
        );
        return result;
    }

    @Override
    public List<DeviceBimStatusDTO> countDeviceStateByLocation(String tenantId, List<String> deviceTypeCodes) {
        // 执行原有的 SQL 查询
        List<DeviceBimStatusDTO> queryResult;
        if (deviceTypeCodes != null && !deviceTypeCodes.isEmpty()) {
            queryResult = deviceMapper.countDeviceStateByTenantIdAndCategoryCode(tenantId, deviceTypeCodes);
        } else {
            queryResult = deviceMapper.countDeviceStateByTenantIdAndCategoryCode(tenantId, null);
        }

        // 将查询结果映射为 Map，以 deviceType 为键
        Map<String, DeviceBimStatusDTO> resultMap = queryResult.stream()
                .collect(Collectors.toMap(DeviceBimStatusDTO::getDeviceType, dto -> dto));

        // 准备最终的结果列表
        List<DeviceBimStatusDTO> finalResult = new ArrayList<>();

        // 如果 deviceTypeCodes 不为 null，则确保所有指定的 code 都在最终结果中
        if (deviceTypeCodes != null && !deviceTypeCodes.isEmpty()) {
            for (String code : deviceTypeCodes) {
                if (resultMap.containsKey(code)) {
                    // 如果查询结果中存在该 code，直接添加
                    finalResult.add(resultMap.get(code));
                } else {
                    // 如果查询结果中不存在该 code，创建一个默认的 DTO
                    DeviceBimStatusDTO defaultDto = new DeviceBimStatusDTO();
                    defaultDto.setDeviceType(code);
                    defaultDto.setOnline(0);
                    defaultDto.setOffline(0);
                    defaultDto.setFault(0);
                    defaultDto.setTotal(0);
                    defaultDto.setOnlineRate("0.0%");
                    finalResult.add(defaultDto);
                }
            }
        } else {
            // 如果 deviceTypeCodes 为 null，直接返回查询结果
            finalResult = queryResult;
        }

        return finalResult;
    }
}
