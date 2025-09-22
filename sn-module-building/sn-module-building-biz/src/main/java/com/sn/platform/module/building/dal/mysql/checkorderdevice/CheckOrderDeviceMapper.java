package com.sn.platform.module.building.dal.mysql.checkorderdevice;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.checkorder.vo.CheckOrderDeviceTypeRespVO;
import com.sn.platform.module.building.controller.admin.checkorderdevice.vo.CheckOrderDevicePageReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.checkorder.CheckOrderDO;
import com.sn.platform.module.building.dal.dataobject.checkorderdevice.CheckOrderDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产盘点设备 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface CheckOrderDeviceMapper extends BaseMapperX<CheckOrderDeviceDO> {

    default PageResult<CheckOrderDeviceDO> selectPage(CheckOrderDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CheckOrderDeviceDO>()
                .eqIfPresent(CheckOrderDeviceDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(CheckOrderDeviceDO::getPropertyId, reqVO.getPropertyId())
                .betweenIfPresent(CheckOrderDeviceDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(CheckOrderDeviceDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(CheckOrderDeviceDO::getStatus, reqVO.getStatus())
                .neIfPresent(CheckOrderDeviceDO::getStatus, reqVO.getAlreadyStatus())
                .eqIfPresent(CheckOrderDeviceDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(CheckOrderDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckOrderDeviceDO::getId));
    }

    default PageResult<CheckOrderDeviceDO> selectLeftPage(CheckOrderDevicePageReqVO reqVO) {
        MPJLambdaWrapper<CheckOrderDeviceDO> mpjLambdaWrapper = new MPJLambdaWrapper<CheckOrderDeviceDO>()
                .selectAll(CheckOrderDeviceDO.class)
                .leftJoin(AccountDO.class, AccountDO::getId, CheckOrderDeviceDO::getPropertyId)
                .leftJoin(CheckOrderDO.class, CheckOrderDO::getId, CheckOrderDeviceDO::getOrderId)
                .eq(ObjectUtil.isNotEmpty(reqVO.getStatus()), CheckOrderDeviceDO::getStatus, reqVO.getStatus())
                .like(ObjectUtil.isNotEmpty(reqVO.getPropertyCode()), AccountDO::getPropertyCode, reqVO.getPropertyCode())
                .like(ObjectUtil.isNotEmpty(reqVO.getPlanName()), CheckOrderDO::getPlanName, reqVO.getPlanName()).orderByDesc(CheckOrderDO::getCompleteStartTime);
        if (ObjectUtil.isNotEmpty(reqVO.getStartTime()) && reqVO.getStartTime().length > 0) {
            mpjLambdaWrapper.ge(ObjectUtil.isNotEmpty(reqVO.getStartTime()), CheckOrderDO::getCompleteStartTime, reqVO.getStartTime()[0]);
        }
        if (ObjectUtil.isNotEmpty(reqVO.getEndTime()) && reqVO.getEndTime().length > 0) {
            mpjLambdaWrapper.lt(ObjectUtil.isNotEmpty(reqVO.getEndTime()), CheckOrderDO::getCompleteEndTime, reqVO.getEndTime()[0]);
        }
        IPage<CheckOrderDeviceDO> page = this.selectJoinPage(new Page<CheckOrderDeviceDO>(reqVO.getPageNo(), reqVO.getPageSize()), CheckOrderDeviceDO.class, mpjLambdaWrapper);
        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    CheckOrderDeviceTypeRespVO selectTotalByOrderId(Long orderId);

    default List<CheckOrderDeviceDO> selectCheckOrderList(CheckOrderDevicePageReqVO reqVO) {
        LambdaQueryWrapper<CheckOrderDeviceDO> lqw = Wrappers.lambdaQuery();
        if (ObjectUtil.isNotEmpty(reqVO.getOrderId())) {
            lqw.eq(true, CheckOrderDeviceDO::getOrderId, reqVO.getOrderId());
        }
        lqw.orderByDesc(CheckOrderDeviceDO::getId);
        return selectList(lqw);
    }

    default List<CheckOrderDeviceDO> selectCheckOrderDeviceList(CheckOrderDevicePageReqVO reqVO) {
        LambdaQueryWrapper<CheckOrderDeviceDO> lqw = Wrappers.lambdaQuery();
        if (ObjectUtil.isNotEmpty(reqVO.getOrderId())) {
            lqw.eq(true, CheckOrderDeviceDO::getOrderId, reqVO.getOrderId());
        }
        lqw.orderByDesc(CheckOrderDeviceDO::getId);
        return selectList(lqw);
    }
}