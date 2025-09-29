package com.sn.platform.module.building.dal.mysql.checkeventalarm;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.checkeventalarm.vo.CheckEventAlarmPageReqVO;
import com.sn.platform.module.building.dal.dataobject.checkeventalarm.CheckEventAlarmDO;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 盘点告警信息管理 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface CheckEventAlarmMapper extends BaseMapperX<CheckEventAlarmDO> {

    default PageResult<CheckEventAlarmDO> selectPage(CheckEventAlarmPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CheckEventAlarmDO>()
                .eqIfPresent(CheckEventAlarmDO::getOrderCode, reqVO.getOrderCode())
                .likeIfPresent(CheckEventAlarmDO::getOrderName, reqVO.getOrderName())
                .betweenIfPresent(CheckEventAlarmDO::getAlarmTime, reqVO.getAlarmTime())
                .betweenIfPresent(CheckEventAlarmDO::getKeepWatchTime, reqVO.getKeepWatchTime())
                .eqIfPresent(CheckEventAlarmDO::getAlarmContent, reqVO.getAlarmContent())
                .eqIfPresent(CheckEventAlarmDO::getStatus, reqVO.getStatus())
                .eqIfPresent(CheckEventAlarmDO::getAssetNumber, reqVO.getAssetNumber())
                .likeIfPresent(CheckEventAlarmDO::getAssetName, reqVO.getAssetName())
                .eqIfPresent(CheckEventAlarmDO::getHandleUser, reqVO.getHandleUser())
                .eqIfPresent(CheckEventAlarmDO::getHandlePhone, reqVO.getHandlePhone())
                .eqIfPresent(CheckEventAlarmDO::getHandleUrl, reqVO.getHandleUrl())
                .eqIfPresent(CheckEventAlarmDO::getHandleRemarks, reqVO.getHandleRemarks())
                .likeIfPresent(CheckEventAlarmDO::getAlarmCode, reqVO.getAlarmCode())
                .betweenIfPresent(CheckEventAlarmDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CheckEventAlarmDO::getId));
    }
    default List<CheckEventAlarmDO> selectListByReqVO(CheckEventAlarmPageReqVO reqVO) {
        LambdaQueryWrapper<CheckEventAlarmDO> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotEmpty(reqVO.getAlarmCode())){
            lqw.like(true,CheckEventAlarmDO::getAlarmCode,reqVO.getAlarmCode());
        }
        if (StringUtils.isNotEmpty(reqVO.getAssetName())){
            lqw.like(true,CheckEventAlarmDO::getAssetName,reqVO.getAssetName());
        }
        if (reqVO.getAlarmTime()!=null && reqVO.getAlarmTime().length > 1){
            lqw.ge(true,CheckEventAlarmDO::getAlarmTime,reqVO.getAlarmTime()[0]);
            lqw.lt(true,CheckEventAlarmDO::getAlarmTime,reqVO.getAlarmTime()[1]);
        }
        lqw.eq(ObjectUtil.isNotNull(reqVO.getStatus()), CheckEventAlarmDO::getStatus, reqVO.getStatus());
        return selectList(lqw);
    }

}