package com.sn.platform.module.energy.dal.mysql.productdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceRelationExportReqVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceRelationPageReqVO;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 设备用能配置和设备关联 Mapper
 *
 * @author 生产安全
 */
@Mapper
public interface ProductDeviceRelationMapper extends BaseMapperX<ProductDeviceRelationDO> {

    default PageResult<ProductDeviceRelationDO> selectPage(ProductDeviceRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductDeviceRelationDO>()
                .eqIfPresent(ProductDeviceRelationDO::getProductId, reqVO.getProductId())
                .likeIfPresent(ProductDeviceRelationDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ProductDeviceRelationDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(ProductDeviceRelationDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(ProductDeviceRelationDO::getType, reqVO.getType())
                .orderByDesc(ProductDeviceRelationDO::getId));
    }

    default List<ProductDeviceRelationDO> selectList(ProductDeviceRelationExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<ProductDeviceRelationDO>()
                .eqIfPresent(ProductDeviceRelationDO::getProductId, reqVO.getProductId())
                .likeIfPresent(ProductDeviceRelationDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ProductDeviceRelationDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(ProductDeviceRelationDO::getDeviceName, reqVO.getDeviceName())
                .eqIfPresent(ProductDeviceRelationDO::getType, reqVO.getType())
                .orderByDesc(ProductDeviceRelationDO::getId));
    }

}
