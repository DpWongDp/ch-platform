package com.sn.platform.module.building.dal.mysql.accountlend;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.accountlend.vo.AccountLendPageReqVO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 资产借调 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface AccountLendMapper extends BaseMapperX<AccountLendDO> {
    default PageResult<AccountLendDO> selectPage(AccountLendPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AccountLendDO>()
                .eqIfPresent(AccountLendDO::getCode, reqVO.getCode())
                .eqIfPresent(AccountLendDO::getRegistrant, reqVO.getRegistrant())
                .likeIfPresent(AccountLendDO::getRegistrantName, reqVO.getRegistrantName())
                .eqIfPresent(AccountLendDO::getTotal, reqVO.getTotal())
                .eqIfPresent(AccountLendDO::getLender, reqVO.getLender())
                .likeIfPresent(AccountLendDO::getLenderName, reqVO.getLenderName())
                .eqIfPresent(AccountLendDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AccountLendDO::getAuditor, reqVO.getAuditor())
                .likeIfPresent(AccountLendDO::getAuditName, reqVO.getAuditName())
                .betweenIfPresent(AccountLendDO::getRegistrationTime, reqVO.getRegistrationTime())
                .betweenIfPresent(AccountLendDO::getExpectedTime, reqVO.getExpectedTime())
                .eqIfPresent(AccountLendDO::getAccounts, reqVO.getAccounts())
                .betweenIfPresent(AccountLendDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AccountLendDO::getStatus, reqVO.getStatus())
                .orderByDesc(AccountLendDO::getId));
    }

    default List<AccountLendDO> selectAllList(AccountLendPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AccountLendDO>()
                .eqIfPresent(AccountLendDO::getCode, reqVO.getCode())
                .eqIfPresent(AccountLendDO::getRegistrant, reqVO.getRegistrant())
                .likeIfPresent(AccountLendDO::getRegistrantName, reqVO.getRegistrantName())
                .eqIfPresent(AccountLendDO::getTotal, reqVO.getTotal())
                .eqIfPresent(AccountLendDO::getLender, reqVO.getLender())
                .likeIfPresent(AccountLendDO::getLenderName, reqVO.getLenderName())
                .eqIfPresent(AccountLendDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(AccountLendDO::getAuditor, reqVO.getAuditor())
                .likeIfPresent(AccountLendDO::getAuditName, reqVO.getAuditName())
                .betweenIfPresent(AccountLendDO::getRegistrationTime, reqVO.getRegistrationTime())
                .betweenIfPresent(AccountLendDO::getExpectedTime, reqVO.getExpectedTime())
                .eqIfPresent(AccountLendDO::getAccounts, reqVO.getAccounts())
                .betweenIfPresent(AccountLendDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(AccountLendDO::getStatus, reqVO.getStatus())
                .orderByDesc(AccountLendDO::getId));
    }

    /**
     * 查询资产已借调未归还的列表
     *
     */
    IPage<AccountLendDO> selectPageWithoutBack(IPage<AccountLendPageReqVO> page, @Param("reqVO") AccountLendPageReqVO reqVO);
    List<AccountLendDO> selectListWithoutBack(@Param("reqVO") AccountLendPageReqVO reqVO);

}