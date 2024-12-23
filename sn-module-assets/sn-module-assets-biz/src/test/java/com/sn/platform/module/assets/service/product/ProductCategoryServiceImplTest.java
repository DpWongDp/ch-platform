package com.sn.platform.module.assets.service.product;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryCreateReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryExportReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryPageReqVO;
import com.sn.platform.module.assets.controller.admin.product.vo.category.ProductCategoryUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.product.ProductCategoryDO;
import com.sn.platform.module.assets.dal.mysql.product.ProductCategoryMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PRODUCT_CATEGORY_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ProductCategoryServiceImpl} 的单元测试类
 *
 * @author lidongming
 */
@Import(ProductCategoryServiceImpl.class)
public class ProductCategoryServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ProductCategoryServiceImpl productCategoryService;

    @Resource
    private ProductCategoryMapper productCategoryMapper;

    @Test
    public void testCreateProductCategory_success() {
        // 准备参数
        ProductCategoryCreateReqVO reqVO = randomPojo(ProductCategoryCreateReqVO.class);

        // 调用
        Long productCategoryId = productCategoryService.createProductCategory(reqVO);
        // 断言
        assertNotNull(productCategoryId);
        // 校验记录的属性是否正确
        ProductCategoryDO productCategory = productCategoryMapper.selectById(productCategoryId);
        assertPojoEquals(reqVO, productCategory);
    }

    @Test
    public void testUpdateProductCategory_success() {
        // mock 数据
        ProductCategoryDO dbProductCategory = randomPojo(ProductCategoryDO.class);
        productCategoryMapper.insert(dbProductCategory);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ProductCategoryUpdateReqVO reqVO = randomPojo(ProductCategoryUpdateReqVO.class, o -> {
            o.setId(Long.valueOf(dbProductCategory.getId())); // 设置更新的 ID
        });

        // 调用
        productCategoryService.updateProductCategory(reqVO);
        // 校验是否更新正确
        ProductCategoryDO productCategory = productCategoryMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, productCategory);
    }

    @Test
    public void testUpdateProductCategory_notExists() {
        // 准备参数
        ProductCategoryUpdateReqVO reqVO = randomPojo(ProductCategoryUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> productCategoryService.updateProductCategory(reqVO), PRODUCT_CATEGORY_NOT_EXISTS);
    }

    @Test
    public void testDeleteProductCategory_success() {
        // mock 数据
        ProductCategoryDO dbProductCategory = randomPojo(ProductCategoryDO.class);
        productCategoryMapper.insert(dbProductCategory);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = Long.valueOf(dbProductCategory.getId());

        // 调用
        productCategoryService.deleteProductCategory(id);
       // 校验数据不存在了
       assertNull(productCategoryMapper.selectById(id));
    }

    @Test
    public void testDeleteProductCategory_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> productCategoryService.deleteProductCategory(id), PRODUCT_CATEGORY_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProductCategoryPage() {
       // mock 数据
       ProductCategoryDO dbProductCategory = randomPojo(ProductCategoryDO.class, o -> { // 等会查询到
           o.setCategoryCode(null);
           o.setCategoryName(null);
           o.setParentId(null);
           o.setSortIndex(null);
           o.setCreateTime(null);
       });
       productCategoryMapper.insert(dbProductCategory);
       // 测试 categoryCode 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setCategoryCode(null)));
       // 测试 categoryName 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setCategoryName(null)));
       // 测试 parentId 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setParentId(null)));
       // 测试 sortIndex 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setSortIndex(null)));
       // 测试 createTime 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setCreateTime(null)));
       // 准备参数
       ProductCategoryPageReqVO reqVO = new ProductCategoryPageReqVO();
       reqVO.setCategoryCode(null);
       reqVO.setCategoryName(null);
       reqVO.setParentId(null);
       reqVO.setSortIndex(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ProductCategoryDO> pageResult = productCategoryService.getProductCategoryPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbProductCategory, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProductCategoryList() {
       // mock 数据
       ProductCategoryDO dbProductCategory = randomPojo(ProductCategoryDO.class, o -> { // 等会查询到
           o.setCategoryCode(null);
           o.setCategoryName(null);
           o.setParentId(null);
           o.setSortIndex(null);
           o.setCreateTime(null);
       });
       productCategoryMapper.insert(dbProductCategory);
       // 测试 categoryCode 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setCategoryCode(null)));
       // 测试 categoryName 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setCategoryName(null)));
       // 测试 parentId 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setParentId(null)));
       // 测试 sortIndex 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setSortIndex(null)));
       // 测试 createTime 不匹配
       productCategoryMapper.insert(cloneIgnoreId(dbProductCategory, o -> o.setCreateTime(null)));
       // 准备参数
       ProductCategoryExportReqVO reqVO = new ProductCategoryExportReqVO();
       reqVO.setCategoryCode(null);
       reqVO.setCategoryName(null);
       reqVO.setParentId(null);
       reqVO.setSortIndex(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<ProductCategoryDO> list = productCategoryService.getProductCategoryList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbProductCategory, list.get(0));
    }

}
