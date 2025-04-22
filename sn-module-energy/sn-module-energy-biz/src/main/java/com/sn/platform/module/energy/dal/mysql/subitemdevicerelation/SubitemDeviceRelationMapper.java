package com.sn.platform.module.energy.dal.mysql.subitemdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationExportReqVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 分项用能配置 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface SubitemDeviceRelationMapper extends BaseMapperX<SubitemDeviceRelationDO> {

    default PageResult<SubitemDeviceRelationDO> selectPage(SubitemDeviceRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SubitemDeviceRelationDO>()
                .eqIfPresent(SubitemDeviceRelationDO::getSubitemId, reqVO.getSubitemId())
                .eqIfPresent(SubitemDeviceRelationDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(SubitemDeviceRelationDO::getType, reqVO.getType())
                .orderByDesc(SubitemDeviceRelationDO::getId));
    }

    default List<SubitemDeviceRelationDO> selectList(SubitemDeviceRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<SubitemDeviceRelationDO>()
                .eqIfPresent(SubitemDeviceRelationDO::getSubitemId, reqVO.getSubitemId())
                .eqIfPresent(SubitemDeviceRelationDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(SubitemDeviceRelationDO::getType, reqVO.getType())
                .orderByDesc(SubitemDeviceRelationDO::getId));
    }

    /**
     * 通过subitem_id递归查询所有相关设备
     * @param subItemId 分项ID
     * @return 相关的设备分项关系
     */
    List<SubitemDeviceRelationDO> selectAllRelatedDevices(@Param("subItemId") Long subItemId);

}
