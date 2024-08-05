package com.sn.platform.module.risk.dal.mysql.riskinfo;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.assessments.vo.RiskOperationCountVO;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.RiskRangeVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.*;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 安全风险管理-风险清单 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface RiskInfoMapper extends BaseMapperX<RiskInfoDO> {

    /**
     * 风险辨识评估-作业场所风险数
     */
    List<RiskOperationCountVO> getRiskOperationStationCount();

    /**
     * 获取风险系数最大的清单
     * @param assessTaskIds 评估ids
     * @param infoId 清单id
     * @return 结果
     */
    RiskInfoDO getMaxFactor(@Param("assessTaskIds") List<Long> assessTaskIds,@Param("infoId") Long infoId);

    /**
     * 根据评估ids获取风险清单
     * @param assessTaskIds 评估ids
     * @param type 清单类型
     * @return 结果
     */
    List<RiskSelectReqVO> findByAssessTaskIdAndType(@Param("assessTaskIds") List<Long> assessTaskIds,
                                              @Param("type") Integer type);

    /**
     * 获得安全风险范围列表
     * @return 范围列表
     */
    List<RiskInfoRespVO> getAllRangeInfo();

    /**
     * 根据范围主键获取详细信息
     * @param vo 范围参数
     * @return info
     */
    List<RiskInfoDO> getRiskInfoByRange(@Param("vo") RiskRangeVO vo);

    /**
     * 获得已发布报告的风险清单分页
     * @param page 分页信息
     * @param reqVO 请求参数
     * @return 结果
     */
    IPage<RiskInfoDO> getReportInfoPage(Page<RiskInfoDO> page, @Param("vo") RiskInfoPageReqVO reqVO);

    /**
     * 报表-风险统计数
     * @param vo 请求参数
     * @return 结果
     */
    Long getRiskInfoCount(@Param("vo") RiskInfoReportVO vo);

    /**
     * 报表-风险范围统计数
     * @param rangeType 范围类型
     * @return 结果
     */
    List<RiskRangeCountVO> getRiskRangeCount(@Param("rangeType") Integer rangeType);

    default PageResult<RiskInfoDO> selectPage(RiskInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RiskInfoDO>()
                .eqIfPresent(RiskInfoDO::getType, reqVO.getType())
                .eqIfPresent(RiskInfoDO::getRangeId, reqVO.getRangeId())
                .likeIfPresent(RiskInfoDO::getRangeName, reqVO.getRangeName())
                .eqIfPresent(RiskInfoDO::getRangeType, reqVO.getRangeType())
                .eqIfPresent(RiskInfoDO::getObjectId, reqVO.getObjectId())
                .likeIfPresent(RiskInfoDO::getObjectName, reqVO.getObjectName())
                .eqIfPresent(RiskInfoDO::getFactorType, reqVO.getFactorType())
                .eqIfPresent(RiskInfoDO::getDetailHarm, reqVO.getDetailHarm())
                .eqIfPresent(RiskInfoDO::getDetailCause, reqVO.getDetailCause())
                .eqIfPresent(RiskInfoDO::getDetailClause, reqVO.getDetailClause())
                .eqIfPresent(RiskInfoDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(RiskInfoDO::getRiskLevel, reqVO.getRiskLevel())
                .eqIfPresent(RiskInfoDO::getDetailMay, reqVO.getDetailMay())
                .eqIfPresent(RiskInfoDO::getDetailExpose, reqVO.getDetailExpose())
                .eqIfPresent(RiskInfoDO::getDetailLoss, reqVO.getDetailLoss())
                .eqIfPresent(RiskInfoDO::getDetailFactor, reqVO.getDetailFactor())
                .eqIfPresent(RiskInfoDO::getNoRisk, reqVO.getNoRisk())
                .eqIfPresent(RiskInfoDO::getDetailMeasure, reqVO.getDetailMeasure())
                .eqIfPresent(RiskInfoDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(RiskInfoDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(RiskInfoDO::getDeptMasterId, reqVO.getDeptMasterId())
                .likeIfPresent(RiskInfoDO::getDeptMasterName, reqVO.getDeptMasterName())
                .eqIfPresent(RiskInfoDO::getDescription, reqVO.getDescription())
                .orderByDesc(RiskInfoDO::getId));
    }

    default List<RiskInfoDO> selectList(RiskInfoExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RiskInfoDO>()
                .eqIfPresent(RiskInfoDO::getType, reqVO.getType())
                .eqIfPresent(RiskInfoDO::getRangeId, reqVO.getRangeId())
                .eqIfPresent(RiskInfoDO::getRangeVersion, reqVO.getRangeVersion())
                .likeIfPresent(RiskInfoDO::getRangeName, reqVO.getRangeName())
                .eqIfPresent(RiskInfoDO::getRangeType, reqVO.getRangeType())
                .eqIfPresent(RiskInfoDO::getObjectId, reqVO.getObjectId())
                .likeIfPresent(RiskInfoDO::getObjectName, reqVO.getObjectName())
                .eqIfPresent(RiskInfoDO::getFactorType, reqVO.getFactorType())
                .eqIfPresent(RiskInfoDO::getDetailHarm, reqVO.getDetailHarm())
                .eqIfPresent(RiskInfoDO::getDetailCause, reqVO.getDetailCause())
                .eqIfPresent(RiskInfoDO::getDetailClause, reqVO.getDetailClause())
                .eqIfPresent(RiskInfoDO::getFileUrl, reqVO.getFileUrl())
                .eqIfPresent(RiskInfoDO::getRiskLevel, reqVO.getRiskLevel())
                .eqIfPresent(RiskInfoDO::getDetailMay, reqVO.getDetailMay())
                .eqIfPresent(RiskInfoDO::getDetailExpose, reqVO.getDetailExpose())
                .eqIfPresent(RiskInfoDO::getDetailLoss, reqVO.getDetailLoss())
                .eqIfPresent(RiskInfoDO::getDetailFactor, reqVO.getDetailFactor())
                .eqIfPresent(RiskInfoDO::getNoRisk, reqVO.getNoRisk())
                .eqIfPresent(RiskInfoDO::getDetailMeasure, reqVO.getDetailMeasure())
                .eqIfPresent(RiskInfoDO::getDeptId, reqVO.getDeptId())
                .likeIfPresent(RiskInfoDO::getDeptName, reqVO.getDeptName())
                .eqIfPresent(RiskInfoDO::getDeptMasterId, reqVO.getDeptMasterId())
                .likeIfPresent(RiskInfoDO::getDeptMasterName, reqVO.getDeptMasterName())
                .eqIfPresent(RiskInfoDO::getDescription, reqVO.getDescription())
                .orderByDesc(RiskInfoDO::getId));
    }

}
