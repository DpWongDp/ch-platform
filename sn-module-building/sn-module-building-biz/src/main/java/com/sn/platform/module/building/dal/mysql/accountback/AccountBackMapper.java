package com.sn.platform.module.building.dal.mysql.accountback;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.building.dal.dataobject.accountback.AccountBackDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.building.controller.admin.accountback.vo.*;

/**
 * 资产归还 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface AccountBackMapper extends BaseMapperX<AccountBackDO> {

    default PageResult<AccountBackDO> selectPage(AccountBackPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AccountBackDO>()
                .eqIfPresent(AccountBackDO::getCode, reqVO.getCode())
                .eqIfPresent(AccountBackDO::getLendId, reqVO.getLendId())
                .eqIfPresent(AccountBackDO::getTotal, reqVO.getTotal())
                .eqIfPresent(AccountBackDO::getRegistrant, reqVO.getRegistrant())
                .likeIfPresent(AccountBackDO::getRegistrantName, reqVO.getRegistrantName())
                .betweenIfPresent(AccountBackDO::getRegistrationTime, reqVO.getRegistrationTime())
                .eqIfPresent(AccountBackDO::getRecipient, reqVO.getRecipient())
                .likeIfPresent(AccountBackDO::getRecipientName, reqVO.getRecipientName())
                .eqIfPresent(AccountBackDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AccountBackDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AccountBackDO::getId));
    }

    default List<AccountBackDO> selectAllList(AccountBackPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AccountBackDO>()
                .eqIfPresent(AccountBackDO::getCode, reqVO.getCode())
                .eqIfPresent(AccountBackDO::getLendId, reqVO.getLendId())
                .eqIfPresent(AccountBackDO::getTotal, reqVO.getTotal())
                .eqIfPresent(AccountBackDO::getRegistrant, reqVO.getRegistrant())
                .likeIfPresent(AccountBackDO::getRegistrantName, reqVO.getRegistrantName())
                .betweenIfPresent(AccountBackDO::getRegistrationTime, reqVO.getRegistrationTime())
                .eqIfPresent(AccountBackDO::getRecipient, reqVO.getRecipient())
                .likeIfPresent(AccountBackDO::getRecipientName, reqVO.getRecipientName())
                .eqIfPresent(AccountBackDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AccountBackDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(AccountBackDO::getId));
    }

}