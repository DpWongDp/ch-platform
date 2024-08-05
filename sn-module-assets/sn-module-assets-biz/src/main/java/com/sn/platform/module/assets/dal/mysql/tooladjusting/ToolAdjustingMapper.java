package com.sn.platform.module.assets.dal.mysql.tooladjusting;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.ToolAdjustingExportReqVO;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.ToolAdjustingPageReqVO;
import com.sn.platform.module.assets.controller.admin.tooladjusting.vo.ToolAdjustingRespVO;
import com.sn.platform.module.assets.dal.dataobject.tooladjusting.ToolAdjustingDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 计量工具校准 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ToolAdjustingMapper extends BaseMapperX<ToolAdjustingDO> {

    IPage<ToolAdjustingRespVO> selectPage(Page<ToolAdjustingPageReqVO> page, @Param("vo") ToolAdjustingPageReqVO reqVO);

    default List<ToolAdjustingDO> selectList(ToolAdjustingExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ToolAdjustingDO>()
                .eqIfPresent(ToolAdjustingDO::getMeteringToolId, reqVO.getMeteringToolId())
                .eqIfPresent(ToolAdjustingDO::getWorkCode, reqVO.getWorkCode())
                .eqIfPresent(ToolAdjustingDO::getCertificateCode, reqVO.getCertificateCode())
                .eqIfPresent(ToolAdjustingDO::getSignerId, reqVO.getSignerId())
                .likeIfPresent(ToolAdjustingDO::getSignerName, reqVO.getSignerName())
                .eqIfPresent(ToolAdjustingDO::getVerifierId, reqVO.getVerifierId())
                .likeIfPresent(ToolAdjustingDO::getVerifierName, reqVO.getVerifierName())
                .eqIfPresent(ToolAdjustingDO::getAuthorizerId, reqVO.getAuthorizerId())
                .likeIfPresent(ToolAdjustingDO::getAuthorizerName, reqVO.getAuthorizerName())
                .eqIfPresent(ToolAdjustingDO::getReportUrl, reqVO.getReportUrl())
                .eqIfPresent(ToolAdjustingDO::getState, reqVO.getState())
                .betweenIfPresent(ToolAdjustingDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ToolAdjustingDO::getId));
    }

}
