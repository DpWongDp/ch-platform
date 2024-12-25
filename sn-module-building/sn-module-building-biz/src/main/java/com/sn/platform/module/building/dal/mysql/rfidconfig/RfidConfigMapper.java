package com.sn.platform.module.building.dal.mysql.rfidconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigPageReqVO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * RFID信息管理 Mapper
 *
 * @author 顺德农商行
 */
@Mapper
public interface RfidConfigMapper extends BaseMapperX<RfidConfigDO> {

    default PageResult<RfidConfigDO> selectPage(RfidConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RfidConfigDO>()
                .eqIfPresent(RfidConfigDO::getRfidCode, reqVO.getRfidCode())
                .likeIfPresent(RfidConfigDO::getRfidName, reqVO.getRfidName())
                .eqIfPresent(RfidConfigDO::getSpaceId, reqVO.getSpaceId())
                .likeIfPresent(RfidConfigDO::getSpaceName, reqVO.getSpaceName())
                .eqIfPresent(RfidConfigDO::getRemarks, reqVO.getRemarks())
                .eqIfPresent(RfidConfigDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(RfidConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(RfidConfigDO::getId));
    }

}