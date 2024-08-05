package com.sn.platform.module.energy.dal.mysql.warningconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigExportReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningconfig.WarningConfigDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用能预警配置 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface WarningConfigMapper extends BaseMapperX<WarningConfigDO> {

    default PageResult<WarningConfigDO> selectPage(WarningConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WarningConfigDO>()
                .eqIfPresent(WarningConfigDO::getStrategyCode, reqVO.getStrategyCode())
                .likeIfPresent(WarningConfigDO::getStrategyName, reqVO.getStrategyName())
                .eqIfPresent(WarningConfigDO::getEnergyType, reqVO.getEnergyType())
                .eqIfPresent(WarningConfigDO::getEnable, reqVO.getEnable())
                .eqIfPresent(WarningConfigDO::getMonitorType, reqVO.getMonitorType())
                .betweenIfPresent(WarningConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WarningConfigDO::getId));
    }

    default List<WarningConfigDO> selectList(WarningConfigExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<WarningConfigDO>()
                .eqIfPresent(WarningConfigDO::getStrategyCode, reqVO.getStrategyCode())
                .likeIfPresent(WarningConfigDO::getStrategyName, reqVO.getStrategyName())
                .eqIfPresent(WarningConfigDO::getEnergyType, reqVO.getEnergyType())
                .eqIfPresent(WarningConfigDO::getEnable, reqVO.getEnable())
                .eqIfPresent(WarningConfigDO::getMonitorType, reqVO.getMonitorType())
                .betweenIfPresent(WarningConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WarningConfigDO::getId));
    }

}
