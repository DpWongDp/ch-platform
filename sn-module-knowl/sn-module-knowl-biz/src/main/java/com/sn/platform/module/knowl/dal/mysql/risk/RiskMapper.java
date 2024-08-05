package com.sn.platform.module.knowl.dal.mysql.risk;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskExportReqVO;
import com.sn.platform.module.knowl.controller.admin.risk.vo.RiskPageReqVO;
import com.sn.platform.module.knowl.dal.dataobject.risk.RiskDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全知识行业风险库 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface RiskMapper extends BaseMapperX<RiskDO> {

    default PageResult<RiskDO> selectPage(RiskPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RiskDO>()
                .eqIfPresent(RiskDO::getRiskCode, reqVO.getRiskCode())
                .likeIfPresent(RiskDO::getRiskName, reqVO.getRiskName())
                .eqIfPresent(RiskDO::getRiskType, reqVO.getRiskType())
                .eqIfPresent(RiskDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(RiskDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RiskDO::getId));
    }

    default List<RiskDO> selectList(RiskExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RiskDO>()
                .eqIfPresent(RiskDO::getRiskCode, reqVO.getRiskCode())
                .likeIfPresent(RiskDO::getRiskName, reqVO.getRiskName())
                .eqIfPresent(RiskDO::getRiskType, reqVO.getRiskType())
                .eqIfPresent(RiskDO::getFileUrl, reqVO.getFileUrl())
                .betweenIfPresent(RiskDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RiskDO::getId));
    }

}
