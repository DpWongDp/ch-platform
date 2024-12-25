package com.sn.platform.module.building.dal.mysql.storebill;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.storebill.vo.StoreBillPageReqVO;
import com.sn.platform.module.building.dal.dataobject.storebill.StoreBillDO;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 资产入库出库管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface StoreBillMapper extends BaseMapperX<StoreBillDO> {

    default PageResult<StoreBillDO> selectPage(StoreBillPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StoreBillDO>()
                .eqIfPresent(StoreBillDO::getStoreNumber, reqVO.getStoreNumber())
                .eqIfPresent(StoreBillDO::getStorageType, reqVO.getStorageType())
                .eqIfPresent(StoreBillDO::getStorageStoreId, reqVO.getStorageStoreId())
                .likeIfPresent(StoreBillDO::getStorageStoreName, reqVO.getStorageStoreName())
                .betweenIfPresent(StoreBillDO::getStoreTime, reqVO.getStoreTime())
                .eqIfPresent(StoreBillDO::getUseBillCode, reqVO.getUseBillCode())
                .eqIfPresent(StoreBillDO::getType, reqVO.getType())
                .eqIfPresent(StoreBillDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(StoreBillDO::getCreator, reqVO.getCreator())
                .betweenIfPresent(StoreBillDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StoreBillDO::getId));
    }
    default List<StoreBillDO> selectListByReqVO(StoreBillPageReqVO reqVO) {
        LambdaQueryWrapper<StoreBillDO> lqw= Wrappers.lambdaQuery();
       if (StringUtils.isNotEmpty(reqVO.getStoreNumber())){
           lqw.eq(true,StoreBillDO::getStoreNumber,reqVO.getStoreNumber());
       }
       if (reqVO.getStorageType()!=null){
           lqw.eq(true,StoreBillDO::getStorageType,reqVO.getStorageType());
       }
       if (StringUtils.isNotEmpty(reqVO.getStorageStoreName())){
           lqw.eq(true,StoreBillDO::getStorageStoreName,reqVO.getStorageStoreName());
        }
        if (reqVO.getType()!=null){
            lqw.eq(true,StoreBillDO::getType,reqVO.getType());
        }
        if ( ObjectUtil.isNotEmpty(reqVO.getStoreTime())&&reqVO.getStoreTime().length>0){
            lqw.gt(true,StoreBillDO::getStoreTime,reqVO.getStoreTime()[0]);
            lqw.lt(true,StoreBillDO::getStoreTime,reqVO.getStoreTime()[1]);
        }
        if (ObjectUtil.isNotEmpty(reqVO.getCreateTime())&&reqVO.getCreateTime().length>0){
            lqw.gt(true,StoreBillDO::getCreateTime,reqVO.getCreateTime()[0]);
            lqw.lt(true,StoreBillDO::getCreateTime,reqVO.getCreateTime()[1]);
        }
       return this.selectList(lqw);
    }
}