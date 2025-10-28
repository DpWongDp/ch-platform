package com.sn.platform.module.assets.service.product;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.util.ListUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.assets.controller.admin.product.vo.category.*;
import com.sn.platform.module.assets.convert.product.ProductCategoryConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryTreeDO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.product.ProductCategoryMapper;
import com.sn.platform.module.assets.dal.mysql.product.ProductMapper;
import com.sn.platform.module.assets.enums.product.ProductStatusEnum;
import com.sn.platform.module.assets.util.CustomSpaceCache;
import jakarta.annotation.Resource;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.framework.common.util.collection.CollectionUtils.convertSet;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PRODUCT_CATEGORY_NOT_EXISTS;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PRODUCT_CATEGORY_REPEAT;

/**
 * 产品分类信息 Service 实现类
 *
 * @author lidongming
 */
@Service
@Validated
public class ProductCategoryServiceImpl implements ProductCategoryService {

    @Resource
    private ProductCategoryMapper productCategoryMapper;
    @Resource
    private ProductMapper productMapper;
    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private CustomSpaceCache customSpaceCache;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductCategory(ProductCategoryCreateReqVO createReqVO) {
        // 插入
        ProductCategoryDO productCategory = ProductCategoryConvert.INSTANCE.convert(createReqVO);
        productCategoryMapper.insert(productCategory);
        validateProductCategoryRepeat(productCategory);
        // 返回
        customSpaceCache.updateDeviceCount(null, createReqVO.getCategoryCode());
        return Long.valueOf(productCategory.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductCategory(ProductCategoryUpdateReqVO updateReqVO) {
        // 校验存在
        ProductCategoryDO productCategoryDO = validateProductCategoryExists(updateReqVO.getId());
        Set<String> childSpaceList = getChildProductCategoryList(String.valueOf(updateReqVO.getId()), null)
                .stream().map(ProductCategoryTreeDO::getId).collect(Collectors.toSet());
        childSpaceList.add(String.valueOf(updateReqVO.getId()));
        if(StrUtil.isNotBlank(updateReqVO.getParentId()) && childSpaceList.contains(updateReqVO.getParentId())){
            throw exception("上级区域不能是自己和自己子级，请重新选择");
        }
        // 更新
        ProductCategoryDO updateObj = ProductCategoryConvert.INSTANCE.convert(updateReqVO);
        validateProductCategoryRepeat(updateObj);
        if (!Objects.equals(productCategoryDO.getCategoryCode(), updateObj.getCategoryCode())) {
            customSpaceCache.updateDeviceCount(productCategoryDO.getCategoryCode(), updateObj.getCategoryCode());
        }
        productCategoryMapper.updateById(updateObj);
    }

    @Override
    @Transactional
    public void deleteProductCategory(Long id) {
        // 校验存在
        ProductCategoryDO productCategoryDO = validateProductCategoryExists(id);
        // 删除
        productCategoryMapper.deleteById(id);
        customSpaceCache.updateDeviceCount(productCategoryDO.getCategoryCode(), null);
    }

    private ProductCategoryDO validateProductCategoryExists(Long id) {
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectById(id);
        if (productCategoryDO == null) {
            throw exception(PRODUCT_CATEGORY_NOT_EXISTS);
        }
        return productCategoryDO;
    }

    @Override
    @Transactional
    public void deleteBatchProductCategory(Set<Long> ids) {
        // 校验存在
        validateProductCategoryExists(ids)
                .forEach(p -> customSpaceCache.updateDeviceCount(p.getCategoryCode(), null));
        // 删除
        productCategoryMapper.deleteBatchIds(ids);
    }

    private List<ProductCategoryDO> validateProductCategoryExists(Set<Long> ids) {
        List<ProductCategoryDO> productCategoryDOS = productCategoryMapper
                .selectList(ProductCategoryDO::getId, ids);
        Set<String> idResult = productCategoryDOS
            .stream()
            .map(ProductCategoryDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            PRODUCT_CATEGORY_NOT_EXISTS.getCode(),
            PRODUCT_CATEGORY_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
        return productCategoryDOS;
    }

    @Override
    public ProductCategoryDO getProductCategoryById(String id) {
        return productCategoryMapper.selectById(id);
    }

    @Override
    public ProductCategoryDO getProductCategory(String categoryCode) {
        return productCategoryMapper.selectByCategoryCode(categoryCode);
    }

    @Override
    public List<ProductCategoryDO> getProductCategoryList(Collection<Long> ids) {
        return productCategoryMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<ProductCategoryDO> getProductCategoryPage(ProductCategoryPageReqVO pageReqVO) {
        return productCategoryMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ProductCategoryDO> getProductCategoryList(ProductCategoryExportReqVO exportReqVO) {
        return productCategoryMapper.selectList(exportReqVO);
    }

    @Override
    public List<ProductCategoryDO> getProductCategoryList(ProductCategoryListReqVO respVO) {
        return productCategoryMapper.selectList(respVO);
    }

    @Override
    public List<ProductCategoryTreeDO> getProductCategoryTreeList(ProductCategoryListReqVO respVO) {
        return ProductCategoryConvert.INSTANCE.convertList05(productCategoryMapper.selectList(respVO));
    }

    @Override
    public List<ProductCategoryTreeDO> getProductCategoryTree(String id, String type) {
        return this.getChildProductCategoryList(id, type);
    }
    
    @Override
    public List<DeviceDO> getProductDeviceList(String id) {
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectById(id);
        List<String> codeList = ListUtils.newArrayList(productCategoryDO.getCategoryCode());
        List<ProductCategoryDO> productCategoryDOS
                = productCategoryMapper.selectAllChildCategoryCodeByParentId(Long.valueOf(productCategoryDO.getId()));
        if (CollUtil.isNotEmpty(productCategoryDOS)) {
            productCategoryDOS.stream().map(ProductCategoryDO::getCategoryCode).forEach(codeList::add);
        }
        return deviceMapper.selectDeviceListOnCategoryCode(StringUtils.join(codeList, StrUtil.COMMA));
    }
    
    @Override
    public List<DeviceDO> getProductDeviceByCategoryCodeList(String categoryCode) {
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectByCategoryCode(categoryCode);
        List<String> codeList = ListUtils.newArrayList(productCategoryDO.getCategoryCode());
        List<ProductCategoryDO> productCategoryDOS
                = productCategoryMapper.selectAllChildCategoryCodeByParentId(Long.valueOf(productCategoryDO.getId()));
        if (CollUtil.isNotEmpty(productCategoryDOS)) {
            productCategoryDOS.stream().map(ProductCategoryDO::getCategoryCode).forEach(codeList::add);
        }
        return deviceMapper.selectDeviceListOnCategoryCode(StringUtils.join(codeList, StrUtil.COMMA));
    }
    
    @Override
    public List<ProductCategoryDeviceTreeRespVO> getProductTreeOnCode(String code) {
        LambdaQueryWrapper<ProductCategoryDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(true, ProductCategoryDO::getCategoryCode, code);
        ProductCategoryDO productCategoryDO = productCategoryMapper.selectOne(wrapper);
        if (ObjectUtil.isNotEmpty(productCategoryDO)) {
            List<ProductCategoryTreeDO> list = this.getChildProductDeviceCategoryList(productCategoryDO.getId());
            return ProductCategoryConvert.INSTANCE.buildProductTreeOnCode(list, true, productCategoryDO.getId());
        }
        return Collections.emptyList();
    }

    public List<ProductCategoryTreeDO> getChildProductCategoryList(String id, String type) {
        List<ProductCategoryTreeDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<String> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<ProductCategoryTreeDO> productCategoryDO = productCategoryMapper.selectTreeListByParentId(parentIds);
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(productCategoryDO)) {
                break;
            }
            for (ProductCategoryTreeDO productCategoryCode : productCategoryDO) {
                LambdaQueryWrapper<ProductDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true,ProductDO::getClassifiedId, productCategoryCode.getId());
                lqw.eq(true,ProductDO::getState, ProductStatusEnum.ON.getStatus());
                if (StringUtils.isNotEmpty(type)) {
                    lqw.eq(true,ProductDO::getDeviceType, type);
                }
                List<ProductDO> productDOS = productMapper.selectList(lqw);
                productCategoryCode.setProductDOList(productDOS);
            }
            // 2. 如果有子项，继续遍历
            children.addAll(productCategoryDO);
            parentIds = convertSet(productCategoryDO, ProductCategoryTreeDO::getId);
        }
        return children;
    }
    public List<ProductCategoryTreeDO> getChildProductDeviceCategoryList(String id) {
        List<ProductCategoryTreeDO> children = new LinkedList<>();
        // 遍历每一层
        Collection<String> parentIds = Collections.singleton(id);
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            // 查询当前层，所有的子项
            List<ProductCategoryTreeDO> productCategoryDO = productCategoryMapper.selectTreeListByParentId(parentIds);
            // 1. 如果没有子项，则结束遍历
            if (CollUtil.isEmpty(productCategoryDO)) {
                break;
            }
            for (ProductCategoryTreeDO productCategoryCode : productCategoryDO) {
                List<DeviceDO> deviceDOList = deviceMapper.selectDeviceListOnCategoryCode(productCategoryCode.getCategoryCode());
                productCategoryCode.setDeviceDOList(deviceDOList);
            }
            // 2. 如果有子项，继续遍历
            children.addAll(productCategoryDO);
            parentIds = convertSet(productCategoryDO, ProductCategoryTreeDO::getId);
        }
        return children;
    }

    @Override
    public List<ProductCategoryDeviceTreeRespVO> flattenList(List<ProductCategoryDeviceTreeRespVO> treeList) {
        List<ProductCategoryDeviceTreeRespVO> flatList = new ArrayList<>();
        for (ProductCategoryDeviceTreeRespVO node : treeList) {
            flatList.add(node);
            if (node.getChildren() != null) {
                flatList.addAll(flattenList(node.getChildren()));
            }
        }
        return flatList;
    }

    @Override
    public ProductCategoryDO getProductCategoryByDeviceId(String deviceId) {
        return productCategoryMapper.getProductCategoryByDeviceId(deviceId);
    }

    @Override
    public List<ProductCategoryDO> getFirstLevelProductCategory() {
        return productCategoryMapper.getFirstLevelCategoryList();
    }

    @Override
    public BaseMapperX<ProductCategoryDO> getBaseMapper() {
        return productCategoryMapper;
    }
    
    private void validateProductCategoryRepeat(ProductCategoryDO productCategoryDO) {
        List<ProductCategoryDO> productCategoryDOS = productCategoryMapper.selectList(new LambdaQueryWrapperX<ProductCategoryDO>()
                .eqIfPresent(ProductCategoryDO::getCategoryCode, productCategoryDO.getCategoryCode()));
        if (CollUtil.isNotEmpty(productCategoryDOS)) {
            Optional<ProductCategoryDO> any = productCategoryDOS.stream().filter(a -> !a.getId().equals(productCategoryDO.getId())).findAny();
            if (any.isPresent()) {
                throw exception(PRODUCT_CATEGORY_REPEAT);
            }
        }
    }
}
