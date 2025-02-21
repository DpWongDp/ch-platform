package com.sn.platform.module.building.dal.mysql.usebill;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillPageReqVO;
import com.sn.platform.module.building.dal.dataobject.usebill.UseBillDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产领用退库管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface UseBillMapper extends BaseMapperX<UseBillDO> {

    default PageResult<UseBillDO> selectPage(UseBillPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<UseBillDO>()
                .eqIfPresent(UseBillDO::getUseNumber, reqVO.getUseNumber())
                .eqIfPresent(UseBillDO::getNumbers, reqVO.getNumbers())
                .eqIfPresent(UseBillDO::getUseUserId, reqVO.getUseUserId())
                .eqIfPresent(UseBillDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(UseBillDO::getUseTime, reqVO.getUseTime())
                .eqIfPresent(UseBillDO::getType, reqVO.getType())
                .eqIfPresent(UseBillDO::getInstanceId, reqVO.getInstanceId())
                .eqIfPresent(UseBillDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(UseBillDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(UseBillDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(UseBillDO::getId));
    }
    default List<UseBillDO> selectListByReqVO(UseBillPageReqVO reqVO) {
        LambdaQueryWrapper<UseBillDO> lqw= Wrappers.lambdaQuery();
        if (ObjectUtil.isNotEmpty(reqVO.getUseNumber())){
            lqw.eq(true,UseBillDO::getUseNumber,reqVO.getUseNumber());
        }
        if (ObjectUtil.isNotEmpty(reqVO.getUseUserId())){
            lqw.eq(true,UseBillDO::getUseUserId,reqVO.getUseUserId());
        }
        if (ObjectUtil.isNotEmpty(reqVO.getType())){
            lqw.eq(true,UseBillDO::getType,reqVO.getType());
        }
        if (ObjectUtil.isNotEmpty(reqVO.getUseTime())&&reqVO.getUseTime().length>0){
            lqw.ge(true,UseBillDO::getUseTime,reqVO.getUseTime()[0]);
            lqw.lt(true,UseBillDO::getUseTime,reqVO.getUseTime()[1]);
        }
        if (ObjectUtil.isNotEmpty(reqVO.getStatus())){
            lqw.eq(true,UseBillDO::getStatus,reqVO.getStatus());
        }
        if (reqVO.getCreator()!=null){
            lqw.eq(true,UseBillDO::getCreator,reqVO.getCreator());
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCreateTime())&&reqVO.getCreateTime().length>0){
            lqw.ge(true,UseBillDO::getCreateTime,reqVO.getCreateTime()[0]);
            lqw.lt(true,UseBillDO::getCreateTime,reqVO.getCreateTime()[1]);
        }
        lqw.orderByDesc(UseBillDO::getId);
        return selectList(lqw);
    }
}