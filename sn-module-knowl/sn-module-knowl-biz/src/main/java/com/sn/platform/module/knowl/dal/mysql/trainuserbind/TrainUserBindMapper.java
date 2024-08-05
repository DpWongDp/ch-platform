package com.sn.platform.module.knowl.dal.mysql.trainuserbind;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainFinishedCountVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindExportReqVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindPageReqVO;
import com.sn.platform.module.knowl.controller.admin.trainuserbind.vo.TrainUserBindRespVO;
import com.sn.platform.module.knowl.dal.dataobject.trainuserbind.TrainUserBindDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 培训用户绑定 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TrainUserBindMapper extends BaseMapperX<TrainUserBindDO> {

    /**
     * 报表-获取培训课完成情况数
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计后数量
     */
    TrainFinishedCountVO getTrainFinishedCount(@Param("userId") Long userId,@Param("startTime") String startTime,
                                               @Param("endTime") String endTime);

    /**
     * 报表-获取培训课程数
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计后数量
     */
    Long getCourseCount(@Param("userId") Long userId,@Param("startTime") String startTime,
                        @Param("endTime") String endTime);

    /**
     * 报表-获取培训类型课程数
     * @param userId 用户id
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计后数量
     */
    @SuppressWarnings("ALL")
    List<Map<String, Long>> getTrainTypeCount(@Param("userId") Long userId,@Param("startTime") String startTime,
                                              @Param("endTime") String endTime);

    /**
     * 根据绑定用户id获取培训信息
     * @param id id
     * @return 返回结果
     */
    TrainUserBindRespVO getTrainById(@Param("id") Long id);

    /**
     * 获取当前登录人的所有培训计划信息
     * @param page 分页信息
     * @param reqVO 请求参数
     * @return 用户信息
     */
    IPage<TrainUserBindRespVO> selectPage(Page<TrainUserBindRespVO> page, @Param("vo") TrainUserBindPageReqVO reqVO);


    default List<TrainUserBindDO> selectList(TrainUserBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TrainUserBindDO>()
                .orderByDesc(TrainUserBindDO::getId));
    }

}
