package com.sn.platform.module.energy.service.cockpit;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sn.platform.framework.common.util.date.LocalDateTimeUtils;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.energy.controller.admin.cockpit.groupcockpit.vo.EnergyGroupCountReqVO;
import com.sn.platform.module.energy.controller.admin.cockpit.parkcockpit.vo.BuildingEnergyUsageVO;
import com.sn.platform.module.energy.dal.dataobject.devicelevel.DeviceLevelDO;
import com.sn.platform.module.energy.dal.mysql.devicelevel.DeviceLevelMapper;
import com.sn.platform.module.system.api.tenant.TenantApi;
import com.sn.platform.module.system.api.tenant.dto.TenantRespDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.module.energy.service.cockpit.CockpitReportOperator.CALCULATION_SCALE;
import static com.sn.platform.module.energy.service.cockpit.CockpitReportOperator.DISPLAY_SCALE;

//TODO 搬过来而已 还要 园区侧还需要细看

@Slf4j
@Service
@RequiredArgsConstructor
public class ParkCockpitServiceImpl {

    private final TenantApi tenantApi;
    private final DeviceLevelMapper deviceLevelMapper;
    private final CockpitReportOperator cockpitReportOperator;


    /**
     * 获取楼宇用能占比数据
     *
     * @param reqVO 请求参数
     * @return 楼宇用能占比数据
     */
    @TenantIgnore
    public List<BuildingEnergyUsageVO> getBuildingEnergyUsage(EnergyGroupCountReqVO reqVO) {
        // 1. 获取所有园区租户
        List<TenantRespDTO> tenants = tenantApi.getTenantList().getCheckedData().stream()
                .filter(type -> type.getType() == 3)
                .toList();

        // 2. 遍历园区计算用能量
        List<BuildingEnergyUsageVO> result = new ArrayList<>();
        BigDecimal totalUsage = BigDecimal.ZERO;

        for (TenantRespDTO tenant : tenants) {
            // 2.1 获取园区下的设备
            List<DeviceLevelDO> devices = deviceLevelMapper.selectList(
                    new LambdaQueryWrapper<DeviceLevelDO>()
                            .eq(DeviceLevelDO::getType, reqVO.getEnergyType())
                            .eq(DeviceLevelDO::getParentId, 0L)
                            .eq(DeviceLevelDO::getTenantId, tenant.getId())
            );

            if (CollUtil.isEmpty(devices)) {
                continue;
            }

            // 2.2 获取索引名称
            String indexName = cockpitReportOperator.getIndexName(devices, reqVO.getEnergyType());
            if (StrUtil.isBlank(indexName)) {
                continue;
            }

            // 2.3 计算园区用能量并累加总量
            BigDecimal usage = cockpitReportOperator.calculatePeriodUsage(indexName, LocalDateTimeUtils.getTimestamp(reqVO.getStartTime()),
                    LocalDateTimeUtils.getTimestamp(reqVO.getEndTime()), reqVO.getEnergyType());

            result.add(new BuildingEnergyUsageVO()
                    .setBuildingName(tenant.getName())
                    .setUsage(usage));

            totalUsage = totalUsage.add(usage);
        }

        // 3. 计算各园区用能占比
        if (totalUsage.compareTo(BigDecimal.ZERO) > 0) {
            for (BuildingEnergyUsageVO vo : result) {
                // 计算占比：用能量/总量*100，保留指定小数位
                BigDecimal proportion = vo.getUsage()
                        .divide(totalUsage, CALCULATION_SCALE, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal("100"))
                        .setScale(DISPLAY_SCALE, RoundingMode.HALF_UP);
                vo.setProportion(proportion);
            }
        }

        return result;
    }

}
