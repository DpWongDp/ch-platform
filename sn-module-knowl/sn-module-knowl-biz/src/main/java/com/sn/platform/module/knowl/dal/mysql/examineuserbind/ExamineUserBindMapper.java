package com.sn.platform.module.knowl.dal.mysql.examineuserbind;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoRespVO;
import com.sn.platform.module.knowl.controller.admin.examineuserbind.vo.*;
import com.sn.platform.module.knowl.dal.dataobject.examineuserbind.ExamineUserBindDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 考试用户绑定 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface ExamineUserBindMapper extends BaseMapperX<ExamineUserBindDO> {


    /**
     * 获取实际参考人数和平均分情况
     * @param examineInfoId 考核计划id
     * @return 结果
     */
    ExamineInfoRespVO getAvgCount(@Param("examineInfoId") Long examineInfoId);

    /**
     * 报表-统计考核及格率
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计后数量
     */
    ExaminePassRateCountVO getPassRateCount(@Param("userId") Long userId, @Param("startTime") String startTime,
                                            @Param("endTime") String endTime);

    /**
     * 报表-统计考核考试类型
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计后数量
     */
    ExamineTypeCountVO getExamineTypeCount(@Param("userId") Long userId,@Param("startTime") String startTime,
                                           @Param("endTime") String endTime);

    /**
     * 报表-获取考核考试数
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计后数量
     */
    Long getExamineInfoCount(@Param("userId") Long userId,@Param("startTime") String startTime,
                             @Param("endTime") String endTime);

    /**
     * 分页获取当前登录人考核计划
     * @param page 分页
     * @param pageReqVO 请求参数
     * @return 返回结果
     */
    IPage<ExamineUserBindRespVO> selectPage(Page<ExamineUserBindRespVO> page, @Param("vo") ExamineUserBindPageReqVO pageReqVO);

    default List<ExamineUserBindDO> selectList(ExamineUserBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ExamineUserBindDO>()
                .eqIfPresent(ExamineUserBindDO::getExamineInfoId, reqVO.getExamineInfoId())
                .eqIfPresent(ExamineUserBindDO::getPapersId, reqVO.getPapersId())
                .eqIfPresent(ExamineUserBindDO::getUserId, reqVO.getUserId())
                .eqIfPresent(ExamineUserBindDO::getExamineState, reqVO.getExamineState())
                .eqIfPresent(ExamineUserBindDO::getExamineResult, reqVO.getExamineResult())
                .eqIfPresent(ExamineUserBindDO::getResultNum, reqVO.getResultNum())
                .eqIfPresent(ExamineUserBindDO::getPapersContent, reqVO.getPapersContent())
                .orderByDesc(ExamineUserBindDO::getId));
    }

}
