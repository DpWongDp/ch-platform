package com.sn.platform.module.rules.dal.mysql.alarmtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeExportReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypePageReqVO;
import com.sn.platform.module.rules.dal.dataobject.alarmtype.AlarmTypeDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 规则告警类型 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface AlarmTypeMapper extends BaseMapperX<AlarmTypeDO> {

    default PageResult<AlarmTypeDO> selectPage(AlarmTypePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmTypeDO>()
                .eqIfPresent(AlarmTypeDO::getRuleAlarmType, reqVO.getRuleAlarmType())
                .eqIfPresent(AlarmTypeDO::getParentType, reqVO.getParentType())
                .eqIfPresent(AlarmTypeDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AlarmTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AlarmTypeDO::getId));
    }

    default List<AlarmTypeDO> selectList(AlarmTypeExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AlarmTypeDO>()
                .eqIfPresent(AlarmTypeDO::getRuleAlarmType, reqVO.getRuleAlarmType())
                .eqIfPresent(AlarmTypeDO::getParentType, reqVO.getParentType())
                .eqIfPresent(AlarmTypeDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(AlarmTypeDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AlarmTypeDO::getId));
    }

}
