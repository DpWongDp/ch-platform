package com.sn.platform.module.building.dal.mysql.checkorder;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.github.yulichang.toolkit.MPJWrappers;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.mybatis.core.util.MyBatisUtils;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderPageReqVO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import com.sn.platform.module.building.dal.dataobject.checkorderdevice.CheckOrderDeviceDO;
import com.sn.platform.module.building.dal.dataobject.patrolorder.PatrolOrderDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资产盘点工单 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface CheckOrderMapper extends BaseMapperX<CheckOrderDO> {

    default PageResult<CheckOrderDO> selectPage(CheckOrderPageReqVO reqVO) {
        LambdaQueryWrapperX<CheckOrderDO> lqw =new LambdaQueryWrapperX<CheckOrderDO>();
        lqw.eqIfPresent(CheckOrderDO::getOrderNumber, reqVO.getOrderNumber());
        lqw.likeIfPresent(CheckOrderDO::getPlanName, reqVO.getPlanName());
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime())&&reqVO.getCompleteStartTime().length>0){
            lqw.ge(true,CheckOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteEndTime())&&reqVO.getCompleteEndTime().length>0){
            lqw.lt(true,CheckOrderDO::getCompleteEndTime,reqVO.getCompleteEndTime()[0]);
        }
        lqw.eqIfPresent(CheckOrderDO::getUserId, reqVO.getUserId());
        lqw.likeIfPresent(CheckOrderDO::getUserName, reqVO.getUserName());
        lqw.eqIfPresent(CheckOrderDO::getStatus, reqVO.getStatus());
        lqw.eqIfPresent(CheckOrderDO::getRemarks, reqVO.getRemarks());
        lqw.eqIfPresent(CheckOrderDO::getInstanceId, reqVO.getInstanceId());
        lqw.betweenIfPresent(CheckOrderDO::getCreateTime, reqVO.getCreateTime());
        lqw.orderByDesc(CheckOrderDO::getId);
            return selectPage(reqVO,lqw);
    }
    default PageResult<CheckOrderDO> selectLeftPage(CheckOrderPageReqVO reqVO) {
        PageResult<CheckOrderDO> pageResult=new PageResult<>();
        MPJLambdaWrapper<CheckOrderDO> wrapper = MPJWrappers.lambdaJoin();
        wrapper.select(CheckOrderDeviceDO::getStatus).select(CheckOrderDO::getOrderNumber)
                .select(CheckOrderDO::getPlanName).select(CheckOrderDO::getCompleteStartTime)
                .select(CheckOrderDO::getCompleteEndTime).select(CheckOrderDO::getUserId)
                .select(CheckOrderDO::getUserName);
        wrapper.leftJoin(CheckOrderDeviceDO.class,CheckOrderDeviceDO::getOrderId,CheckOrderDO::getId);
        wrapper.eq(true, PatrolOrderDO::getDeleted,0);
        if (reqVO.getPropertyId()!=null){
            wrapper.eq(true,CheckOrderDeviceDO::getPropertyId,reqVO.getPropertyId());
        }
        if (reqVO.getPlanName()!=null){
            wrapper.like(true,CheckOrderDO::getPlanName,reqVO.getPlanName());
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteStartTime())&&reqVO.getCompleteStartTime().length>0){
            wrapper.ge(true,CheckOrderDO::getCompleteStartTime,reqVO.getCompleteStartTime()[0]);
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCompleteEndTime())&&reqVO.getCompleteEndTime().length>0){
            wrapper.lt(true,CheckOrderDO::getCompleteEndTime,reqVO.getCompleteEndTime()[0]);
        }
        if (reqVO.getUserId()!=null){
            wrapper.eq(true,CheckOrderDO::getUserId,reqVO.getUserId());
        }
        if (reqVO.getStatus()!=null){
            wrapper.eq(true,CheckOrderDO::getStatus,reqVO.getStatus());
        }
        // MyBatis Plus 查询
        IPage<CheckOrderDO> mpPage = MyBatisUtils.buildPage(reqVO);
        IPage<CheckOrderDO> drillLogList=this.selectJoinPage(mpPage,CheckOrderDO.class,wrapper);
        pageResult.setList(drillLogList.getRecords());
        pageResult.setTotal(drillLogList.getTotal());
        return pageResult;
    }
}