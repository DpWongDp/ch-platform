package com.sn.platform.module.emergency.dal.mysql.drilllogs;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.github.yulichang.toolkit.MPJWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.util.MyBatisUtils;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.DrillLogsExportReqVO;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.DrillLogsPageReqVO;
import com.sn.platform.module.emergency.dal.dataobject.drilllogs.DrillLogsDO;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import com.sn.platform.module.emergency.enums.EmergencyDataTypeEnums;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 应急演练记录管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface DrillLogsMapper extends BaseMapperX<DrillLogsDO> {

    default PageResult<DrillLogsDO> selectPage(DrillLogsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DrillLogsDO>()
                .eqIfPresent(DrillLogsDO::getEmergencyDrilId, reqVO.getEmergencyDrilId())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilLogsType, reqVO.getEmergencyDrilLogsType())
                .betweenIfPresent(DrillLogsDO::getRealityTime, reqVO.getRealityTime())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilLocation, reqVO.getEmergencyDrilLocation())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilNum, reqVO.getEmergencyDrilNum())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilContent, reqVO.getEmergencyDrilContent())
                .betweenIfPresent(DrillLogsDO::getEmergencyDrilTime, reqVO.getEmergencyDrilTime())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilPicture, reqVO.getEmergencyDrilPicture())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilFile, reqVO.getEmergencyDrilFile())
                .betweenIfPresent(DrillLogsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DrillLogsDO::getId));
    }

    default List<DrillLogsDO> selectList(DrillLogsExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<DrillLogsDO>()
                .eqIfPresent(DrillLogsDO::getEmergencyDrilId, reqVO.getEmergencyDrilId())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilLogsType, reqVO.getEmergencyDrilLogsType())
                .betweenIfPresent(DrillLogsDO::getRealityTime, reqVO.getRealityTime())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilLocation, reqVO.getEmergencyDrilLocation())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilNum, reqVO.getEmergencyDrilNum())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilContent, reqVO.getEmergencyDrilContent())
                .betweenIfPresent(DrillLogsDO::getEmergencyDrilTime, reqVO.getEmergencyDrilTime())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilPicture, reqVO.getEmergencyDrilPicture())
                .eqIfPresent(DrillLogsDO::getEmergencyDrilFile, reqVO.getEmergencyDrilFile())
                .betweenIfPresent(DrillLogsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DrillLogsDO::getId));
    }
    default PageResult<DrillLogsDO> selectListDrillLogsPage(DrillLogsPageReqVO reqVO) {
        MPJLambdaWrapper<DrillLogsDO> mpjLambdaWrapper = MPJWrappers.lambdaJoin();
        mpjLambdaWrapper.selectAll(DrillLogsDO.class);//查询表2的全部字段
        mpjLambdaWrapper.leftJoin(DrillPlanDO.class, DrillPlanDO::getId, DrillLogsDO::getEmergencyDrilId);
        if (reqVO.getEmergencyDrilLogsType() != null) {
            mpjLambdaWrapper.eq(true, DrillLogsDO::getEmergencyDrilLogsType, reqVO.getEmergencyDrilLogsType());
        }
        if (StringUtils.isNotBlank(reqVO.getEmergencyDrilName())) {
            mpjLambdaWrapper.like(true, DrillPlanDO::getEmergencyDrilName, reqVO.getEmergencyDrilName());
        }
        if (ObjectUtils.isNotEmpty(reqVO.getRealityTime())) {
            if (reqVO.getRealityTime().length > 0) {
                mpjLambdaWrapper.ge(true, DrillLogsDO::getRealityTime,reqVO.getRealityTime()[0]);
                mpjLambdaWrapper.lt(true, DrillLogsDO::getRealityTime,reqVO.getRealityTime()[1]);
            }
        }
        if (reqVO.getId() != null) {
            mpjLambdaWrapper.eq(true, DrillLogsDO::getId, reqVO.getId());
        }
        PageResult<DrillLogsDO> pageResult=new PageResult<>();
        // MyBatis Plus 查询
        IPage<DrillLogsDO> mpPage = MyBatisUtils.buildPage(reqVO);
        mpjLambdaWrapper.orderByDesc("emergency_dril_time");
        IPage<DrillLogsDO> drillLogList=this.selectJoinPage(mpPage,DrillLogsDO.class,mpjLambdaWrapper);
        pageResult.setList(drillLogList.getRecords());
        pageResult.setTotal(drillLogList.getTotal());
        return pageResult;
    }
        default List<DrillLogsDO> selectListDrillLogsList(DrillLogsExportReqVO reqVO) {
            MPJLambdaWrapper<DrillLogsDO> wrapper = MPJWrappers.lambdaJoin();
            wrapper.selectAll(DrillPlanDO.class);
            wrapper.selectAll(DrillLogsDO.class);//查询表2的全部字段
            wrapper.leftJoin(DrillPlanDO.class,DrillPlanDO::getId,DrillLogsDO::getEmergencyDrilId);
            wrapper.eq(true,DrillPlanDO::getDeleted,0);
            if (reqVO.getEmergencyDrilLogsType()!=null){
                wrapper.eq(true,DrillLogsDO::getEmergencyDrilLogsType,reqVO.getEmergencyDrilLogsType());
            }
            if (StringUtils.isNotBlank(reqVO.getEmergencyDrilName())){
                wrapper.like(true,DrillPlanDO::getEmergencyDrilName,reqVO.getEmergencyDrilName());
            }
            if (ObjectUtils.isNotEmpty(reqVO.getRealityTime())){
                if (reqVO.getRealityTime().length>0){
                    wrapper.between(true,DrillLogsDO::getRealityTime,reqVO.getRealityTime()[0],reqVO.getRealityTime()[1]);
                }
            }
        List<DrillLogsDO> doList=this.selectJoinList(DrillLogsDO.class,wrapper);
        return doList;
    }
    default List<DrillLogsDO> selectListDrillLogsDO(LocalDateTime fristDay,LocalDateTime lastDay) {
        MPJLambdaWrapper mpjLambdaWrapper = new MPJLambdaWrapper<DrillLogsDO>()
                .select(DrillPlanDO::getEmergencyProposalType)
                .selectAll(DrillLogsDO.class)//查询表2的全部字段
                .leftJoin(DrillPlanDO.class,DrillPlanDO::getId,DrillLogsDO::getEmergencyDrilId)
                .eq(true,DrillLogsDO::getEmergencyDrilLogsType, EmergencyDataTypeEnums.DRILL_START.getValue())
                 .between(true,DrillLogsDO::getCreateTime,fristDay,lastDay);
        List<DrillLogsDO> suppliesDOList = this.selectJoinList(DrillLogsDO.class,mpjLambdaWrapper);
        return suppliesDOList;
    }
    default List<DrillLogsDO> selectAllListDrillLogsDO() {
        MPJLambdaWrapper mpjLambdaWrapper = new MPJLambdaWrapper<DrillLogsDO>()
                .select(DrillPlanDO::getEmergencyProposalType)
                .selectAll(DrillLogsDO.class)//查询表2的全部字段
                .leftJoin(DrillPlanDO.class,DrillPlanDO::getId,DrillLogsDO::getEmergencyDrilId)
                .eq(true,DrillLogsDO::getEmergencyDrilLogsType, EmergencyDataTypeEnums.DRILL_START.getValue());
        List<DrillLogsDO> suppliesDOList = this.selectJoinList(DrillLogsDO.class,mpjLambdaWrapper);
        return suppliesDOList;
    }
}
