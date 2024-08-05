package com.sn.platform.module.energy.dal.mysql.efficiencyconfig;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyConfigExportReqVO;
import com.sn.platform.module.energy.controller.admin.efficiencyconfig.vo.EfficiencyConfigPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.efficiencyconfig.EfficiencyConfigDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 能效目标管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface EfficiencyConfigMapper extends BaseMapperX<EfficiencyConfigDO> {

    default PageResult<EfficiencyConfigDO> selectPage(EfficiencyConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EfficiencyConfigDO>()
                .eqIfPresent(EfficiencyConfigDO::getConvertTime, reqVO.getConvertTime())
                .eqIfPresent(EfficiencyConfigDO::getPlanValue, reqVO.getPlanValue())
                .likeIfPresent(EfficiencyConfigDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(EfficiencyConfigDO::getType, reqVO.getType())
                .eqIfPresent(EfficiencyConfigDO::getPlanTotal, reqVO.getPlanTotal())
                .likeIfPresent(EfficiencyConfigDO::getConfigId, reqVO.getConfigId())
                .eqIfPresent(EfficiencyConfigDO::getConfigTypeId, reqVO.getConfigTypeId())
                .eqIfPresent(EfficiencyConfigDO::getPlanUnitValue, reqVO.getPlanUnitValue())
                .eqIfPresent(EfficiencyConfigDO::getCarbonDioxide, reqVO.getCarbonDioxide())
                .eqIfPresent(EfficiencyConfigDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(EfficiencyConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EfficiencyConfigDO::getId));
    }

    default List<EfficiencyConfigDO> selectList(EfficiencyConfigExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<EfficiencyConfigDO>()
                .betweenIfPresent(EfficiencyConfigDO::getStatisticsTime, reqVO.getStatisticsTime())
                .eqIfPresent(EfficiencyConfigDO::getConvertTime, reqVO.getConvertTime())
                .eqIfPresent(EfficiencyConfigDO::getPlanValue, reqVO.getPlanValue())
                .eqIfPresent(EfficiencyConfigDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(EfficiencyConfigDO::getType, reqVO.getType())
                .eqIfPresent(EfficiencyConfigDO::getPlanTotal, reqVO.getPlanTotal())
                .eqIfPresent(EfficiencyConfigDO::getConfigId, reqVO.getConfigId())
                .eqIfPresent(EfficiencyConfigDO::getConfigTypeId, reqVO.getConfigTypeId())
                .eqIfPresent(EfficiencyConfigDO::getPlanUnitValue, reqVO.getPlanUnitValue())
                .eqIfPresent(EfficiencyConfigDO::getCarbonDioxide, reqVO.getCarbonDioxide())
                .eqIfPresent(EfficiencyConfigDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(EfficiencyConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(EfficiencyConfigDO::getId));
    }

    /**
     * 获取能耗配置数据分页
     * @param page
     * @param reqVO
     * @return
     */
    IPage<EfficiencyConfigDO> selectEfficiencyInfoByDate(IPage<EfficiencyConfigDO> page,@Param("reqVO") EfficiencyConfigPageReqVO reqVO);

    /**
     * 获取能耗配置数据list
     * @param reqVO
     * @return
     */
    List<EfficiencyConfigDO> selectEfficiencyInfoByList(@Param("reqVO") EfficiencyConfigPageReqVO reqVO);

}
