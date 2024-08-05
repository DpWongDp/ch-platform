package com.sn.platform.module.energy.service.productdevicerelation;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceProductInfoDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.product.ProductCategoryApi;
import com.sn.platform.module.assets.api.product.dto.ProductDeviceRepDTO;
import com.sn.platform.module.assets.api.product.dto.ProductDeviceRespDTO;
import com.sn.platform.module.assets.api.product.dto.ProductRepDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.energy.controller.admin.productdevicerelation.vo.*;
import com.sn.platform.module.energy.convert.productdevicerelation.ProductDeviceRelationConvert;
import com.sn.platform.module.energy.dal.dataobject.productdevicerelation.ProductDeviceRelationDO;
import com.sn.platform.module.energy.dal.mysql.productdevicerelation.ProductDeviceRelationMapper;
import com.sn.platform.module.energy.enums.DataTypeConstants;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.PRODUCT_DEVICE_RELATION_NOT_EXISTS;

/**
 * 设备用能配置和设备关联 Service 实现类
 *
 * @author 生产安全
 */
@Service
@Validated
public class ProductDeviceRelationServiceImpl implements ProductDeviceRelationService {

    @Resource
    private ProductDeviceRelationMapper productDeviceRelationMapper;
    @Resource
    private ProductCategoryApi productCategoryApi;
    @Resource
    private DeviceApi deviceApi;

    @Override
    public Boolean createProductDeviceRelation(ProductDeviceCreateReqVO createReqVO) {
        LambdaQueryWrapper<ProductDeviceRelationDO> lambdaQueryWrapper = Wrappers.<ProductDeviceRelationDO>lambdaQuery()
                .eq(ProductDeviceRelationDO::getProductId, createReqVO.getProductId())
                .eq(ProductDeviceRelationDO::getType, createReqVO.getType());
        productDeviceRelationMapper.delete(lambdaQueryWrapper);
        // 插入
        if (CollectionUtil.isNotEmpty(createReqVO.getList())) {
            List<ProductDeviceRelationDO> productDeviceRelation = ProductDeviceRelationConvert.INSTANCE.convertLists(createReqVO.getList());
            for (ProductDeviceRelationDO productDO : productDeviceRelation) {
                productDO.setProductId(createReqVO.getProductId());
                productDO.setType(createReqVO.getType());
            }
            productDeviceRelationMapper.insertBatch(productDeviceRelation);
        }
        // 返回
        return true;
    }

    @Override
    public void updateProductDeviceRelation(ProductDeviceRelationUpdateReqVO updateReqVO) {
        // 校验存在
        validateProductDeviceRelationExists(updateReqVO.getId());
        // 更新
        ProductDeviceRelationDO updateObj = ProductDeviceRelationConvert.INSTANCE.convert(updateReqVO);
        productDeviceRelationMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductDeviceRelation(Long id) {
        // 校验存在
        validateProductDeviceRelationExists(id);
        // 删除
        productDeviceRelationMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private ProductDeviceRelationDO validateProductDeviceRelationExists(Long id) {
        ProductDeviceRelationDO result = productDeviceRelationMapper.selectById(id);
        if (result == null) {
            throw exception(PRODUCT_DEVICE_RELATION_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchProductDeviceRelation(Set<Long> ids) {
        // 校验存在
        validateProductDeviceRelationExists(ids);
        // 删除
        productDeviceRelationMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<ProductDeviceRelationDO> validateProductDeviceRelationExists(Set<Long> ids) {
        List<ProductDeviceRelationDO> resultList = productDeviceRelationMapper
                .selectList(ProductDeviceRelationDO::getId, ids);
        Set<Long> idResult = resultList
                .stream()
                .map(ProductDeviceRelationDO::getId)
                .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
                    PRODUCT_DEVICE_RELATION_NOT_EXISTS.getCode(),
                    PRODUCT_DEVICE_RELATION_NOT_EXISTS.getMsg()
                            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public ProductDeviceRelationDO getProductDeviceRelation(Long id) {
        return productDeviceRelationMapper.selectById(id);
    }

    @Override
    public List<ProductDeviceRelationDO> getProductDeviceRelationList(Collection<Long> ids) {
        return productDeviceRelationMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProductDeviceRespVO> getProductDeviceRelationPage(ProductDeviceRelationPageReqVO pageReqVO) {
        PageResult<ProductDeviceRespVO> pageResult = new PageResult<>();
        List<ProductDeviceRespVO> list = new ArrayList<>();
        if (StringUtils.isNotEmpty(pageReqVO.getProductDeviceCode())) {
            ProductDeviceRepDTO productDeviceRepDTO = new ProductDeviceRepDTO();
            productDeviceRepDTO.setPageNo(pageReqVO.getPageNo());
            productDeviceRepDTO.setPageSize(pageReqVO.getPageSize());
            productDeviceRepDTO.setProductDeviceCode(pageReqVO.getProductDeviceCode());
            productDeviceRepDTO.setProductDeviceName(pageReqVO.getProductOrDeviceName());
            // 获取产品设备树分解后的列表
            CommonResult<PageResult<ProductDeviceRespDTO>> pageResultCommonResult = productCategoryApi.getTreeListPage(productDeviceRepDTO);
            PageResult<ProductDeviceRespDTO> dtoPageResult = pageResultCommonResult.getData();
            if (ObjectUtil.isNotNull(dtoPageResult) && CollectionUtil.isNotEmpty(dtoPageResult.getList())) {
                for (ProductDeviceRespDTO respDTO : dtoPageResult.getList()) {
                    ProductDeviceRespVO respVO = new ProductDeviceRespVO();
                    respVO.setProductOrDeviceId(respDTO.getProductOrDeviceId());
                    respVO.setProductOrDeviceName(respDTO.getProductOrDeviceName());
                    if (respDTO.getType() == 1) {
                        Long parentId = productCategoryApi.getProductCategory(respVO.getProductOrDeviceId()).getData().getParentId();
                        respVO.setUpOneLevelName(productCategoryApi.getProductCategory(parentId).getData().getCategoryName());
                    } else {
                        respVO.setUpOneLevelName(productCategoryApi.getProductCategoryByDeviceId(respDTO.getProductOrDeviceId().intValue()).getData().getCategoryName());
                    }
                    respVO.setType(respDTO.getType());
                    LambdaQueryWrapper<ProductDeviceRelationDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, ProductDeviceRelationDO::getProductId, respDTO.getProductOrDeviceId());
                    respVO.setDeviceNum(productDeviceRelationMapper.selectCount(lqw));
                    list.add(respVO);
                }
                if (StringUtils.isNotEmpty(pageReqVO.getProductOrDeviceName())) {
                    list = list.stream().filter(ProductDeviceRespVO -> ProductDeviceRespVO.getProductOrDeviceName().contains(pageReqVO.getProductOrDeviceName()))
                            .collect(Collectors.toList());
                }
                pageResult.setList(list);
                pageResult.setTotal(dtoPageResult.getTotal());

            } else {
                SpaceDevicePageReqDTO spaceDevicePageReqDTO = new SpaceDevicePageReqDTO();
                spaceDevicePageReqDTO.setProductCategory(pageReqVO.getProductDeviceCode());
                spaceDevicePageReqDTO.setPageNo(pageReqVO.getPageNo());
                spaceDevicePageReqDTO.setPageSize(pageReqVO.getPageSize());
                spaceDevicePageReqDTO.setDeviceName(pageReqVO.getProductOrDeviceName());
                CommonResult<PageResult<DeviceRespDTO>> deviceTreeList = deviceApi.getDeviceTreebyProductCategoryCode(spaceDevicePageReqDTO);
                List<DeviceRespDTO> treeList = deviceTreeList.getData().getList();
                List<ProductDeviceRespVO> finalList = new ArrayList<>();
                if (CollectionUtil.isNotEmpty(treeList)) {
                    treeList.forEach(e -> {
                        ProductDeviceRespVO respVO = new ProductDeviceRespVO();
                        respVO.setProductOrDeviceId(e.getId());
                        respVO.setProductOrDeviceName(e.getDeviceName());
                        respVO.setType(DataTypeConstants.DEVICE_TYPE);
                        respVO.setUpOneLevelName(productCategoryApi.getProductCategoryByDeviceId(e.getId().intValue()).getData().getCategoryName());
                        LambdaQueryWrapper<ProductDeviceRelationDO> lqw = Wrappers.lambdaQuery();
                        lqw.eq(true, ProductDeviceRelationDO::getProductId, e.getId());
                        respVO.setDeviceNum(productDeviceRelationMapper.selectCount(lqw));
                        finalList.add(respVO);
                    });
                }
                pageResult.setList(finalList);
                pageResult.setTotal(deviceTreeList.getData().getTotal());
            }
        }
        return pageResult;
    }

    @Override
    public List<ProductDeviceRelationDO> getProductDeviceRelationList(ProductDeviceRelationExportReqVO exportReqVO) {
        return productDeviceRelationMapper.selectList(exportReqVO);
    }

    @Override
    public List<ProductDeviceRelationDO> getAllProductDeviceRelationList() {
        return productDeviceRelationMapper.selectList(new ProductDeviceRelationExportReqVO());
    }
    
    @Override
    public BaseMapperX<ProductDeviceRelationDO> getBaseMapper() {
        return productDeviceRelationMapper;
    }

    @Override
    public List<ProductRepDTO> getProductByCategoryId(Long productCategoryId) {
        if(null == productCategoryId){
            return null;
        }

        List<ProductDeviceRelationDO> deviceRelationList = productDeviceRelationMapper
                .selectList(Wrappers.<ProductDeviceRelationDO>lambdaQuery()
                .eq(ProductDeviceRelationDO::getProductId, productCategoryId)
                .eq(ProductDeviceRelationDO::getType, 1));
        if(deviceRelationList == null || deviceRelationList.size() <= 0){
            return null;
        }

        List<DeviceProductInfoDTO> productList = deviceApi.getProductInfoByDeviceIds(deviceRelationList
                .stream().map(ProductDeviceRelationDO::getDeviceId)
                .collect(Collectors.toSet())).getCheckedData();
        if(productList == null || productList.size() <= 0){
            return null;
        }
        return ProductDeviceRelationConvert.INSTANCE.converList(productList);
    }
}
