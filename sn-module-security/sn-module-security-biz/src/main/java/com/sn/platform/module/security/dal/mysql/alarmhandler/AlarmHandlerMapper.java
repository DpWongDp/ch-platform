package com.sn.platform.module.security.dal.mysql.alarmhandler;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.security.dal.dataobject.alarmhandler.AlarmHandlerDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.security.controller.admin.alarmhandler.vo.*;

/**
 * 告警处理人 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface AlarmHandlerMapper extends BaseMapperX<AlarmHandlerDO> {

    default PageResult<AlarmHandlerDO> selectPage(AlarmHandlerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmHandlerDO>()
                .eqIfPresent(AlarmHandlerDO::getUserId, reqVO.getUserId())
                .likeIfPresent(AlarmHandlerDO::getNickname, reqVO.getNickname())
                .eqIfPresent(AlarmHandlerDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(AlarmHandlerDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(AlarmHandlerDO::getMobile, reqVO.getMobile())
                .eqIfPresent(AlarmHandlerDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AlarmHandlerDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AlarmHandlerDO::getId));
    }

    default List<AlarmHandlerDO> selectAllList(AlarmHandlerPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AlarmHandlerDO>()
                .eqIfPresent(AlarmHandlerDO::getUserId, reqVO.getUserId())
                .likeIfPresent(AlarmHandlerDO::getNickname, reqVO.getNickname())
                .eqIfPresent(AlarmHandlerDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(AlarmHandlerDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(AlarmHandlerDO::getMobile, reqVO.getMobile())
                .eqIfPresent(AlarmHandlerDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AlarmHandlerDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(AlarmHandlerDO::getId));
    }

}