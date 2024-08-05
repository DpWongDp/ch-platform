package com.sn.platform.module.assets.convert.product;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.assets.api.product.dto.ProductRespDTO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductCreateReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductExcelVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductRespVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 产品信息 Convert
 *
 * @author lidongming
 */
@Mapper
public interface ProductConvert {

    ProductConvert INSTANCE = Mappers.getMapper(ProductConvert.class);

    ProductDO convert(ProductCreateReqVO bean);

    ProductDO convert(ProductUpdateReqVO bean);
    @Mappings(value = {
            @Mapping(source = "productName", target = "label")
    })
    ProductRespVO convert(ProductDO bean);

    List<ProductRespVO> convertList(List<ProductDO> list);

    PageResult<ProductRespVO> convertPage(PageResult<ProductDO> page);

    List<ProductExcelVO> convertList02(List<ProductDO> list);
    ProductRespDTO convertProductRespDTO(ProductDO productDO);

    List<ProductRespDTO> convertList03(List<ProductDO> productDO);

    List<ProductSimpleInfoDTO> convertSimple(List<ProductDO> product);
}
