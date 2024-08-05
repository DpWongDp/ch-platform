package com.sn.platform.module.assets.service.productplan;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanCreateReqVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanExportReqVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanPageReqVO;
import com.sn.platform.module.assets.controller.admin.productplan.vo.ProductPlanUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.productplan.ProductPlanDO;
import com.sn.platform.module.assets.dal.mysql.productplan.ProductPlanMapper;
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
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.PRODUCT_PLAN_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ProductPlanServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(ProductPlanServiceImpl.class)
public class ProductPlanServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ProductPlanServiceImpl productPlanService;

    @Resource
    private ProductPlanMapper productPlanMapper;

    @Test
    public void testCreateProductPlan_success() {
        // 准备参数
        ProductPlanCreateReqVO reqVO = randomPojo(ProductPlanCreateReqVO.class);

        // 调用
        Long productPlanId = productPlanService.createProductPlan(reqVO);
        // 断言
        assertNotNull(productPlanId);
        // 校验记录的属性是否正确
        ProductPlanDO productPlan = productPlanMapper.selectById(productPlanId);
        assertPojoEquals(reqVO, productPlan);
    }

    @Test
    public void testUpdateProductPlan_success() {
        // mock 数据
        ProductPlanDO dbProductPlan = randomPojo(ProductPlanDO.class);
        productPlanMapper.insert(dbProductPlan);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ProductPlanUpdateReqVO reqVO = randomPojo(ProductPlanUpdateReqVO.class, o -> {
            o.setId(dbProductPlan.getId()); // 设置更新的 ID
        });

        // 调用
        productPlanService.updateProductPlan(reqVO);
        // 校验是否更新正确
        ProductPlanDO productPlan = productPlanMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, productPlan);
    }

    @Test
    public void testUpdateProductPlan_notExists() {
        // 准备参数
        ProductPlanUpdateReqVO reqVO = randomPojo(ProductPlanUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> productPlanService.updateProductPlan(reqVO), PRODUCT_PLAN_NOT_EXISTS);
    }

    @Test
    public void testDeleteProductPlan_success() {
        // mock 数据
        ProductPlanDO dbProductPlan = randomPojo(ProductPlanDO.class);
        productPlanMapper.insert(dbProductPlan);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbProductPlan.getId();

        // 调用
        productPlanService.deleteProductPlan(id);
       // 校验数据不存在了
       assertNull(productPlanMapper.selectById(id));
    }

    @Test
    public void testDeleteProductPlan_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> productPlanService.deleteProductPlan(id), PRODUCT_PLAN_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProductPlanPage() {
       // mock 数据
       ProductPlanDO dbProductPlan = randomPojo(ProductPlanDO.class, o -> { // 等会查询到
           o.setProcessType(null);
           o.setProjectName(null);
           o.setPlanName(null);
           o.setProductCodes(null);
           o.setQuantityType(null);
           o.setPlannedOutput(null);
           o.setFinish(null);
           o.setToFinish(null);
           o.setProductProgress(null);
           o.setTimeProgress(null);
           o.setPlanCycle(null);
           o.setPlanCycleBeginTime(null);
           o.setPlanCycleEndTime(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       productPlanMapper.insert(dbProductPlan);
       // 测试 processType 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProcessType(null)));
       // 测试 projectName 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProjectName(null)));
       // 测试 planName 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanName(null)));
       // 测试 productCodes 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProductCodes(null)));
       // 测试 quantityType 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setQuantityType(null)));
       // 测试 plannedOutput 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlannedOutput(null)));
       // 测试 finish 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setFinish(null)));
       // 测试 toFinish 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setToFinish(null)));
       // 测试 productProgress 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProductProgress(null)));
       // 测试 timeProgress 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setTimeProgress(null)));
       // 测试 planCycle 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanCycle(null)));
       // 测试 planCycleBeginTime 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanCycleBeginTime(null)));
       // 测试 planCycleEndTime 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanCycleEndTime(null)));
       // 测试 description 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setCreateTime(null)));
       // 准备参数
       ProductPlanPageReqVO reqVO = new ProductPlanPageReqVO();
       reqVO.setProcessType(null);
       reqVO.setProjectName(null);
       reqVO.setPlanName(null);
       reqVO.setProductCodes(null);
       reqVO.setQuantityType(null);
       reqVO.setPlannedOutput(null);
       reqVO.setFinish(null);
       reqVO.setToFinish(null);
       reqVO.setProductProgress(null);
       reqVO.setTimeProgress(null);
       reqVO.setPlanCycle(null);
       reqVO.setPlanCycleBeginTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setPlanCycleEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ProductPlanDO> pageResult = productPlanService.getProductPlanPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbProductPlan, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetProductPlanList() {
       // mock 数据
       ProductPlanDO dbProductPlan = randomPojo(ProductPlanDO.class, o -> { // 等会查询到
           o.setProcessType(null);
           o.setProjectName(null);
           o.setPlanName(null);
           o.setProductCodes(null);
           o.setQuantityType(null);
           o.setPlannedOutput(null);
           o.setFinish(null);
           o.setToFinish(null);
           o.setProductProgress(null);
           o.setTimeProgress(null);
           o.setPlanCycle(null);
           o.setPlanCycleBeginTime(null);
           o.setPlanCycleEndTime(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       productPlanMapper.insert(dbProductPlan);
       // 测试 processType 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProcessType(null)));
       // 测试 projectName 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProjectName(null)));
       // 测试 planName 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanName(null)));
       // 测试 productCodes 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProductCodes(null)));
       // 测试 quantityType 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setQuantityType(null)));
       // 测试 plannedOutput 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlannedOutput(null)));
       // 测试 finish 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setFinish(null)));
       // 测试 toFinish 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setToFinish(null)));
       // 测试 productProgress 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setProductProgress(null)));
       // 测试 timeProgress 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setTimeProgress(null)));
       // 测试 planCycle 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanCycle(null)));
       // 测试 planCycleBeginTime 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanCycleBeginTime(null)));
       // 测试 planCycleEndTime 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setPlanCycleEndTime(null)));
       // 测试 description 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       productPlanMapper.insert(cloneIgnoreId(dbProductPlan, o -> o.setCreateTime(null)));
       // 准备参数
       ProductPlanExportReqVO reqVO = new ProductPlanExportReqVO();
       reqVO.setProcessType(null);
       reqVO.setProjectName(null);
       reqVO.setPlanName(null);
       reqVO.setProductCodes(null);
       reqVO.setQuantityType(null);
       reqVO.setPlannedOutput(null);
       reqVO.setFinish(null);
       reqVO.setToFinish(null);
       reqVO.setProductProgress(null);
       reqVO.setTimeProgress(null);
       reqVO.setPlanCycle(null);
       reqVO.setPlanCycleBeginTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setPlanCycleEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<ProductPlanDO> list = productPlanService.getProductPlanList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbProductPlan, list.get(0));
    }

}
