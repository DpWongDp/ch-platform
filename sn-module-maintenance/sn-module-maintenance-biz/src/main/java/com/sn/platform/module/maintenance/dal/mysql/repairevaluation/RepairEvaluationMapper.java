package com.sn.platform.module.maintenance.dal.mysql.repairevaluation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.repairevaluation.vo.RepairEvaluationPageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.repairevaluation.RepairEvaluationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 报修工单评价管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface RepairEvaluationMapper extends BaseMapperX<RepairEvaluationDO> {

    default PageResult<RepairEvaluationDO> selectPage(RepairEvaluationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RepairEvaluationDO>()
                .eqIfPresent(RepairEvaluationDO::getResponseEfficiency, reqVO.getResponseEfficiency())
                .eqIfPresent(RepairEvaluationDO::getServiceQuality, reqVO.getServiceQuality())
                .eqIfPresent(RepairEvaluationDO::getSatisfaction, reqVO.getSatisfaction())
                .eqIfPresent(RepairEvaluationDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RepairEvaluationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RepairEvaluationDO::getId));
    }

    default List<RepairEvaluationDO> selectList(RepairEvaluationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<RepairEvaluationDO>()
                .eqIfPresent(RepairEvaluationDO::getResponseEfficiency, reqVO.getResponseEfficiency())
                .eqIfPresent(RepairEvaluationDO::getServiceQuality, reqVO.getServiceQuality())
                .eqIfPresent(RepairEvaluationDO::getSatisfaction, reqVO.getSatisfaction())
                .eqIfPresent(RepairEvaluationDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(RepairEvaluationDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RepairEvaluationDO::getId));
    }
    int countEvaluationByTime(@Param("type")String type, @Param("startTime") String startTime, @Param("endTime")String endTime);
}
