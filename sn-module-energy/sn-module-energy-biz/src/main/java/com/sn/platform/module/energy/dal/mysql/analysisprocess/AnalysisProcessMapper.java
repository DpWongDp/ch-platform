package com.sn.platform.module.energy.dal.mysql.analysisprocess;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.enums.productanalysis.PageTypeEnum;
import com.sn.platform.module.energy.controller.admin.analysisprocess.vo.*;
import com.sn.platform.module.energy.dal.dataobject.analysisprocess.AnalysisProcessDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 产品、工艺能耗统计 Mapper
 *
 * @author ZHH
 */
@Mapper
public interface AnalysisProcessMapper extends BaseMapperX<AnalysisProcessDO> {

    @SuppressWarnings({"unchecked"})
    default PageResult<AnalysisProcessDO> selectPage(AnalysisProcessPageReqVO reqVO) {
        LambdaQueryWrapperX<AnalysisProcessDO> query = new LambdaQueryWrapperX<>();
        query.betweenIfPresent(AnalysisProcessDO::getMeasureTime, reqVO.getMeasureTime())
                .eqIfPresent(AnalysisProcessDO::getQuantityType, reqVO.getQuantityType())
                .eqIfPresent(AnalysisProcessDO::getProcessType, reqVO.getProcessType())
                .eqIfPresent(AnalysisProcessDO::getActualProduct, reqVO.getActualProduct())
                .eqIfPresent(AnalysisProcessDO::getUnitCarbon, reqVO.getUnitCarbon())
                .eqIfPresent(AnalysisProcessDO::getUnitElect, reqVO.getUnitElect())
                .eqIfPresent(AnalysisProcessDO::getUnitWater, reqVO.getUnitWater())
                .eqIfPresent(AnalysisProcessDO::getUnitGas, reqVO.getUnitGas())
                .eqIfPresent(AnalysisProcessDO::getTotalFee, reqVO.getTotalFee())
                .eqIfPresent(AnalysisProcessDO::getTotalElectFee, reqVO.getTotalElectFee())
                .eqIfPresent(AnalysisProcessDO::getTotalWaterFee, reqVO.getTotalWaterFee())
                .eqIfPresent(AnalysisProcessDO::getTotalGasFee, reqVO.getTotalGasFee())
                .eqIfPresent(AnalysisProcessDO::getUnitElectFee, reqVO.getUnitElectFee())
                .eqIfPresent(AnalysisProcessDO::getUnitWaterFee, reqVO.getUnitWaterFee())
                .eqIfPresent(AnalysisProcessDO::getUnitGasFee, reqVO.getUnitGasFee())
                .eqIfPresent(AnalysisProcessDO::getTotalCarbon, reqVO.getTotalCarbon())
                .eqIfPresent(AnalysisProcessDO::getTotalGas, reqVO.getTotalGas())
                .eqIfPresent(AnalysisProcessDO::getTotalWater, reqVO.getTotalWater())
                .eqIfPresent(AnalysisProcessDO::getTotalElect, reqVO.getTotalElect())
                .likeIfPresent(AnalysisProcessDO::getProjectName, reqVO.getProjectName());
        if (PageTypeEnum.PRODUCT_STATISTICS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getQuantityType, AnalysisProcessDO::getProcessType);
        }
        if (PageTypeEnum.PRODUCT_ANALYSIS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getQuantityType);
        }
        if (PageTypeEnum.WORKMANSHIP_STATISTICS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getProjectName, AnalysisProcessDO::getProcessType);
        }
        if (PageTypeEnum.WORKMANSHIP_ANALYSIS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getProjectName);
        }
        query.orderByDesc(AnalysisProcessDO::getId);
        return selectPage(reqVO, query);
    }

    /**
     * 分页查询
     * @param page 分页参数
     * @param reqVO 请求参数
     * @return {@link IPage <DeviceDO>}
     * @author ZHH
     */
    IPage<AnalysisProcessGroupPageVO> selectPageSql(IPage<AnalysisProcessGroupPageVO> page, @Param("reqVO") AnalysisProcessPageReqVO reqVO);

    /**
     * 分页查询
     * @param reqVO 请求参数
     * @return {@link IPage <DeviceDO>}
     * @author ZHH
     */
    List<AnalysisProcessGroupPageVO> selectListSql(@Param("reqVO") AnalysisProcessExportReqVO reqVO);

    @SuppressWarnings({"unchecked"})
    default List<AnalysisProcessDO> selectList(AnalysisProcessExportReqVO reqVO) {
        LambdaQueryWrapperX<AnalysisProcessDO> query = new LambdaQueryWrapperX<>();
        query.betweenIfPresent(AnalysisProcessDO::getMeasureTime, reqVO.getMeasureTime())
                .eqIfPresent(AnalysisProcessDO::getQuantityType, reqVO.getQuantityType())
                .eqIfPresent(AnalysisProcessDO::getProcessType, reqVO.getProcessType())
                .eqIfPresent(AnalysisProcessDO::getActualProduct, reqVO.getActualProduct())
                .eqIfPresent(AnalysisProcessDO::getUnitCarbon, reqVO.getUnitCarbon())
                .eqIfPresent(AnalysisProcessDO::getUnitElect, reqVO.getUnitElect())
                .eqIfPresent(AnalysisProcessDO::getUnitWater, reqVO.getUnitWater())
                .eqIfPresent(AnalysisProcessDO::getUnitGas, reqVO.getUnitGas())
                .eqIfPresent(AnalysisProcessDO::getTotalFee, reqVO.getTotalFee())
                .eqIfPresent(AnalysisProcessDO::getTotalElectFee, reqVO.getTotalElectFee())
                .eqIfPresent(AnalysisProcessDO::getTotalWaterFee, reqVO.getTotalWaterFee())
                .eqIfPresent(AnalysisProcessDO::getTotalGasFee, reqVO.getTotalGasFee())
                .eqIfPresent(AnalysisProcessDO::getUnitElectFee, reqVO.getUnitElectFee())
                .eqIfPresent(AnalysisProcessDO::getUnitWaterFee, reqVO.getUnitWaterFee())
                .eqIfPresent(AnalysisProcessDO::getUnitGasFee, reqVO.getUnitGasFee())
                .eqIfPresent(AnalysisProcessDO::getTotalCarbon, reqVO.getTotalCarbon())
                .eqIfPresent(AnalysisProcessDO::getTotalGas, reqVO.getTotalGas())
                .eqIfPresent(AnalysisProcessDO::getTotalWater, reqVO.getTotalWater())
                .eqIfPresent(AnalysisProcessDO::getTotalElect, reqVO.getTotalElect())
                .likeIfPresent(AnalysisProcessDO::getProjectName, reqVO.getProjectName());
        if (PageTypeEnum.PRODUCT_STATISTICS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getQuantityType, AnalysisProcessDO::getProcessType);
        }
        if (PageTypeEnum.PRODUCT_ANALYSIS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getQuantityType);
        }
        if (PageTypeEnum.WORKMANSHIP_STATISTICS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getProjectName, AnalysisProcessDO::getProcessType);
        }
        if (PageTypeEnum.WORKMANSHIP_ANALYSIS.getValue().equals(reqVO.getType())) {
            query.groupBy(AnalysisProcessDO::getMeasureTime, AnalysisProcessDO::getProjectName);
        }
        query.orderByDesc(AnalysisProcessDO::getId);
        return selectList(query);
    }
    List<AnalysisIconXYRespVO> productEnergyStatistics(@Param("reqVO") AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO);

    List<AnalysisIconXYRespVO> workmanshipEnergyStatistics(@Param("reqVO") AnalysisWorkmanShipEnergyStatisticsReqVO productStatisticsReqVO);

    List<AnalysisIconFxXYRespVO> fxProductEnergyStatistics(@Param("reqVO") AnalysisProductEnergyStatisticsReqVO productStatisticsReqVO);

    List<AnalysisIconFxXYRespVO> fxWorkmanshipEnergyStatistics(@Param("reqVO") AnalysisWorkmanShipEnergyStatisticsReqVO productStatisticsReqVO);
}
