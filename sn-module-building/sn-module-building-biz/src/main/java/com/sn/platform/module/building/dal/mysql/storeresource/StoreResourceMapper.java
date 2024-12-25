package com.sn.platform.module.building.dal.mysql.storeresource;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.storeresource.vo.StoreResourcePageReqVO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资产仓库台账信息中间 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface StoreResourceMapper extends BaseMapperX<StoreResourceDO> {

    default PageResult<StoreResourceDO> selectPage(StoreResourcePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StoreResourceDO>()
                .eqIfPresent(StoreResourceDO::getUseNumber, reqVO.getUseNumber())
                .eqIfPresent(StoreResourceDO::getPropertyId, reqVO.getPropertyId())
                .eqIfPresent(StoreResourceDO::getRemarks, reqVO.getRemarks())
                .betweenIfPresent(StoreResourceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StoreResourceDO::getId));
    }

}