package com.sn.platform.module.building.dal.mysql.patrolorder;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.yulichang.toolkit.MPJWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.util.MyBatisUtils;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderListReqVO;
import com.sn.platform.module.building.controller.admin.patrolorder.vo.PatrolOrderPageReqVO;
import com.sn.platform.module.building.dal.dataobject.patrolorder.PatrolOrderDO;
import com.sn.platform.module.building.dal.dataobject.patrolorderdevice.PatrolOrderDeviceDO;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产巡更工单 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface PatrolOrderMapper extends BaseMapperX<PatrolOrderDO> {

    default PageResult<PatrolOrderDO> selectPage(PatrolOrderPageReqVO reqVO) {
        LambdaQueryWrapperX<PatrolOrderDO> lqw=new LambdaQueryWrapperX<PatrolOrderDO>();
        lqw.eqIfPresent(PatrolOrderDO::getOrderNumber, reqVO.getOrderNumber());
        lqw.likeIfPresent(PatrolOrderDO::getPlanName, reqVO.getPlanName());
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime())&&reqVO.getCompleteStartTime().length>0){
            lqw.ge(PatrolOrderDO::getCompleteStartTime, reqVO.getCompleteStartTime()[0]);
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteEndTime())&&reqVO.getCompleteEndTime().length>0){
            lqw.lt(PatrolOrderDO::getCompleteEndTime, reqVO.getCompleteEndTime()[0]);
        }

        lqw.eqIfPresent(PatrolOrderDO::getUserId, reqVO.getUserId());
        lqw.likeIfPresent(PatrolOrderDO::getUserName, reqVO.getUserName());
        lqw.eqIfPresent(PatrolOrderDO::getStatus, reqVO.getStatus());
        lqw.eqIfPresent(PatrolOrderDO::getRemarks, reqVO.getRemarks());
        lqw.betweenIfPresent(PatrolOrderDO::getCreateTime, reqVO.getCreateTime());
        lqw.orderByDesc(PatrolOrderDO::getId);
        return selectPage(reqVO, lqw);
    }
    default PageResult<PatrolOrderDO> selectLeftPage(PatrolOrderPageReqVO reqVO) {
        PageResult<PatrolOrderDO> pageResult=new PageResult<>();
        MPJLambdaWrapper<PatrolOrderDO> wrapper = MPJWrappers.lambdaJoin();
        wrapper.select(PatrolOrderDeviceDO::getStatus).select(PatrolOrderDO::getOrderNumber).select(PatrolOrderDO::getPlanName)
                .select(PatrolOrderDO::getCompleteStartTime).select(PatrolOrderDO::getCompleteEndTime).select(PatrolOrderDO::getUserName)
                .select(PatrolOrderDO::getUserId).select(PatrolOrderDO::getTaskStartTime).select(PatrolOrderDO::getTaskEndTime);
        wrapper.leftJoin(PatrolOrderDeviceDO.class,PatrolOrderDeviceDO::getOrderId,PatrolOrderDO::getId);
        wrapper.eq(true,PatrolOrderDO::getDeleted,0);
        if (reqVO.getPropertyId()!=null){
            wrapper.eq(true,PatrolOrderDeviceDO::getPropertyId,reqVO.getPropertyId());
        }
        if (reqVO.getPlanName()!=null){
            wrapper.like(true,PatrolOrderDO::getPlanName,reqVO.getPlanName());
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime())&&reqVO.getCompleteStartTime().length>0){
            wrapper.ge(true,PatrolOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteEndTime())&&reqVO.getCompleteEndTime().length>0){
            wrapper.lt(true,PatrolOrderDO::getCompleteEndTime,reqVO.getCompleteEndTime()[0]);
        }
        if (reqVO.getTaskStartTime()!=null&& ObjectUtil.isNotEmpty(reqVO.getTaskStartTime())){
            wrapper.ge(true,PatrolOrderDO::getTaskStartTime,reqVO.getTaskStartTime()[0]);
        }
        if (reqVO.getTaskEndTime()!=null && ObjectUtil.isNotEmpty(reqVO.getTaskEndTime())){
            wrapper.lt(true,PatrolOrderDO::getTaskEndTime,reqVO.getTaskEndTime()[0]);
        }
        if (reqVO.getUserId()!=null){
            wrapper.eq(true,PatrolOrderDO::getUserId,reqVO.getUserId());
        }
        if (reqVO.getStatus()!=null){
            wrapper.eq(true,PatrolOrderDO::getStatus,reqVO.getStatus());
        }
        // MyBatis Plus 查询
        IPage<PatrolOrderDO> mpPage = MyBatisUtils.buildPage(reqVO);
        IPage<PatrolOrderDO> drillLogList=this.selectJoinPage(mpPage,PatrolOrderDO.class,wrapper);
        pageResult.setList(drillLogList.getRecords());
        pageResult.setTotal(drillLogList.getTotal());
        return pageResult;
    }

    default List<PatrolOrderDO> selectListByReqVO(PatrolOrderListReqVO pageReqVO){
        LambdaQueryWrapper<PatrolOrderDO> lqw= Wrappers.lambdaQuery();
        if (StringUtils.isNotEmpty(pageReqVO.getOrderNumber())){
            lqw.eq(true,PatrolOrderDO::getOrderNumber,pageReqVO.getOrderNumber());
        }
        if (pageReqVO.getUserId()!=null){
            lqw.eq(true,PatrolOrderDO::getUserId,pageReqVO.getUserId());
        }
        if (pageReqVO.getCompleteStartTime()!=null&&pageReqVO.getCompleteEndTime()!=null){
            lqw.ge(true,PatrolOrderDO::getCompleteStartTime,pageReqVO.getCompleteStartTime());
            lqw.lt(true,PatrolOrderDO::getCompleteEndTime,pageReqVO.getCompleteEndTime());
        }
        return selectList(lqw);
    }
}