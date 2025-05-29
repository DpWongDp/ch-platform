package com.sn.platform.module.assets.service.product;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.google.common.annotations.VisibleForTesting;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryExportReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductCreateReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductExportReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductPageReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductUpdateReqVO;
import com.sn.platform.module.assets.convert.product.ProductConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.mysql.product.ProductMapper;
import com.sn.platform.module.assets.service.device.DeviceService;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.*;

/**
 * 产品信息 Service 实现类
 *
 * @author lidongming
 */
@Service
@Validated
public class ProductServiceImpl implements ProductService {

    private final static String CHILD = "childrenDevice";

    @Resource
    private ProductMapper productMapper;
    @Resource
    private ProductCategoryService productCategoryService;
    @Resource
    @Lazy // 解决循环依赖
    private DeviceService deviceService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProduct(ProductCreateReqVO createReqVO) {
        // 插入
        ProductDO product = ProductConvert.INSTANCE.convert(createReqVO);
        ProductCategoryDO productCategory
                = this.productCategoryService.getProductCategoryById(product.getClassifiedId());
        if(ObjectUtil.isNotNull(productCategory)){
            String categoryName = productCategory.getCategoryName();
            product.setClassifiedName(categoryName);
        }
        if (StringUtils.isNotBlank(createReqVO.getDeviceType()) && createReqVO.getDeviceType().equals(CHILD) && createReqVO.getParentId() == null) {
            throw exception(PRODUCT_PARENTS_NOT_NULL);
        }
        validateProductRepeat(product);
        productMapper.insert(product);
        // 返回
        return Long.valueOf(product.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduct(ProductUpdateReqVO updateReqVO) {
        // 校验存在
        validateProductExists(updateReqVO.getId());
        // 更新
        ProductDO updateObj = ProductConvert.INSTANCE.convert(updateReqVO);
        validateProductRepeat(updateObj);
        if(StrUtil.isBlank(updateObj.getMetadata())){
            updateObj.setMetadata(JSONUtil.createObj().toString());
        }
        productMapper.updateById(updateObj);
        if (StringUtils.isNotBlank(updateReqVO.getDeviceType()) && updateReqVO.getDeviceType().equals(CHILD) && updateReqVO.getParentId() == null) {
            throw exception(PRODUCT_PARENTS_NOT_NULL);
        }
        //更新设备物模型
        updateDeviceParam(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduct(String id) {
        // 校验存在
        validateProductExists(id);
        List<DeviceDO> deviceList = deviceService.getDeviceList(null, null, id.toString());
        if (deviceList.size() > 0) {
            throw exception("该产品分类存在设备依赖无法删除，请删除对应设备再试！！");
        }
        // 删除
        productMapper.deleteById(id);
    }

    private void validateProductExists(String id) {
        if (productMapper.selectById(id) == null) {
            throw exception(PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchProduct(Set<String> ids) {
        // 校验存在
        validateProductExists(ids);
        // 删除
        productMapper.deleteBatchIds(ids);
    }

    private void validateProductExists(Set<String> ids) {
        Set<String> idResult = productMapper
            .selectList(ProductDO::getId, ids)
            .stream()
            .map(ProductDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
                ErrorCode checkTypeNotExists = new ErrorCode(
                PRODUCT_NOT_EXISTS.getCode(),
                PRODUCT_NOT_EXISTS.getMsg()
                    .concat(SetUtils.disjunction(ids, idResult).toString())
                );
                throw exception(checkTypeNotExists);
            }
    }

    @Override
    public ProductDO getProductById(String id) {
        return productMapper.selectById(id);
    }

    @Override
    public ProductDO getProductByCode(String code) {
        LambdaQueryWrapper<ProductDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,ProductDO::getProductCode,code);
        return productMapper.selectOne(lqw);
    }

    @Override
    public List<ProductDO> getProductByCategoryCode(String categoryCode) {
        ProductCategoryDO productCategory = productCategoryService.getProductCategory(categoryCode);
        if(null != productCategory){
            LambdaQueryWrapper<ProductDO> lqw= Wrappers.lambdaQuery();
            lqw.eq(true,ProductDO::getClassifiedId,productCategory.getId());
            return productMapper.selectList(lqw);
        }
        return new ArrayList<>();
    }

    @Override
    public  List<ProductDO> getProduct(String category) {
        ProductCategoryDO categoryDO = this.productCategoryService.getProductCategory(category);
        if (categoryDO != null) {
            return this.productMapper.selectList(ProductDO::getClassifiedId, categoryDO.getId());
        }
        return Collections.emptyList();
    }

    @Override
    public List<ProductDO> getProductList(Collection<Long> ids) {
        return productMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProductDO> getProductPage(ProductPageReqVO pageReqVO) {
        return productMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProductDO> getProductList(ProductExportReqVO exportReqVO) {
        ProductCategoryExportReqVO vo = new ProductCategoryExportReqVO();
        vo.setCategoryCode(exportReqVO.getCategoryCode());
        List<ProductCategoryDO> productCategoryList = productCategoryService.getProductCategoryList(vo);
        if(CollUtil.isNotEmpty(productCategoryList)){
            exportReqVO.setClassifiedId(CollUtil.join(productCategoryList.stream()
                    .map(ProductCategoryDO::getId).collect(Collectors.toSet()), ","));
        }
        return productMapper.selectList(exportReqVO);
    }
    
    @Override
    public BaseMapperX<ProductDO> getBaseMapper() {
        return productMapper;
    }
    
    public boolean updateDeviceParam(ProductDO update){
        List<DeviceDO> updateDevice = deviceService.getDeviceList(null, null, String.valueOf(update.getId()));
        if (!updateDevice.isEmpty()) {
            updateDevice.forEach(up->{
                up.setDeriveMetadata(update.getMetadata());
                up.setPhotoUrl(update.getPhotoUrl());
            });
            deviceService.updateBatch(updateDevice);
        }
        return true;
    }

    @VisibleForTesting
    private void validateProductRepeat(ProductDO productDO) {
        List<ProductDO> productDOS = productMapper.selectList(new LambdaQueryWrapperX<ProductDO>()
                .eqIfPresent(ProductDO::getProductCode, productDO.getProductCode()));
        if (!productDOS.isEmpty()) {
            Optional<ProductDO> any = productDOS.stream().filter(a -> !a.getId().equals(productDO.getId())).findAny();
            if (any.isPresent()) {
                throw exception(PRODUCT_REPEAT);
            }
        }
    }

    @Override
    public ProductCategoryDO getCategoryByProductId(String productId) {
        return productMapper.getCategoryById(productId);
    }

}
