package com.sn.platform.module.building.dal.mysql.depreciationdetail;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.DepreciationDetailPageReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 资产折旧明细记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DepreciationDetailMapper extends BaseMapperX<DepreciationDetailDO> {

    default PageResult<DepreciationDetailDO> selectPage(DepreciationDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DepreciationDetailDO>()
                .eqIfPresent(DepreciationDetailDO::getCode, reqVO.getCode())
                .eqIfPresent(DepreciationDetailDO::getAccountId, reqVO.getAccountId())
                .eqIfPresent(DepreciationDetailDO::getAccountCode, reqVO.getAccountCode())
                .likeIfPresent(DepreciationDetailDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(DepreciationDetailDO::getAccountCategoryId, reqVO.getAccountCategoryId())
                .likeIfPresent(DepreciationDetailDO::getAccountCategoryName, reqVO.getAccountCategoryName())
                .eqIfPresent(DepreciationDetailDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(DepreciationDetailDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(DepreciationDetailDO::getType, reqVO.getType())
                .eqIfPresent(DepreciationDetailDO::getSpaceId, reqVO.getSpaceId())
                .likeIfPresent(DepreciationDetailDO::getSpaceName, reqVO.getSpaceName())
                .eqIfPresent(DepreciationDetailDO::getBrand, reqVO.getBrand())
                .eqIfPresent(DepreciationDetailDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(DepreciationDetailDO::getLowerValue, reqVO.getLowerValue())
                .eqIfPresent(DepreciationDetailDO::getDepreciationValue, reqVO.getDepreciationValue())
                .eqIfPresent(DepreciationDetailDO::getRate, reqVO.getRate())
                .eqIfPresent(DepreciationDetailDO::getResidualValue, reqVO.getResidualValue())
                .eqIfPresent(DepreciationDetailDO::getUsageMonth, reqVO.getUsageMonth())
                .betweenIfPresent(DepreciationDetailDO::getDepreciationTime, reqVO.getDepreciationTime())
                .eqIfPresent(DepreciationDetailDO::getOriginalValue, reqVO.getOriginalValue())
                .eqIfPresent(DepreciationDetailDO::getLatestValue, reqVO.getLatestValue())
                .betweenIfPresent(DepreciationDetailDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DepreciationDetailDO::getRemainingMonths, reqVO.getRemainingMonths())
                .orderByDesc(DepreciationDetailDO::getId));
    }

    default List<DepreciationDetailDO> selectAllList(DepreciationDetailPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DepreciationDetailDO>()
                .eqIfPresent(DepreciationDetailDO::getCode, reqVO.getCode())
                .eqIfPresent(DepreciationDetailDO::getAccountId, reqVO.getAccountId())
                .eqIfPresent(DepreciationDetailDO::getAccountCode, reqVO.getAccountCode())
                .likeIfPresent(DepreciationDetailDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(DepreciationDetailDO::getAccountCategoryId, reqVO.getAccountCategoryId())
                .likeIfPresent(DepreciationDetailDO::getAccountCategoryName, reqVO.getAccountCategoryName())
                .eqIfPresent(DepreciationDetailDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(DepreciationDetailDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(DepreciationDetailDO::getType, reqVO.getType())
                .eqIfPresent(DepreciationDetailDO::getSpaceId, reqVO.getSpaceId())
                .likeIfPresent(DepreciationDetailDO::getSpaceName, reqVO.getSpaceName())
                .eqIfPresent(DepreciationDetailDO::getBrand, reqVO.getBrand())
                .eqIfPresent(DepreciationDetailDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(DepreciationDetailDO::getLowerValue, reqVO.getLowerValue())
                .eqIfPresent(DepreciationDetailDO::getDepreciationValue, reqVO.getDepreciationValue())
                .eqIfPresent(DepreciationDetailDO::getRate, reqVO.getRate())
                .eqIfPresent(DepreciationDetailDO::getResidualValue, reqVO.getResidualValue())
                .eqIfPresent(DepreciationDetailDO::getUsageMonth, reqVO.getUsageMonth())
                .betweenIfPresent(DepreciationDetailDO::getDepreciationTime, reqVO.getDepreciationTime())
                .eqIfPresent(DepreciationDetailDO::getOriginalValue, reqVO.getOriginalValue())
                .eqIfPresent(DepreciationDetailDO::getLatestValue, reqVO.getLatestValue())
                .betweenIfPresent(DepreciationDetailDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(DepreciationDetailDO::getRemainingMonths, reqVO.getRemainingMonths())
            .orderByDesc(DepreciationDetailDO::getId));
    }

    List<DepreciationDetailDO> selectLatestResidualValue(
            @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
}