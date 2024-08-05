package com.sn.platform.module.assets.api.productplan;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.productplan.dto.ProductPlanReqDTO;
import com.sn.platform.module.assets.api.productplan.dto.ProductPlanRespDTO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanExportReqVO;
import com.sn.platform.module.assets.convert.productplan.ProductPlanConvert;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import com.sn.platform.module.assets.service.productplan.ProductPlanService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class ProductPlanApiImpl implements ProductPlanApi {

    @Resource
    private ProductPlanService planService;

    @Override
    public CommonResult<List<ProductPlanRespDTO>> getList(ProductPlanReqDTO reqVOTemp) {
        ProductPlanExportReqVO reqVO = ProductPlanConvert.INSTANCE.convertReqDto(reqVOTemp);
        List<ProductPlanDO> list = planService.getProductPlanList(reqVO);
        return success(ProductPlanConvert.INSTANCE.convertListDto(list));
    }
}
