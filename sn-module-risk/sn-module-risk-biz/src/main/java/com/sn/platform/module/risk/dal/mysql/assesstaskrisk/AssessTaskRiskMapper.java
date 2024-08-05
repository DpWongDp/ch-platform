package com.sn.platform.module.risk.dal.mysql.assesstaskrisk;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.RiskRangeVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.AssessTaskRiskExportReqVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.AssessTaskRiskPageReqVO;
import com.sn.platform.module.risk.controller.admin.assesstaskrisk.vo.AssessTaskRiskRespVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.dal.dataobject.assesstaskrisk.AssessTaskRiskDO;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 风险评估任务-风险清单 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface AssessTaskRiskMapper extends BaseMapperX<AssessTaskRiskDO> {

    /**
     * 获取当前登录人的评估任务列表
     * @param page 分页参数
     * @param reqVO 请求参数
     * @return 分页数据
     */
    IPage<AssessTaskRiskRespVO> selectPage(Page<AssessTaskRiskRespVO> page, @Param("vo") AssessTaskRiskPageReqVO reqVO);

    /**
     * 根据当前范围，获取已发布的报告清单
     * @param rangeVO 范围信息
     * @return 清单列表
     */
    List<RiskInfoDO> getRiskInfoByRange(@Param("vo") RiskRangeVO rangeVO);

    /**
     * 根据风险范围获取风险清单
     * @param rangeVO 范围信息
     * @return 清单列表
     */
    List<RiskInfoRespVO> getTaskRiskByRange(@Param("vo") RiskRangeVO rangeVO);

    default List<AssessTaskRiskDO> selectList(AssessTaskRiskExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AssessTaskRiskDO>()
                .eqIfPresent(AssessTaskRiskDO::getAssessTaskId, reqVO.getAssessTaskId())
                .eqIfPresent(AssessTaskRiskDO::getRiskId, reqVO.getRiskId())
                .eqIfPresent(AssessTaskRiskDO::getInstanceId, reqVO.getInstanceId())
                .eqIfPresent(AssessTaskRiskDO::getState, reqVO.getState())
                .betweenIfPresent(AssessTaskRiskDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AssessTaskRiskDO::getId));
    }

}
