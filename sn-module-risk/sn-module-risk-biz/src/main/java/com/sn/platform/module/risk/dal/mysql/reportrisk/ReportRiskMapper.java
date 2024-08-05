package com.sn.platform.module.risk.dal.mysql.reportrisk;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskExportReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskPageReqVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.dal.dataobject.reportrisk.ReportRiskDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 评估报告与清单绑定 Mapper
 *
 * @author 生产安全
 */
@Mapper
public interface ReportRiskMapper extends BaseMapperX<ReportRiskDO> {

    /**
     * 根据报告id获取风险清单
     * @param reqVO 分页查询
     * @return 分页列表
     */
    IPage<RiskInfoRespVO> getRiskInfoPage(Page<ReportRiskPageReqVO> page, @Param("vo") ReportRiskPageReqVO reqVO);

    /**
     * 根据报告id获取风险清单(不分页)
     * @param reqVO 参数
     * @return 列表
     */
    List<RiskInfoRespVO> getRiskInfoPage(@Param("vo") ReportRiskPageReqVO reqVO);

    default PageResult<ReportRiskDO> selectPage(ReportRiskPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ReportRiskDO>()
                .eqIfPresent(ReportRiskDO::getReportId, reqVO.getReportId())
                .eqIfPresent(ReportRiskDO::getIndexSort, reqVO.getIndexSort())
                .orderByDesc(ReportRiskDO::getId));
    }

    default List<ReportRiskDO> selectList(ReportRiskExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ReportRiskDO>()
                .eqIfPresent(ReportRiskDO::getRiskId, reqVO.getRiskId())
                .eqIfPresent(ReportRiskDO::getRiskVersion, reqVO.getRiskVersion())
                .eqIfPresent(ReportRiskDO::getRiskType, reqVO.getRiskType())
                .eqIfPresent(ReportRiskDO::getIndexSort, reqVO.getIndexSort())
                .orderByDesc(ReportRiskDO::getId));
    }

}
