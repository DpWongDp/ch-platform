package com.sn.platform.module.risk.dal.mysql.assesstask;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.risk.controller.admin.assesstask.vo.*;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoPageReqVO;
import com.sn.platform.module.risk.dal.dataobject.assesstask.AssessTaskDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

/**
 * 风险评估任务 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface AssessTaskMapper extends BaseMapperX<AssessTaskDO> {

    /**
     * 根据范围id获取对象列表数据
     * @param assessTaskId 评估任务id
     * @return 对象列表
     */
    List<RiskObjectListVO> getObjectByRange(@Param("assessTaskId") Long assessTaskId);

    /**
     * 获取风险评估的风险清单列表
     * @param vo 入参
     * @return 结果
     */
    List<RiskInfoListVO> getInfoByAssessTask(@Param("vo") ObjectInfoReqVO vo);

    /**
     * 根据id获取评估任务详情
     * @param assessTaskId 评估任务id
     * @return 评估任务详情
     */
    AssessTaskRespVO getInfoById(@Param("assessTaskId") Long assessTaskId);


    /**
     * 根据ids获取评估任务详情列表
     * @param assessTaskIds 评估任务ids
     * @return 评估任务详情列表
     */
    List<AssessTaskRespVO> getInfoByIds(@Param("assessTaskIds") Collection<Long> assessTaskIds);

    /**
     * 分页查询任务评估列表
     * @param vo 请求参数
     * @return 分页列表
     */
    IPage<AssessTaskRespVO> selectPage(Page<AssessTaskRespVO> page,@Param("vo") AssessTaskPageReqVO vo);

    /**
     * 分页获取报告风险清单列表
     * @param vo 请求参数
     * @return 分页列表
     */
    IPage<RiskReportReqVO> getInfoByExportId(Page<RiskReportReqVO> page, @Param("vo") RiskInfoPageReqVO vo);

    /**
     * 获取报告风险清单列表(不分页)
     * @param vo 请求参数
     * @return 返回列表
     */
    List<RiskReportReqVO> getInfoByExportId(@Param("vo") RiskInfoPageReqVO vo);

    default List<AssessTaskDO> selectList(AssessTaskExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<AssessTaskDO>()
                .likeIfPresent(AssessTaskDO::getName, reqVO.getName())
                .eqIfPresent(AssessTaskDO::getYear, reqVO.getYear())
                .betweenIfPresent(AssessTaskDO::getCommitTime, reqVO.getCommitTime())
                .eqIfPresent(AssessTaskDO::getInstanceId, reqVO.getInstanceId())
                .eqIfPresent(AssessTaskDO::getState, reqVO.getState())
                .betweenIfPresent(AssessTaskDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AssessTaskDO::getId));
    }

}
