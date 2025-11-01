package com.sn.platform.module.building.dal.mysql.account;

import cn.hutool.core.collection.CollUtil;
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

import java.util.ArrayList;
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
        //状态处理
        List<Integer> statusList = new ArrayList<>();
        if (StrUtil.isNotBlank(reqVO.getStatus())) {
            //多个状态通过一个字符串入参,例：“1,2,3”
            //状态拼接
            String status = reqVO.getStatus();
            List<String> stringList = StrUtil.split(status, StrUtil.COMMA);
            if (CollUtil.isNotEmpty(stringList)){
                statusList = stringList.stream().map(Integer::parseInt).toList();
            }
        }else{
            //其他情况
            //1、申请报废的待选资产状态
            if (reqVO.getIsScrap()){
                //已登记
                statusList.add(DictTypeConstants.PROPERTY_USE_LEAVE_STATUS);
                //闲置中
                statusList.add(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                //在用中
                statusList.add(DictTypeConstants.PROPERTY_USE_INSTALL_STATUS);
                //维修中
                statusList.add(DictTypeConstants.PROPERTY_USE_IN_USE_STATUS);
            }
            //2、申请报丢的待选资产状态
            if (reqVO.getIsReportLoss()){
                //已登记
                statusList.add(DictTypeConstants.PROPERTY_USE_LEAVE_STATUS);
                //闲置中
                statusList.add(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                //在用中
                statusList.add(DictTypeConstants.PROPERTY_USE_INSTALL_STATUS);
                //已报废
                statusList.add(DictTypeConstants.PROPERTY_USE_SCRAPPED_STATUS);
            }
        }
        //将状态列表设置到查询条件中
        if (CollUtil.isNotEmpty(statusList)){
            queryWrapperX.in(AccountDO::getStatus, statusList);
        }

        return selectPage(reqVO, queryWrapperX
                .eqIfPresent(AccountDO::getPropertyCode, reqVO.getPropertyCode())
                .eqIfPresent(AccountDO::getPropertyTypeId, reqVO.getPropertyTypeId())
                .likeIfPresent(AccountDO::getPropertyName, reqVO.getPropertyName())
                .eqIfPresent(AccountDO::getStoreStatus, reqVO.getStoreStatus())
                .eqIfPresent(AccountDO::getSpaceId, reqVO.getSpaceId())
                .likeIfPresent(AccountDO::getSpaceName, reqVO.getSpaceName())
                .likeIfPresent(AccountDO::getSupplier, reqVO.getSupplier())
                .likeIfPresent(AccountDO::getManufacturer, reqVO.getManufacturer())
                .likeIfPresent(AccountDO::getSparePartNumber, reqVO.getSparePartNumber())
                .likeIfPresent(AccountDO::getStorehouseName, reqVO.getStorehouseName())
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
                .inIfPresent(AccountDO::getPropertyTypeId, reqVO.getCategoryIdList())
                .orderByDesc(AccountDO::getId)
                .eq(reqVO.getIsTransfer(), AccountDO::getStatus, DictTypeConstants.PROPERTY_USE_SCRAPPED_STATUS)
                .or(reqVO.getIsTransfer())
                .eq(reqVO.getIsTransfer(), AccountDO::getStatus, DictTypeConstants.PROPERTY_USE_IN_STATUS)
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
        //状态处理
        List<Integer> statusList = new ArrayList<>();
        if (StrUtil.isNotBlank(reqVO.getStatus())) {
            //多个状态通过一个字符串入参,例：“1,2,3”
            //状态拼接
            String status = reqVO.getStatus();
            List<String> stringList = StrUtil.split(status, StrUtil.COMMA);
            if (CollUtil.isNotEmpty(stringList)){
                statusList = stringList.stream().map(Integer::parseInt).toList();
            }
        }
        //将状态列表设置到查询条件中
        if (CollUtil.isNotEmpty(statusList)){
            lqw.in(AccountDO::getStatus, statusList);
        }
        //其他过滤条件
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
        if (reqVO.getPropertyTypeId() != null) {
            lqw.eq(AccountDO::getPropertyTypeId, reqVO.getPropertyTypeId());
        }
        if (CollUtil.isNotEmpty(reqVO.getCategoryIdList())){
            lqw.in(AccountDO::getPropertyTypeId, reqVO.getCategoryIdList());
        }
        lqw.like(StrUtil.isNotBlank(reqVO.getSupplier()), AccountDO::getSupplier, reqVO.getSupplier());
        lqw.like(StrUtil.isNotBlank(reqVO.getManufacturer()), AccountDO::getManufacturer, reqVO.getManufacturer());
        lqw.like(StrUtil.isNotBlank(reqVO.getSparePartNumber()), AccountDO::getSparePartNumber, reqVO.getSparePartNumber());
        lqw.like(StrUtil.isNotBlank(reqVO.getStorehouseName()), AccountDO::getStorehouseName, reqVO.getStorehouseName());
        return selectList(lqw);
    }

    AccountRespVO selectAccountRespVO(@Param("id") Long id);

    /**
     * 查询已经被逻辑删除的资产
     * @param id 资产id
     * @return 资产信息
     */
    AccountDO selectAccountDODeleted(@Param("id") Long id);

    /**
     * 根据资产编码查找资产信息
     * @param propertyCode 资产编码
     * @return 资产信息
     */
    default AccountDO selectByPropertyCode(String propertyCode) {
        if (StrUtil.isBlank(propertyCode)) {
            return null;
        }
        return selectOne(new LambdaQueryWrapperX<AccountDO>()
                .eq(AccountDO::getPropertyCode, propertyCode)
                .last("LIMIT 1"));
    }

    /**
     * 根据userNumber获取资产轨迹信息
     * @param userNumber userNumber
     * @return 资产列表
     */
    List<AccountRespVO> selectByUseNumber(@Param("userNumber") String userNumber);


    List<AccountDO> selectBackAccountByLend(@Param("lendId") String lendId);

}