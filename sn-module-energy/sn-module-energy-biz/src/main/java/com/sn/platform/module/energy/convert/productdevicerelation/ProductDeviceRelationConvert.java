package com.sn.platform.module.energy.convert.productdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.assets.api.product.dto.ProductRepDTO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceRelationCreateReqVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceRelationExcelVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceRelationRespVO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.ProductDeviceRelationUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 设备用能配置和设备关联 Convert
 *
 * @author 生产安全
 */
@Mapper
public interface ProductDeviceRelationConvert {

    ProductDeviceRelationConvert INSTANCE = Mappers.getMapper(ProductDeviceRelationConvert.class);

    ProductDeviceRelationDO convert(ProductDeviceRelationCreateReqVO bean);
    List<ProductDeviceRelationDO> convertLists(List<ProductDeviceRelationCreateReqVO> bean);

    ProductDeviceRelationDO convert(ProductDeviceRelationUpdateReqVO bean);

    ProductDeviceRelationRespVO convert(ProductDeviceRelationDO bean);

    List<ProductDeviceRelationRespVO> convertList(List<ProductDeviceRelationDO> list);

    PageResult<ProductDeviceRelationRespVO> convertPage(PageResult<ProductDeviceRelationDO> page);

    List<ProductDeviceRelationExcelVO> convertList02(List<ProductDeviceRelationDO> list);

    List<ProductRepDTO> converList(List<DeviceProductInfoDTO> bean);
}
