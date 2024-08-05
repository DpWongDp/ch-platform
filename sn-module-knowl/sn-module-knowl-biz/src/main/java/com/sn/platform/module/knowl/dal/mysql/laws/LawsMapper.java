package com.sn.platform.module.knowl.dal.mysql.laws;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsExportReqVO;
import com.sn.platform.module.knowl.controller.admin.laws.vo.LawsPageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.laws.LawsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全知识法规库 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface LawsMapper extends BaseMapperX<LawsDO> {

    default PageResult<LawsDO> selectPage(LawsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LawsDO>()
                .eqIfPresent(LawsDO::getState, reqVO.getState())
                .betweenIfPresent(LawsDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LawsDO::getAttachCode, reqVO.getAttachCode())
                .likeIfPresent(LawsDO::getAttachName, reqVO.getAttachName())
                .betweenIfPresent(LawsDO::getIssuedTime, reqVO.getIssuedTime())
                .betweenIfPresent(LawsDO::getEffectiveTime, reqVO.getEffectiveTime())
                .eqIfPresent(LawsDO::getIssuedUnit, reqVO.getIssuedUnit())
                .eqIfPresent(LawsDO::getPotencyLevel, reqVO.getPotencyLevel())
                .eqIfPresent(LawsDO::getFileUrl, reqVO.getFileUrl())
                .orderByDesc(LawsDO::getId));
    }

    default List<LawsDO> selectList(LawsExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<LawsDO>()
                .eqIfPresent(LawsDO::getState, reqVO.getState())
                .betweenIfPresent(LawsDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(LawsDO::getAttachCode, reqVO.getAttachCode())
                .likeIfPresent(LawsDO::getAttachName, reqVO.getAttachName())
                .betweenIfPresent(LawsDO::getIssuedTime, reqVO.getIssuedTime())
                .betweenIfPresent(LawsDO::getEffectiveTime, reqVO.getEffectiveTime())
                .eqIfPresent(LawsDO::getIssuedUnit, reqVO.getIssuedUnit())
                .eqIfPresent(LawsDO::getPotencyLevel, reqVO.getPotencyLevel())
                .eqIfPresent(LawsDO::getFileUrl, reqVO.getFileUrl())
                .orderByDesc(LawsDO::getId));
    }

}
