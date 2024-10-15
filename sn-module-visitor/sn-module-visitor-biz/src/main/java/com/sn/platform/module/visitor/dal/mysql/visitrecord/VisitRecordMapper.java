package com.sn.platform.module.visitor.dal.mysql.visitrecord;

import java.util.*;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.visitor.dal.dataobject.visitrecord.VisitRecordDO;
import org.apache.ibatis.annotations.Mapper;
import com.sn.platform.module.visitor.controller.admin.visitrecord.vo.*;

/**
 * 访客到访记录 Mapper
 *
 * @author 系统管理员
 */
@Mapper
public interface VisitRecordMapper extends BaseMapperX<VisitRecordDO> {

    default PageResult<VisitRecordDO> selectPage(VisitRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VisitRecordDO>()
                .eqIfPresent(VisitRecordDO::getAppointmentId, reqVO.getAppointmentId())
                .eqIfPresent(VisitRecordDO::getPassAddress, reqVO.getPassAddress())
                .betweenIfPresent(VisitRecordDO::getPassTime, reqVO.getPassTime())
                .betweenIfPresent(VisitRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VisitRecordDO::getId));
    }

    default List<VisitRecordDO> selectAllList(VisitRecordPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<VisitRecordDO>()
                .eqIfPresent(VisitRecordDO::getAppointmentId, reqVO.getAppointmentId())
                .eqIfPresent(VisitRecordDO::getPassAddress, reqVO.getPassAddress())
                .betweenIfPresent(VisitRecordDO::getPassTime, reqVO.getPassTime())
                .betweenIfPresent(VisitRecordDO::getCreateTime, reqVO.getCreateTime())
            .orderByDesc(VisitRecordDO::getId));
    }

}