package com.sn.platform.module.building.dal.mysql.purchase;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.building.dal.dataobject.purchase.PurchaseDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.building.controller.admin.purchase.vo.*;

/**
 * 采购 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface PurchaseMapper extends BaseMapperX<PurchaseDO> {

    default PageResult<PurchaseDO> selectPage(PurchasePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PurchaseDO>()
                .eqIfPresent(PurchaseDO::getPurchaseNumber, reqVO.getPurchaseNumber())
                .eqIfPresent(PurchaseDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(PurchaseDO::getAmount, reqVO.getAmount())
                .eqIfPresent(PurchaseDO::getApplicantId, reqVO.getApplicantId())
                .likeIfPresent(PurchaseDO::getApplicantName, reqVO.getApplicantName())
                .eqIfPresent(PurchaseDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(PurchaseDO::getApplyTime, reqVO.getApplyTime())
                .eqIfPresent(PurchaseDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PurchaseDO::getApproverId, reqVO.getApproverId())
                .likeIfPresent(PurchaseDO::getApproverName, reqVO.getApproverName())
                .eqIfPresent(PurchaseDO::getResult, reqVO.getResult())
                .betweenIfPresent(PurchaseDO::getApproveTime, reqVO.getApproveTime())
                .betweenIfPresent(PurchaseDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PurchaseDO::getId));
    }

    default List<PurchaseDO> selectAllList(PurchasePageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<PurchaseDO>()
                .eqIfPresent(PurchaseDO::getPurchaseNumber, reqVO.getPurchaseNumber())
                .eqIfPresent(PurchaseDO::getQuantity, reqVO.getQuantity())
                .eqIfPresent(PurchaseDO::getAmount, reqVO.getAmount())
                .eqIfPresent(PurchaseDO::getApplicantId, reqVO.getApplicantId())
                .likeIfPresent(PurchaseDO::getApplicantName, reqVO.getApplicantName())
                .eqIfPresent(PurchaseDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(PurchaseDO::getApplyTime, reqVO.getApplyTime())
                .eqIfPresent(PurchaseDO::getStatus, reqVO.getStatus())
                .eqIfPresent(PurchaseDO::getApproverId, reqVO.getApproverId())
                .likeIfPresent(PurchaseDO::getApproverName, reqVO.getApproverName())
                .eqIfPresent(PurchaseDO::getResult, reqVO.getResult())
                .betweenIfPresent(PurchaseDO::getApproveTime, reqVO.getApproveTime())
                .betweenIfPresent(PurchaseDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(PurchaseDO::getId));
    }

}