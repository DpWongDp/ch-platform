package com.sn.platform.module.assets.dal.mysql.productplan;

import cn.hutool.core.util.ObjectUtil;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.productplan.vo.*;
import com.sn.platform.module.assets.dal.dataobject.processtypelink.ProcessTypeLinkDO;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * 生产计划 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface ProductPlanMapper extends BaseMapperX<ProductPlanDO> {

    default PageResult<ProductPlanDO> selectPage(ProductPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductPlanDO>()
                .eqIfPresent(ProductPlanDO::getProcessType, reqVO.getProcessType())
                .likeIfPresent(ProductPlanDO::getProjectName, reqVO.getProjectName())
                .likeIfPresent(ProductPlanDO::getPlanName, reqVO.getPlanName())
                .eqIfPresent(ProductPlanDO::getProductCodes, reqVO.getProductCodes())
                .eqIfPresent(ProductPlanDO::getQuantityType, reqVO.getQuantityType())
                .eqIfPresent(ProductPlanDO::getPlannedOutput, reqVO.getPlannedOutput())
                .eqIfPresent(ProductPlanDO::getFinish, reqVO.getFinish())
                .eqIfPresent(ProductPlanDO::getToFinish, reqVO.getToFinish())
                .eqIfPresent(ProductPlanDO::getProductProgress, reqVO.getProductProgress())
                .eqIfPresent(ProductPlanDO::getTimeProgress, reqVO.getTimeProgress())
                .eqIfPresent(ProductPlanDO::getPlanCycle, reqVO.getPlanCycle())
                .betweenIfPresent(ProductPlanDO::getPlanCycleBeginTime, reqVO.getPlanCycleBeginTime())
                .betweenIfPresent(ProductPlanDO::getPlanCycleEndTime, reqVO.getPlanCycleEndTime())
                .eqIfPresent(ProductPlanDO::getDescription, reqVO.getDescription())
                .betweenIfPresent(ProductPlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ProductPlanDO::getId));
    }

    default List<ProductPlanDO> selectList(ProductPlanExportReqVO reqVO) {
        if (!reqVO.getIsMacro()) {
            return selectList(new LambdaQueryWrapperX<ProductPlanDO>()
                    .eqIfPresent(ProductPlanDO::getProcessType, reqVO.getProcessType())
                    .likeIfPresent(ProductPlanDO::getProjectName, reqVO.getProjectName())
                    .likeIfPresent(ProductPlanDO::getPlanName, reqVO.getPlanName())
                    .eqIfPresent(ProductPlanDO::getProductCodes, reqVO.getProductCodes())
                    .eqIfPresent(ProductPlanDO::getQuantityType, reqVO.getQuantityType())
                    .eqIfPresent(ProductPlanDO::getPlannedOutput, reqVO.getPlannedOutput())
                    .eqIfPresent(ProductPlanDO::getFinish, reqVO.getFinish())
                    .eqIfPresent(ProductPlanDO::getToFinish, reqVO.getToFinish())
                    .eqIfPresent(ProductPlanDO::getProcessType, reqVO.getProcessTypes())
                    .eqIfPresent(ProductPlanDO::getProductProgress, reqVO.getProductProgress())
                    .eqIfPresent(ProductPlanDO::getTimeProgress, reqVO.getTimeProgress())
                    .eqIfPresent(ProductPlanDO::getPlanCycle, reqVO.getPlanCycle())
                    .betweenIfPresent(ProductPlanDO::getPlanCycleBeginTime, reqVO.getPlanCycleBeginTime())
                    .betweenIfPresent(ProductPlanDO::getPlanCycleEndTime, reqVO.getPlanCycleEndTime())
                    .eqIfPresent(ProductPlanDO::getDescription, reqVO.getDescription())
                    .betweenIfPresent(ProductPlanDO::getCreateTime, reqVO.getCreateTime())
                    .orderByDesc(ProductPlanDO::getId));
        }else {
            MPJLambdaWrapper<ProductPlanDO> mpjLambdaWrapper = new MPJLambdaWrapper<ProductPlanDO>()
                    .selectAll(ProductPlanDO.class)
                    .leftJoin(ProcessTypeLinkDO.class, ProcessTypeLinkDO::getProcessTypeDeId, ProductPlanDO::getProcessType)
                    .eq(ObjectUtil.isNotEmpty(reqVO.getProcessType()), ProcessTypeLinkDO::getProcessTypeId, reqVO.getProcessType())
                    .like(ObjectUtil.isNotEmpty(reqVO.getProjectName()),ProductPlanDO::getProjectName, reqVO.getProjectName())
                    .like(ObjectUtil.isNotEmpty(reqVO.getPlanName()),ProductPlanDO::getPlanName, reqVO.getPlanName())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getProductCodes()),ProductPlanDO::getProductCodes, reqVO.getProductCodes())
                    .eq(ProcessTypeLinkDO::getDeleted, 0)
                    .eq(ObjectUtil.isNotEmpty(reqVO.getQuantityType()),ProductPlanDO::getQuantityType, reqVO.getQuantityType())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getPlannedOutput()),ProductPlanDO::getPlannedOutput, reqVO.getPlannedOutput())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getFinish()),ProductPlanDO::getFinish, reqVO.getFinish())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getToFinish()),ProductPlanDO::getToFinish, reqVO.getToFinish())
                    .in(ObjectUtil.isNotEmpty(reqVO.getProcessTypes())&&reqVO.getProcessTypes().size() > 0,ProductPlanDO::getProcessType, reqVO.getProcessTypes())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getProductProgress()),ProductPlanDO::getProductProgress, reqVO.getProductProgress())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getTimeProgress()),ProductPlanDO::getTimeProgress, reqVO.getTimeProgress())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getPlanCycle()),ProductPlanDO::getPlanCycle, reqVO.getPlanCycle())
                    .eq(ObjectUtil.isNotEmpty(reqVO.getDescription()),ProductPlanDO::getDescription, reqVO.getDescription());
            if (reqVO.getPlanCycleBeginTime() != null && reqVO.getPlanCycleBeginTime().length > 0) {
                mpjLambdaWrapper.between(ProductPlanDO::getPlanCycleBeginTime, reqVO.getPlanCycleBeginTime()[0], reqVO.getPlanCycleBeginTime()[1]);
            }
            if (reqVO.getPlanCycleEndTime()  != null && reqVO.getPlanCycleEndTime().length > 0) {
                mpjLambdaWrapper.between(ProductPlanDO::getPlanCycleEndTime, reqVO.getPlanCycleEndTime()[0], reqVO.getPlanCycleEndTime()[1]);
            }
            if (reqVO.getActualBeginTime()  != null && reqVO.getActualBeginTime().length > 0) {
                mpjLambdaWrapper.between(ProductPlanDO::getActualBeginTime, reqVO.getActualBeginTime()[0], reqVO.getActualBeginTime()[1]);
            }
            if (reqVO.getActualEndTime()  != null && reqVO.getActualEndTime().length > 0) {
                mpjLambdaWrapper.between(ProductPlanDO::getActualEndTime, reqVO.getActualEndTime()[0], reqVO.getActualEndTime()[1]);
            }
            mpjLambdaWrapper.groupBy(ProductPlanDO::getId)
                    .orderByDesc(ProductPlanDO::getId);
            return this.selectJoinList(ProductPlanDO.class, mpjLambdaWrapper);
        }
    }

    List<ProcessTypeRespVO> getProcessTypeList();

    ProductPlanCountRespVO productionDispatch(@Param("processType") Integer processType, @Param("isMacro")  boolean isMacro);

    List<ProductPlanCountRespVO> productionDispatchSix(@Param("processType") Integer processType,@Param("isMacro")  boolean isMacro);
    BigDecimal completedThisYear(@Param("processType") Integer processType);

    BigDecimal completedThisMonth(@Param("processType") Integer processType);

    BigDecimal completedThisWeek(@Param("processType") Integer processType);

    List<ProductPlanRespVO> getProcessTypeQualityList(@Param("beginTime")String beginTime,  @Param("endTime") String endTime, @Param("processType") Integer processType);

    ProductPlanCountRespVO getThisWeekProcessProgress(@Param("processType") Integer processType);

    List<ProductPlanCountTempRespVO> getWeekVolumeRate(@Param("processType") Integer processType);

}
