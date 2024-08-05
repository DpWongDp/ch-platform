package com.sn.platform.module.assets.convert.productplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.productplan.dto.ProductPlanReqDTO;
import com.sn.platform.module.assets.api.productplan.dto.ProductPlanRespDTO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.*;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产计划 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface ProductPlanConvert {

    ProductPlanConvert INSTANCE = Mappers.getMapper(ProductPlanConvert.class);

    ProductPlanDO convert(ProductPlanCreateReqVO bean);

    ProductPlanDO convert(ProductPlanUpdateReqVO bean);

    ProductPlanRespVO convert(ProductPlanDO bean);

    List<ProductPlanRespVO> convertList(List<ProductPlanDO> list);

    PageResult<ProductPlanRespVO> convertPage(PageResult<ProductPlanDO> page);

    List<ProductPlanExcelVO> convertList02(List<ProductPlanDO> list);

    List<ProductPlanRespDTO> convertListDto(List<ProductPlanDO> list);

    ProductPlanExportReqVO convertReqDto(ProductPlanReqDTO reqVOTemp);
}
