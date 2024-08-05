package com.sn.platform.module.assets.service.product;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.product.vo.product.ProductCreateReqVO;
import com.sn.platform.module.assets.dal.mysql.product.ProductMapper;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;

import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;

/**
 * {@link ProductServiceImpl} 的单元测试类
 *
 * @author lidongming
 */
@Import(ProductServiceImpl.class)
public class ProductServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ProductServiceImpl productService;

    @Resource
    private ProductMapper productMapper;

    @Test
    public void testCreateProduct_success() {
        for (int i = 0; i < 100; i++) {
            // 准备参数
            ProductCreateReqVO reqVO = randomPojo(ProductCreateReqVO.class);

            // 调用
            Long productId = productService.createProduct(reqVO);
        }

//        // 断言
//        assertNotNull(productId);
//        // 校验记录的属性是否正确
//        ProductDO product = productMapper.selectById(productId);
//        assertPojoEquals(reqVO, product);
    }

//    @Test
//    public void testUpdateProduct_success() {
//        // mock 数据
//        ProductDO dbProduct = randomPojo(ProductDO.class);
//        productMapper.insert(dbProduct);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        ProductUpdateReqVO reqVO = randomPojo(ProductUpdateReqVO.class, o -> {
//            o.setId(dbProduct.getId()); // 设置更新的 ID
//        });
//
//        // 调用
//        productService.updateProduct(reqVO);
//        // 校验是否更新正确
//        ProductDO product = productMapper.selectById(reqVO.getId()); // 获取最新的
//        assertPojoEquals(reqVO, product);
//    }
//
//    @Test
//    public void testUpdateProduct_notExists() {
//        // 准备参数
//        ProductUpdateReqVO reqVO = randomPojo(ProductUpdateReqVO.class);
//
//        // 调用, 并断言异常
//        assertServiceException(() -> productService.updateProduct(reqVO), PRODUCT_NOT_EXISTS);
//    }
//
//    @Test
//    public void testDeleteProduct_success() {
//        // mock 数据
//        ProductDO dbProduct = randomPojo(ProductDO.class);
//        productMapper.insert(dbProduct);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        Long id = dbProduct.getId();
//
//        // 调用
//        productService.deleteProduct(id);
//       // 校验数据不存在了
//       assertNull(productMapper.selectById(id));
//    }
//
//    @Test
//    public void testDeleteProduct_notExists() {
//        // 准备参数
//        Long id = randomLongId();
//
//        // 调用, 并断言异常
//        assertServiceException(() -> productService.deleteProduct(id), PRODUCT_NOT_EXISTS);
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetProductPage() {
//       // mock 数据
//       ProductDO dbProduct = randomPojo(ProductDO.class, o -> { // 等会查询到
//           o.setProductCode(null);
//           o.setProductName(null);
//           o.setDeviceType(null);
//           o.setMetadata(null);
//           o.setClassifiedId(null);
//           o.setClassifiedName(null);
//           o.setPhotoUrl(null);
//           o.setState(null);
//           o.setCreateTime(null);
//       });
//       productMapper.insert(dbProduct);
//       // 测试 productCode 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setProductCode(null)));
//       // 测试 productName 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setProductName(null)));
//       // 测试 deviceType 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setDeviceType(null)));
//       // 测试 metadata 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setMetadata(null)));
//       // 测试 classifiedId 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setClassifiedId(null)));
//       // 测试 classifiedName 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setClassifiedName(null)));
//       // 测试 photoUrl 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setPhotoUrl(null)));
//       // 测试 state 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setState(null)));
//       // 测试 createTime 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setCreateTime(null)));
//       // 准备参数
//       ProductPageReqVO reqVO = new ProductPageReqVO();
//       reqVO.setProductCode(null);
//       reqVO.setProductName(null);
//       reqVO.setDeviceType(null);
//       reqVO.setMetadata(null);
//       reqVO.setClassifiedId(null);
//       reqVO.setClassifiedName(null);
//       reqVO.setPhotoUrl(null);
//       reqVO.setState(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//
//       // 调用
//       PageResult<ProductDO> pageResult = productService.getProductPage(reqVO);
//       // 断言
//       assertEquals(1, pageResult.getTotal());
//       assertEquals(1, pageResult.getList().size());
//       assertPojoEquals(dbProduct, pageResult.getList().get(0));
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetProductList() {
//       // mock 数据
//       ProductDO dbProduct = randomPojo(ProductDO.class, o -> { // 等会查询到
//           o.setProductCode(null);
//           o.setProductName(null);
//           o.setDeviceType(null);
//           o.setMetadata(null);
//           o.setClassifiedId(null);
//           o.setClassifiedName(null);
//           o.setPhotoUrl(null);
//           o.setState(null);
//           o.setCreateTime(null);
//       });
//       productMapper.insert(dbProduct);
//       // 测试 productCode 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setProductCode(null)));
//       // 测试 productName 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setProductName(null)));
//       // 测试 deviceType 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setDeviceType(null)));
//       // 测试 metadata 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setMetadata(null)));
//       // 测试 classifiedId 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setClassifiedId(null)));
//       // 测试 classifiedName 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setClassifiedName(null)));
//       // 测试 photoUrl 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setPhotoUrl(null)));
//       // 测试 state 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setState(null)));
//       // 测试 createTime 不匹配
//       productMapper.insert(cloneIgnoreId(dbProduct, o -> o.setCreateTime(null)));
//       // 准备参数
//       ProductExportReqVO reqVO = new ProductExportReqVO();
//       reqVO.setProductCode(null);
//       reqVO.setProductName(null);
//       reqVO.setDeviceType(null);
//       reqVO.setMetadata(null);
//       reqVO.setClassifiedId(null);
//       reqVO.setClassifiedName(null);
//       reqVO.setPhotoUrl(null);
//       reqVO.setState(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//
//       // 调用
//       List<ProductDO> list = productService.getProductList(reqVO);
//       // 断言
//       assertEquals(1, list.size());
//       assertPojoEquals(dbProduct, list.get(0));
//    }

}
