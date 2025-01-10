package com.sn.platform.module.building.dal.mysql.accountmaintenance;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.accountmaintenance.vo.AccountMaintenancePageReqVO;
import com.sn.platform.module.building.dal.dataobject.accountmaintenance.AccountMaintenanceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产维保 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface AccountMaintenanceMapper extends BaseMapperX<AccountMaintenanceDO> {

    default PageResult<AccountMaintenanceDO> selectPage(AccountMaintenancePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AccountMaintenanceDO>()
                .eqIfPresent(AccountMaintenanceDO::getCode, reqVO.getCode())
                .likeIfPresent(AccountMaintenanceDO::getReportName, reqVO.getReportName())
                .eqIfPresent(AccountMaintenanceDO::getMobile, reqVO.getMobile())
                .eqIfPresent(AccountMaintenanceDO::getAccountId, reqVO.getAccountId())
                .likeIfPresent(AccountMaintenanceDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(AccountMaintenanceDO::getAccountCode, reqVO.getAccountCode())
                .eqIfPresent(AccountMaintenanceDO::getAccountSpaceId, reqVO.getAccountSpaceId())
                .likeIfPresent(AccountMaintenanceDO::getAccountSpaceName, reqVO.getAccountSpaceName())
                .eqIfPresent(AccountMaintenanceDO::getBrand, reqVO.getBrand())
                .eqIfPresent(AccountMaintenanceDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(AccountMaintenanceDO::getAccountDeptId, reqVO.getAccountDeptId())
                .likeIfPresent(AccountMaintenanceDO::getAccountDeptName, reqVO.getAccountDeptName())
                .eqIfPresent(AccountMaintenanceDO::getMaintainerId, reqVO.getMaintainerId())
                .likeIfPresent(AccountMaintenanceDO::getMaintainerName, reqVO.getMaintainerName())
                .eqIfPresent(AccountMaintenanceDO::getMaintainerDeptId, reqVO.getMaintainerDeptId())
                .likeIfPresent(AccountMaintenanceDO::getMaintainerDeptName, reqVO.getMaintainerDeptName())
                .eqIfPresent(AccountMaintenanceDO::getMaintainerMobile, reqVO.getMaintainerMobile())
                .eqIfPresent(AccountMaintenanceDO::getResultDescription, reqVO.getResultDescription())
                .eqIfPresent(AccountMaintenanceDO::getResultPics, reqVO.getResultPics())
                .betweenIfPresent(AccountMaintenanceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AccountMaintenanceDO::getReportId, reqVO.getReportId())
                .eqIfPresent(AccountMaintenanceDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AccountMaintenanceDO::getReqPics, reqVO.getReqPics())
                .eqIfPresent(AccountMaintenanceDO::getApprover, reqVO.getApprover())
                .likeIfPresent(AccountMaintenanceDO::getApproverName, reqVO.getApproverName())
                .eqIfPresent(AccountMaintenanceDO::getApproveRemarks, reqVO.getApproveRemarks())
                .eqIfPresent(AccountMaintenanceDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AccountMaintenanceDO::getApproveResult, reqVO.getApproveResult())
                .betweenIfPresent(AccountMaintenanceDO::getApproveTime, reqVO.getApproveTime())
                .betweenIfPresent(AccountMaintenanceDO::getReportTime, reqVO.getReportTime())
                .eqIfPresent(AccountMaintenanceDO::getAccountConfigId, reqVO.getAccountConfigId())
                .likeIfPresent(AccountMaintenanceDO::getAccountConfigName, reqVO.getAccountConfigName())
                .orderByDesc(AccountMaintenanceDO::getId));
    }

    default List<AccountMaintenanceDO> selectAllList(AccountMaintenancePageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AccountMaintenanceDO>()
                .eqIfPresent(AccountMaintenanceDO::getCode, reqVO.getCode())
                .likeIfPresent(AccountMaintenanceDO::getReportName, reqVO.getReportName())
                .eqIfPresent(AccountMaintenanceDO::getMobile, reqVO.getMobile())
                .eqIfPresent(AccountMaintenanceDO::getAccountId, reqVO.getAccountId())
                .likeIfPresent(AccountMaintenanceDO::getAccountName, reqVO.getAccountName())
                .eqIfPresent(AccountMaintenanceDO::getAccountCode, reqVO.getAccountCode())
                .eqIfPresent(AccountMaintenanceDO::getAccountSpaceId, reqVO.getAccountSpaceId())
                .likeIfPresent(AccountMaintenanceDO::getAccountSpaceName, reqVO.getAccountSpaceName())
                .eqIfPresent(AccountMaintenanceDO::getBrand, reqVO.getBrand())
                .eqIfPresent(AccountMaintenanceDO::getSpecificationModel, reqVO.getSpecificationModel())
                .eqIfPresent(AccountMaintenanceDO::getAccountDeptId, reqVO.getAccountDeptId())
                .likeIfPresent(AccountMaintenanceDO::getAccountDeptName, reqVO.getAccountDeptName())
                .eqIfPresent(AccountMaintenanceDO::getMaintainerId, reqVO.getMaintainerId())
                .likeIfPresent(AccountMaintenanceDO::getMaintainerName, reqVO.getMaintainerName())
                .eqIfPresent(AccountMaintenanceDO::getMaintainerDeptId, reqVO.getMaintainerDeptId())
                .likeIfPresent(AccountMaintenanceDO::getMaintainerDeptName, reqVO.getMaintainerDeptName())
                .eqIfPresent(AccountMaintenanceDO::getMaintainerMobile, reqVO.getMaintainerMobile())
                .eqIfPresent(AccountMaintenanceDO::getResultDescription, reqVO.getResultDescription())
                .eqIfPresent(AccountMaintenanceDO::getResultPics, reqVO.getResultPics())
                .betweenIfPresent(AccountMaintenanceDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AccountMaintenanceDO::getReportId, reqVO.getReportId())
                .eqIfPresent(AccountMaintenanceDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AccountMaintenanceDO::getReqPics, reqVO.getReqPics())
                .eqIfPresent(AccountMaintenanceDO::getApprover, reqVO.getApprover())
                .likeIfPresent(AccountMaintenanceDO::getApproverName, reqVO.getApproverName())
                .eqIfPresent(AccountMaintenanceDO::getApproveRemarks, reqVO.getApproveRemarks())
                .eqIfPresent(AccountMaintenanceDO::getStatus, reqVO.getStatus())
                .eqIfPresent(AccountMaintenanceDO::getApproveResult, reqVO.getApproveResult())
                .betweenIfPresent(AccountMaintenanceDO::getApproveTime, reqVO.getApproveTime())
                .betweenIfPresent(AccountMaintenanceDO::getReportTime, reqVO.getReportTime())
                .eqIfPresent(AccountMaintenanceDO::getAccountConfigId, reqVO.getAccountConfigId())
                .likeIfPresent(AccountMaintenanceDO::getAccountConfigName, reqVO.getAccountConfigName())
                .orderByDesc(AccountMaintenanceDO::getId));
    }
}