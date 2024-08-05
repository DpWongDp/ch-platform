package com.sn.platform.module.risk.dal.mysql.inspectsignin;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectsignin.InspectSignInDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 检查人员签到 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface InspectSignInMapper extends BaseMapperX<InspectSignInDO> {

    default PageResult<InspectSignInDO> selectPage(InspectSignInPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InspectSignInDO>()
                .eqIfPresent(InspectSignInDO::getRecordId, reqVO.getRecordId())
                .likeIfPresent(InspectSignInDO::getRecordName, reqVO.getRecordName())
                .eqIfPresent(InspectSignInDO::getType, reqVO.getType())
                .eqIfPresent(InspectSignInDO::getInspectorId, reqVO.getInspectorId())
                .likeIfPresent(InspectSignInDO::getInspectorName, reqVO.getInspectorName())
                .eqIfPresent(InspectSignInDO::getSignInPic, reqVO.getSignInPic())
                .betweenIfPresent(InspectSignInDO::getSignInTime, reqVO.getSignInTime())
                .betweenIfPresent(InspectSignInDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(InspectSignInDO::getId));
    }

    default List<InspectSignInDO> selectList(InspectSignInExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<InspectSignInDO>()
                .eqIfPresent(InspectSignInDO::getRecordId, reqVO.getRecordId())
                .likeIfPresent(InspectSignInDO::getRecordName, reqVO.getRecordName())
                .eqIfPresent(InspectSignInDO::getType, reqVO.getType())
                .eqIfPresent(InspectSignInDO::getInspectorId, reqVO.getInspectorId())
                .likeIfPresent(InspectSignInDO::getInspectorName, reqVO.getInspectorName())
                .eqIfPresent(InspectSignInDO::getSignInPic, reqVO.getSignInPic())
                .betweenIfPresent(InspectSignInDO::getSignInTime, reqVO.getSignInTime())
                .betweenIfPresent(InspectSignInDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(InspectSignInDO::getId));
    }

}
