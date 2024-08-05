package com.sn.platform.module.energy.dal.mysql.carbondataconfiguration;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 碳数据配置关联 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface CarbonDataConfigurationMapper extends BaseMapperX<CarbonDataConfigurationDO> {

    default PageResult<CarbonDataConfigurationDO> selectPage(CarbonDataConfigurationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CarbonDataConfigurationDO>()
                .betweenIfPresent(CarbonDataConfigurationDO::getAppliyTime,reqVO.getStartTime(),reqVO.getEndTime())
                .likeIfPresent(CarbonDataConfigurationDO::getName, reqVO.getName())
                .orderByDesc(CarbonDataConfigurationDO::getId));
    }

    default List<CarbonDataConfigurationDO> selectList(CarbonDataConfigurationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<CarbonDataConfigurationDO>()
               // .betweenIfPresent(CarbonDataConfigurationDO::getAppliyTime, reqVO.getAppliyTime())
                .likeIfPresent(CarbonDataConfigurationDO::getName, reqVO.getName())
                .eqIfPresent(CarbonDataConfigurationDO::getStandardCoal, reqVO.getStandardCoal())
                .eqIfPresent(CarbonDataConfigurationDO::getCarbonDioxide, reqVO.getCarbonDioxide())
                .eqIfPresent(CarbonDataConfigurationDO::getCarbonCoefficient, reqVO.getCarbonCoefficient())
                .eqIfPresent(CarbonDataConfigurationDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CarbonDataConfigurationDO::getType, reqVO.getType())
                .betweenIfPresent(CarbonDataConfigurationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CarbonDataConfigurationDO::getId));
    }

}
