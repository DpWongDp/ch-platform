package com.sn.platform.module.emergency.dal.mysql.supplies;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesExportReqVO;
import com.sn.platform.module.emergency.controller.admin.supplies.vo.SuppliesPageReqVO;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 应急物资 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface SuppliesMapper extends BaseMapperX<SuppliesDO> {

    default PageResult<SuppliesDO> selectPage(SuppliesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SuppliesDO>()
                .likeIfPresent(SuppliesDO::getMaterialsName, reqVO.getMaterialsName())
                .eqIfPresent(SuppliesDO::getMaterialsType, reqVO.getMaterialsType())
                .eqIfPresent(SuppliesDO::getSpecificationsType, reqVO.getSpecificationsType())
                .eqIfPresent(SuppliesDO::getMaterialsNum, reqVO.getMaterialsNum())
                .eqIfPresent(SuppliesDO::getLocation, reqVO.getLocation())
                .eqIfPresent(SuppliesDO::getDepartmentId, reqVO.getDepartmentId())
                .eqIfPresent(SuppliesDO::getMajorPeopleId, reqVO.getMajorPeopleId())
                .eqIfPresent(SuppliesDO::getMajorPeopleTel, reqVO.getMajorPeopleTel())
                .eqIfPresent(SuppliesDO::getDeputyPeopleId, reqVO.getDeputyPeopleId())
                .eqIfPresent(SuppliesDO::getDeputyPeopleTel, reqVO.getDeputyPeopleTel())
                .betweenIfPresent(SuppliesDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SuppliesDO::getRemark, reqVO.getRemark())
                .orderByDesc(SuppliesDO::getId));
    }

    default List<SuppliesDO> selectList(SuppliesExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SuppliesDO>()
                .likeIfPresent(SuppliesDO::getMaterialsName, reqVO.getMaterialsName())
                .eqIfPresent(SuppliesDO::getMaterialsType, reqVO.getMaterialsType())
                .eqIfPresent(SuppliesDO::getSpecificationsType, reqVO.getSpecificationsType())
                .eqIfPresent(SuppliesDO::getMaterialsNum, reqVO.getMaterialsNum())
                .eqIfPresent(SuppliesDO::getLocation, reqVO.getLocation())
                .eqIfPresent(SuppliesDO::getDepartmentId, reqVO.getDepartmentId())
                .eqIfPresent(SuppliesDO::getMajorPeopleId, reqVO.getMajorPeopleId())
                .eqIfPresent(SuppliesDO::getMajorPeopleTel, reqVO.getMajorPeopleTel())
                .eqIfPresent(SuppliesDO::getDeputyPeopleId, reqVO.getDeputyPeopleId())
                .eqIfPresent(SuppliesDO::getDeputyPeopleTel, reqVO.getDeputyPeopleTel())
                .betweenIfPresent(SuppliesDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(SuppliesDO::getRemark, reqVO.getRemark())
                .orderByDesc(SuppliesDO::getId));
    }

}
