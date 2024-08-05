package com.sn.platform.module.energy.dal.mysql.divisionconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigExportReqVO;
import com.sn.platform.module.energy.controller.admin.divisionconfig.vo.DivisionConfigPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.divisionconfig.DivisionConfigDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 产值录入管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DivisionConfigMapper extends BaseMapperX<DivisionConfigDO> {

    default PageResult<DivisionConfigDO> selectPage(DivisionConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DivisionConfigDO>()
                .eqIfPresent(DivisionConfigDO::getDivisionValue, reqVO.getDivisionValue())
                .eqIfPresent(DivisionConfigDO::getUnit, reqVO.getUnit())
                .eqIfPresent(DivisionConfigDO::getConvertTime, reqVO.getConvertTime())
                .eqIfPresent(DivisionConfigDO::getSpaceId, reqVO.getSpaceId())
                .eqIfPresent(DivisionConfigDO::getStatus, reqVO.getStatus())
                .eqIfPresent(DivisionConfigDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(DivisionConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DivisionConfigDO::getId));
    }

    default List<DivisionConfigDO> selectList(DivisionConfigExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DivisionConfigDO>()
                .eqIfPresent(DivisionConfigDO::getDivisionValue, reqVO.getDivisionValue())
                .eqIfPresent(DivisionConfigDO::getUnit, reqVO.getUnit())
                .betweenIfPresent(DivisionConfigDO::getStatisticsTime, reqVO.getStatisticsTime())
                .eqIfPresent(DivisionConfigDO::getSpaceId, reqVO.getSpaceId())
                .eqIfPresent(DivisionConfigDO::getStatus, reqVO.getStatus())
                .eqIfPresent(DivisionConfigDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(DivisionConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DivisionConfigDO::getId));
    }
    DivisionConfigDO selectDivisionConfigByDate(@Param("reqVO") DivisionConfigPageReqVO reqVO);
}
