package com.sn.platform.module.security.dal.mysql.blacklistwhitelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistExportReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistPageReqVO;
import com.sn.platform.module.security.dal.dataobject.blacklistwhitelist.BlacklistWhitelistDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 黑白名单管理 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface BlacklistWhitelistMapper extends BaseMapperX<BlacklistWhitelistDO> {

    default PageResult<BlacklistWhitelistDO> selectPage(BlacklistWhitelistPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BlacklistWhitelistDO>()
                .eqIfPresent(BlacklistWhitelistDO::getPhotoUrl, reqVO.getPhotoUrl())
                .likeIfPresent(BlacklistWhitelistDO::getGroupName, reqVO.getGroupName())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmEventCode, reqVO.getAlarmEventCode())
                .likeIfPresent(BlacklistWhitelistDO::getAlarmEventName, reqVO.getAlarmEventName())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmType, reqVO.getAlarmType())
                .likeIfPresent(BlacklistWhitelistDO::getAlarmTypeName, reqVO.getAlarmTypeName())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmRecordId, reqVO.getAlarmRecordId())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmEventId, reqVO.getAlarmEventId())
                .likeIfPresent(BlacklistWhitelistDO::getName, reqVO.getName())
                .eqIfPresent(BlacklistWhitelistDO::getGender, reqVO.getGender())
                .eqIfPresent(BlacklistWhitelistDO::getPhone, reqVO.getPhone())
                .eqIfPresent(BlacklistWhitelistDO::getIdCardType, reqVO.getIdCardType())
                .eqIfPresent(BlacklistWhitelistDO::getIdCard, reqVO.getIdCard())
                .eqIfPresent(BlacklistWhitelistDO::getWorkUnit, reqVO.getWorkUnit())
                .eqIfPresent(BlacklistWhitelistDO::getDept, reqVO.getDept())
                .eqIfPresent(BlacklistWhitelistDO::getJob, reqVO.getJob())
                .betweenIfPresent(BlacklistWhitelistDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BlacklistWhitelistDO::getId));
    }

    default List<BlacklistWhitelistDO> selectList(BlacklistWhitelistExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<BlacklistWhitelistDO>()
                .eqIfPresent(BlacklistWhitelistDO::getPhotoUrl, reqVO.getPhotoUrl())
                .likeIfPresent(BlacklistWhitelistDO::getGroupName, reqVO.getGroupName())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmEventCode, reqVO.getAlarmEventCode())
                .likeIfPresent(BlacklistWhitelistDO::getAlarmEventName, reqVO.getAlarmEventName())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmType, reqVO.getAlarmType())
                .likeIfPresent(BlacklistWhitelistDO::getAlarmTypeName, reqVO.getAlarmTypeName())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmRecordId, reqVO.getAlarmRecordId())
                .eqIfPresent(BlacklistWhitelistDO::getAlarmEventId, reqVO.getAlarmEventId())
                .likeIfPresent(BlacklistWhitelistDO::getName, reqVO.getName())
                .eqIfPresent(BlacklistWhitelistDO::getGender, reqVO.getGender())
                .eqIfPresent(BlacklistWhitelistDO::getPhone, reqVO.getPhone())
                .eqIfPresent(BlacklistWhitelistDO::getIdCardType, reqVO.getIdCardType())
                .eqIfPresent(BlacklistWhitelistDO::getIdCard, reqVO.getIdCard())
                .eqIfPresent(BlacklistWhitelistDO::getWorkUnit, reqVO.getWorkUnit())
                .eqIfPresent(BlacklistWhitelistDO::getDept, reqVO.getDept())
                .eqIfPresent(BlacklistWhitelistDO::getJob, reqVO.getJob())
                .betweenIfPresent(BlacklistWhitelistDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BlacklistWhitelistDO::getId));
    }

}
