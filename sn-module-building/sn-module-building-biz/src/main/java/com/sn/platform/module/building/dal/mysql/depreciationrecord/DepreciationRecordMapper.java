package com.sn.platform.module.building.dal.mysql.depreciationrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordPageReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产折旧处置记录 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DepreciationRecordMapper extends BaseMapperX<DepreciationRecordDO> {

    default PageResult<DepreciationRecordDO> selectPage(DepreciationRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DepreciationRecordDO>()
                .eqIfPresent(DepreciationRecordDO::getCode, reqVO.getCode())
                .eqIfPresent(DepreciationRecordDO::getTotal, reqVO.getTotal())
                .eqIfPresent(DepreciationRecordDO::getReason, reqVO.getReason())
                .eqIfPresent(DepreciationRecordDO::getRegistrant, reqVO.getRegistrant())
                .betweenIfPresent(DepreciationRecordDO::getRegisterTime, reqVO.getRegisterTime())
                .eqIfPresent(DepreciationRecordDO::getStatus, reqVO.getStatus())
                .eqIfPresent(DepreciationRecordDO::getApprover, reqVO.getApprover())
                .likeIfPresent(DepreciationRecordDO::getApproverName, reqVO.getApproverName())
                .betweenIfPresent(DepreciationRecordDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(DepreciationRecordDO::getApproveTime, reqVO.getApproveTime())
                .orderByDesc(DepreciationRecordDO::getId));
    }

    default List<DepreciationRecordDO> selectAllList(DepreciationRecordPageReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DepreciationRecordDO>()
                .eqIfPresent(DepreciationRecordDO::getCode, reqVO.getCode())
                .eqIfPresent(DepreciationRecordDO::getTotal, reqVO.getTotal())
                .eqIfPresent(DepreciationRecordDO::getReason, reqVO.getReason())
                .eqIfPresent(DepreciationRecordDO::getRegistrant, reqVO.getRegistrant())
                .betweenIfPresent(DepreciationRecordDO::getRegisterTime, reqVO.getRegisterTime())
                .eqIfPresent(DepreciationRecordDO::getStatus, reqVO.getStatus())
                .eqIfPresent(DepreciationRecordDO::getApprover, reqVO.getApprover())
                .likeIfPresent(DepreciationRecordDO::getApproverName, reqVO.getApproverName())
                .betweenIfPresent(DepreciationRecordDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(DepreciationRecordDO::getApproveTime, reqVO.getApproveTime())
            .orderByDesc(DepreciationRecordDO::getId));
    }

}