package com.sn.platform.module.building.dal.mysql.account;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.account.vo.AccountPageReqVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.enums.DictTypeConstants;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.bouncycastle.util.Arrays;

import java.util.List;

/**
 * 资产台账管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface AccountMapper extends BaseMapperX<AccountDO> {

    default PageResult<AccountDO> selectPage(AccountPageReqVO reqVO) {
        LambdaQueryWrapperX<AccountDO> queryWrapperX = new LambdaQueryWrapperX<>();
        if (ObjectUtil.isNotNull(reqVO.getStatus())){
            //状态拼接
            String status = reqVO.getStatus();
            int[] statusArray = StrUtil.splitToInt(status, StrUtil.COMMA);
            if (!Arrays.isNullOrEmpty(statusArray)){
                queryWrapperX.eq(AccountDO::getStatus, List.of(statusArray));
            }
        }
        return selectPage(reqVO, queryWrapperX
                .eqIfPresent(AccountDO::getPropertyCode, reqVO.getPropertyCode())
                .eqIfPresent(AccountDO::getPropertyTypeId, reqVO.getPropertyTypeId())
                .likeIfPresent(AccountDO::getPropertyName, reqVO.getPropertyName())
                .eqIfPresent(AccountDO::getStoreStatus, reqVO.getStoreStatus())
                .eqIfPresent(AccountDO::getSpaceId, reqVO.getSpaceId())
                .likeIfPresent(AccountDO::getSpaceName, reqVO.getSpaceName())
                .likeIfPresent(AccountDO::getConfigName, reqVO.getConfigName())
                .eqIfPresent(AccountDO::getOriginalValue, reqVO.getOriginalValue())
                .betweenIfPresent(AccountDO::getPurchaseTime, reqVO.getPurchaseTime())
                .eqIfPresent(AccountDO::getWarrantyTime, reqVO.getWarrantyTime())
                .eqIfPresent(AccountDO::getLowerSalvageValue, reqVO.getLowerSalvageValue())
                .eqIfPresent(AccountDO::getAmortizationTime, reqVO.getAmortizationTime())
                .eqIfPresent(AccountDO::getPropertyLabelId, reqVO.getPropertyLabelId())
                .eqIfPresent(AccountDO::getPropertyPicture, reqVO.getPropertyPicture())
                .eqIfPresent(AccountDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AccountDO::getUserId, reqVO.getUserId())
                .eqIfPresent(AccountDO::getExecuteStatus, reqVO.getExecuteStatus())
                .eqIfPresent(AccountDO::getUserDeptId, reqVO.getUserDeptId())
                .eqIfPresent(AccountDO::getNickname, reqVO.getNickname())
                .eqIfPresent(AccountDO::getUserName, reqVO.getUserName())
                .eqIfPresent(AccountDO::getRfidId, reqVO.getRfidId())
                .eqIfPresent(AccountDO::getCameraIds, reqVO.getCameraIds())
                .betweenIfPresent(AccountDO::getCreateTime, reqVO.getCreateTime())
                .inIfPresent(AccountDO::getPropertyTypeId, reqVO.getPropertyTypeIdList())
                .orderByDesc(AccountDO::getId)
                .eq(reqVO.getIsTransfer(), AccountDO::getStatus, DictTypeConstants.PROPERTY_USE_RESPORT_LOST_STATUS)
                .or(reqVO.getIsTransfer())
                .eq(reqVO.getIsTransfer(), AccountDO::getStatus, DictTypeConstants.PROPERTY_USE_IN_STATUS)
                .le(reqVO.getIsReportLoss(), AccountDO::getStatus, DictTypeConstants.PROPERTY_USE_IN_USE_SCRAPP_STATUS)
                .le(reqVO.getIsScrap(), AccountDO::getStatus, DictTypeConstants.PROPERTY_USE_RESPORT_LOST_STATUS)
                .isNotNull(reqVO.getIsBoundCamera(), AccountDO::getCameraIds)
                .isNotNull(reqVO.getIsBoundRfid(), AccountDO::getRfidId))
                ;
    }

    /**
     * 根据编号寻找资产信息
     */
    List<AccountDO> selectListByStoreId(String storeId);

    /**
     * 根据编号寻找资产信息
     */
    List<AccountDO> selectListByTriggerStoreId(String storeId);

    /**
     * 根据品类查询资产信息
     */
    List<AccountDO> selectListByRcategoryId(String rcategoryId);

    default List<AccountDO> selectListByReqVO(AccountPageReqVO reqVO) {
        LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotEmpty(reqVO.getNickname())) {
            lqw.eq(true, AccountDO::getNickname, reqVO.getNickname());
        }
        if (StringUtils.isNotEmpty(reqVO.getUserName())) {
            lqw.eq(true, AccountDO::getUserName, reqVO.getUserName());
        }
        if (StringUtils.isNotEmpty(reqVO.getSpaceName())) {
            lqw.like(AccountDO::getSpaceName, reqVO.getSpaceName());
        }
        if (StringUtils.isNotEmpty(reqVO.getPropertyName())) {
            lqw.like(AccountDO::getPropertyName, reqVO.getPropertyName());
        }
        if (reqVO.getUserDeptId() != null) {
            lqw.eq(AccountDO::getUserDeptId, reqVO.getUserDeptId());
        }
        if (reqVO.getStatus() != null) {
            lqw.eq(AccountDO::getStatus, reqVO.getStatus());
        }
        if (reqVO.getPropertyTypeId() != null) {
            lqw.eq(AccountDO::getPropertyTypeId, reqVO.getPropertyTypeId());
        }
        return selectList(lqw);
    }

    AccountRespVO selectAccountRespVO(@Param("id") Long id);
}