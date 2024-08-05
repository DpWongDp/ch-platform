package com.sn.platform.module.knowl.dal.mysql.examineinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoExportReqVO;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoPageReqVO;
import com.sn.platform.module.knowl.controller.admin.traininfo.vo.TrainInfoCountVO;
import com.sn.platform.module.knowl.dal.dataobject.examineinfo.ExamineInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 培训考试计划 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ExamineInfoMapper extends BaseMapperX<ExamineInfoDO> {

    /**
     * 获取分页列表统计数
     * @param pageVO 分页参数
     * @return 统计结果
     */
    TrainInfoCountVO getExamineInfoCount(@Param("vo") ExamineInfoPageReqVO pageVO);

    /**
     * 获取考核统计数
     * @param examineState 考核状态 1 已完成 2 未完成
     * @param times 时间
     * @return 统计结果
     */
    Long getExamineCount(@Param("examineState") Integer examineState, @Param("times") LocalDateTime[] times);

    default PageResult<ExamineInfoDO> selectPage(ExamineInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ExamineInfoDO>()
                .likeIfPresent(ExamineInfoDO::getName, reqVO.getName())
                .eqIfPresent(ExamineInfoDO::getType, reqVO.getType())
                .eqIfPresent(ExamineInfoDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(ExamineInfoDO::getPapersId, reqVO.getPapersId())
                .eqIfPresent(ExamineInfoDO::getPublishState, reqVO.getPublishState())
                .eqIfPresent(ExamineInfoDO::getExamineState, reqVO.getExamineState())
                .eqIfPresent(ExamineInfoDO::getPeopleTotal, reqVO.getPeopleTotal())
                .betweenIfPresent(ExamineInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ExamineInfoDO::getId));
    }

    default List<ExamineInfoDO> selectList(ExamineInfoExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ExamineInfoDO>()
                .likeIfPresent(ExamineInfoDO::getName, reqVO.getName())
                .eqIfPresent(ExamineInfoDO::getType, reqVO.getType())
                .betweenIfPresent(ExamineInfoDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(ExamineInfoDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(ExamineInfoDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(ExamineInfoDO::getPapersId, reqVO.getPapersId())
                .eqIfPresent(ExamineInfoDO::getPublishState, reqVO.getPublishState())
                .eqIfPresent(ExamineInfoDO::getExamineState, reqVO.getExamineState())
                .eqIfPresent(ExamineInfoDO::getPeopleTotal, reqVO.getPeopleTotal())
                .betweenIfPresent(ExamineInfoDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ExamineInfoDO::getId));
    }

}
