package com.sn.platform.module.assets.service.device;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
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
        List<Long> parentIdList = new ArrayList<>();
        List<SpaceDO> spaceList = new ArrayList<>();
        parentIdList.add(0L);
        for (int i = 1; i <= 3; i++) {
            spaceList = spaceMapper.selectListByParentId(parentIdList);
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
}
