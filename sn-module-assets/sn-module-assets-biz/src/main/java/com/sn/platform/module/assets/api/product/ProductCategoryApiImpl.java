package com.sn.platform.module.assets.api.product;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.tenant.core.aop.TenantIgnore;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryAndDeviceReqDTO;
import com.sn.platform.module.assets.api.product.dto.ProductCategoryRespDTO;
import com.sn.platform.module.assets.api.product.dto.ProductDeviceRepDTO;
import com.sn.platform.module.assets.api.product.dto.ProductDeviceRespDTO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryDeviceTreeRespVO;
import com.sn.platform.module.assets.convert.product.ProductCategoryConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryTreeDO;
import com.sn.platform.module.assets.enums.product.CategoryTypeConstants;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.assets.service.product.ProductCategoryService;
import org.apache.commons.lang.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class ProductCategoryApiImpl implements ProductCategoryApi {

    @Resource
    private ProductCategoryService productCategoryService;
    @Resource
    private DeviceService deviceService;

    @TenantIgnore
    @Override
    public CommonResult<List<ProductCategoryRespDTO>> getTree(String id) {
        List<ProductCategoryTreeDO> list = productCategoryService.getProductCategoryTree(id, null);
        return success(ProductCategoryConvert.INSTANCE.
                convertListDto(
                        ProductCategoryConvert.INSTANCE.buildProductTree(id, list, false)
                )
        );
    }

    @Override
    public CommonResult<PageResult<ProductDeviceRespDTO>> getTreeListPage(ProductDeviceRepDTO productDeviceRepDTO) {
        List<ProductCategoryDeviceTreeRespVO> list=productCategoryService.getProductTreeOnCode(productDeviceRepDTO.getProductDeviceCode());
        List<ProductDeviceRespDTO> dtoList=new ArrayList<>();
        PageResult<ProductDeviceRespDTO> page=new PageResult<>();
        int startIndex = (productDeviceRepDTO.getPageNo() - 1) * productDeviceRepDTO.getPageSize(); // 计算起始索引
        List<ProductCategoryDeviceTreeRespVO> flatList = productCategoryService.flattenList(list);
        for (ProductCategoryDeviceTreeRespVO respVO:flatList) {
            ProductDeviceRespDTO productDeviceRespDTO=new ProductDeviceRespDTO();
            productDeviceRespDTO.setProductOrDeviceId(respVO.getId());
            if (StringUtils.isNotBlank(respVO.getCategoryName())){
                productDeviceRespDTO.setType(1);
            }else {
                productDeviceRespDTO.setType(2);

            }
            productDeviceRespDTO.setProductOrDeviceName(respVO.getLabel());
            dtoList.add(productDeviceRespDTO);
        }
            if (StringUtils.isNotEmpty(productDeviceRepDTO.getProductDeviceName())){
                dtoList=dtoList.stream().filter(ProductDeviceRespDTO -> ProductDeviceRespDTO.getProductOrDeviceName().contains(productDeviceRepDTO.getProductDeviceName()))
                    .collect(Collectors.toList());
        }
        List<ProductDeviceRespDTO> collect = dtoList.stream().skip(startIndex).limit(Long.valueOf(productDeviceRepDTO.getPageSize())).collect(Collectors.toList());
        page.setList(collect);
        page.setTotal(Long.valueOf(dtoList.size()));
        return success(page);
    }

    @Override
    public CommonResult<ProductCategoryRespDTO> getProductCategory(String id) {
        ProductCategoryDO productCategoryDO=productCategoryService.getProductCategory(id.toString());
        return success(ProductCategoryConvert.INSTANCE.convertDTO(productCategoryDO));
    }

    @Override
    public CommonResult<ProductCategoryRespDTO> getProductCategoryByCode(String code) {
        ProductCategoryDO productCategoryDO= productCategoryService.getProductCategory(code);
        return success(ProductCategoryConvert.INSTANCE.convertDTO(productCategoryDO));
    }

    @Override
    public CommonResult<ProductCategoryRespDTO> getProductCategoryByDeviceId(String id) {
        ProductCategoryDO productCategoryDO= productCategoryService.getProductCategoryByDeviceId(id);
        return success(ProductCategoryConvert.INSTANCE.convertDTO(productCategoryDO));
    }
    
    @Override
    public CommonResult<List<ProductDeviceRespDTO>> getSonProductCategory(ProductCategoryAndDeviceReqDTO reqDTO) {
        List<ProductDeviceRespDTO> resultList = new ArrayList<>();

        if (Objects.equals(reqDTO.getType(), CategoryTypeConstants.PRODUCT_CATEGORY)) {
            // 通过分类 code 查找产品分类信息
            ProductCategoryDO parentCategoryDO = productCategoryService.getBaseMapper()
                    .selectOne(ProductCategoryDO::getCategoryCode, reqDTO.getCode());
            List<ProductCategoryDO> subCategoryList = productCategoryService.getBaseMapper()
                    .selectList(ProductCategoryDO::getParentId, parentCategoryDO.getId());
            if (CollectionUtil.isNotEmpty(subCategoryList)) {
                List<ProductDeviceRespDTO> productDeviceRespDTOList = subCategoryList
                        .stream()
                        .map(cate -> ProductDeviceRespDTO.of(cate.getId(), cate.getCategoryCode(),
                                cate.getCategoryName(), CategoryTypeConstants.PRODUCT_CATEGORY))
                        .toList();
                resultList.addAll(productDeviceRespDTOList);
            } else {
                // 产品分类的下级可能是产品分类，也可能是设备，需要重复查找
                // 通过设备 code 查找设备信息
                List<DeviceDO> deviceDOList = deviceService.getDeviceListByCategoryCode(reqDTO.getCode());
                if (CollectionUtil.isNotEmpty(deviceDOList)) {
                    List<ProductDeviceRespDTO> productDeviceRespDTOList = deviceDOList.stream()
                            .map(dev -> ProductDeviceRespDTO.of(
                                    dev.getId(), dev.getDeviceCode(), dev.getDeviceName(), CategoryTypeConstants.DEVICE))
                            .toList();
                    resultList.addAll(productDeviceRespDTOList);
                }
            }
        }
        
        // 设备类型查找
        if (Objects.equals(reqDTO.getType(), CategoryTypeConstants.DEVICE)) {
            // 通过设备 code 查找设备信息
            List<DeviceDO> deviceDOList = deviceService.getBaseMapper()
                    .selectList(DeviceDO::getDeviceCode, reqDTO.getCode());
            if (CollectionUtil.isNotEmpty(deviceDOList)) {
                List<ProductDeviceRespDTO> productDeviceRespDTOList = deviceDOList.stream()
                        .map(dev -> ProductDeviceRespDTO.of(
                                dev.getId(), dev.getDeviceCode(), dev.getDeviceName(), CategoryTypeConstants.DEVICE))
                        .collect(Collectors.toList());
                resultList.addAll(productDeviceRespDTOList);
            }
        }

        return success(resultList);
    }

    @Override
    public CommonResult<List<ProductCategoryRespDTO>> getFirstLevelList() {
        List<ProductCategoryDO> categoryList = productCategoryService.getFirstLevelProductCategory();
        List<ProductCategoryRespDTO> resultList = BeanUtil.copyToList(categoryList, ProductCategoryRespDTO.class);
        return success(resultList);
    }

    /**
     * 根据id获取产品分类
     * @param id 主键
     * @return
     */
    @Override
    public CommonResult<ProductCategoryRespDTO> getProductCategoryById(String id) {
        ProductCategoryDO productCategoryDO=productCategoryService.getProductCategoryById(id);
        return success(ProductCategoryConvert.INSTANCE.convertDTO(productCategoryDO));
    }
}
