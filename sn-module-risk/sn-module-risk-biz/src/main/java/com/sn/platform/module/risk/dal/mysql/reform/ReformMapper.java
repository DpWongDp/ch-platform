package com.sn.platform.module.risk.dal.mysql.reform;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformExportReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.reform.ReformDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 风险-隐患整改 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ReformMapper extends BaseMapperX<ReformDO> {

    default PageResult<ReformDO> selectPage(ReformPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReformDO>()
                .likeIfPresent(ReformDO::getName, reqVO.getName())
                .eqIfPresent(ReformDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(ReformDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(ReformDO::getReformId, reqVO.getReformId())
                .likeIfPresent(ReformDO::getReformName, reqVO.getReformName())
                .eqIfPresent(ReformDO::getAcceptanceId, reqVO.getAcceptanceId())
                .likeIfPresent(ReformDO::getAcceptanceName, reqVO.getAcceptanceName())
                .eqIfPresent(ReformDO::getReviewId, reqVO.getReviewId())
                .likeIfPresent(ReformDO::getReviewName, reqVO.getReviewName())
                .eqIfPresent(ReformDO::getTimeLimit, reqVO.getTimeLimit())
                .eqIfPresent(ReformDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(ReformDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ReformDO::getId));
    }

    default List<ReformDO> selectList(ReformExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ReformDO>()
                .likeIfPresent(ReformDO::getName, reqVO.getName())
                .eqIfPresent(ReformDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(ReformDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(ReformDO::getReformId, reqVO.getReformId())
                .likeIfPresent(ReformDO::getReformName, reqVO.getReformName())
                .eqIfPresent(ReformDO::getAcceptanceId, reqVO.getAcceptanceId())
                .likeIfPresent(ReformDO::getAcceptanceName, reqVO.getAcceptanceName())
                .eqIfPresent(ReformDO::getReviewId, reqVO.getReviewId())
                .likeIfPresent(ReformDO::getReviewName, reqVO.getReviewName())
                .eqIfPresent(ReformDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(ReformDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ReformDO::getId));
    }

}
