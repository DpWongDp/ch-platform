package com.sn.platform.module.maintenance.dal.mysql.overtimeremindconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.overtimeremindconfig.vo.OvertimeRemindConfigPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.overtimeremindconfig.OvertimeRemindConfigDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 工单超时配置 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface OvertimeRemindConfigMapper extends BaseMapperX<OvertimeRemindConfigDO> {

    default PageResult<OvertimeRemindConfigDO> selectPage(OvertimeRemindConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OvertimeRemindConfigDO>()
                .likeIfPresent(OvertimeRemindConfigDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(OvertimeRemindConfigDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(OvertimeRemindConfigDO::getRemindTime, reqVO.getRemindTime())
                .betweenIfPresent(OvertimeRemindConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OvertimeRemindConfigDO::getId));
    }

    default List<OvertimeRemindConfigDO> selectAllList(OvertimeRemindConfigPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OvertimeRemindConfigDO>()
                .likeIfPresent(OvertimeRemindConfigDO::getOrderName, reqVO.getOrderName())
                .eqIfPresent(OvertimeRemindConfigDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(OvertimeRemindConfigDO::getRemindTime, reqVO.getRemindTime())
                .betweenIfPresent(OvertimeRemindConfigDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(OvertimeRemindConfigDO::getId));
    }

}