package com.sn.platform.module.building.service.depreciationdetail;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.DepreciationDetailPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.DepreciationDetailSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.module.building.dal.mysql.depreciationdetail.DepreciationDetailMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DEPRECIATION_DETAIL_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link DepreciationDetailServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(DepreciationDetailServiceImpl.class)
public class DepreciationDetailServiceImplTest extends BaseDbUnitTest {

    @Resource
    private DepreciationDetailServiceImpl depreciationDetailService;

    @Resource
    private DepreciationDetailMapper depreciationDetailMapper;

    @Test
    public void testCreateDepreciationDetail_success() {
        // 准备参数
        DepreciationDetailSaveReqVO createReqVO = randomPojo(DepreciationDetailSaveReqVO.class).setId(null);

        // 调用
        String depreciationDetailId = depreciationDetailService.createDepreciationDetail(createReqVO);
        // 断言
        assertNotNull(depreciationDetailId);
        // 校验记录的属性是否正确
        DepreciationDetailDO depreciationDetail = depreciationDetailMapper.selectById(depreciationDetailId);
        assertPojoEquals(createReqVO, depreciationDetail, "id");
    }

    @Test
    public void testUpdateDepreciationDetail_success() {
        // mock 数据
        DepreciationDetailDO dbDepreciationDetail = randomPojo(DepreciationDetailDO.class);
        depreciationDetailMapper.insert(dbDepreciationDetail);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DepreciationDetailSaveReqVO updateReqVO = randomPojo(DepreciationDetailSaveReqVO.class, o -> {
            o.setId(dbDepreciationDetail.getId()); // 设置更新的 ID
        });

        // 调用
        depreciationDetailService.updateDepreciationDetail(updateReqVO);
        // 校验是否更新正确
        DepreciationDetailDO depreciationDetail = depreciationDetailMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, depreciationDetail);
    }

    @Test
    public void testUpdateDepreciationDetail_notExists() {
        // 准备参数
        DepreciationDetailSaveReqVO updateReqVO = randomPojo(DepreciationDetailSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> depreciationDetailService.updateDepreciationDetail(updateReqVO), DEPRECIATION_DETAIL_NOT_EXISTS);
    }

    @Test
    public void testDeleteDepreciationDetail_success() {
        // mock 数据
        DepreciationDetailDO dbDepreciationDetail = randomPojo(DepreciationDetailDO.class);
        depreciationDetailMapper.insert(dbDepreciationDetail);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbDepreciationDetail.getId();

        // 调用
        depreciationDetailService.deleteDepreciationDetail(id);
       // 校验数据不存在了
       assertNull(depreciationDetailMapper.selectById(id));
    }

    @Test
    public void testDeleteDepreciationDetail_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> depreciationDetailService.deleteDepreciationDetail(id), DEPRECIATION_DETAIL_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDepreciationDetailPage() {
       // mock 数据
       DepreciationDetailDO dbDepreciationDetail = randomPojo(DepreciationDetailDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setAccountId(null);
           o.setAccountCode(null);
           o.setAccountName(null);
           o.setAccountCategoryId(null);
           o.setAccountCategoryName(null);
           o.setDeptId(null);
           o.setDeptName(null);
           o.setType(null);
           o.setSpaceId(null);
           o.setSpaceName(null);
           o.setBrand(null);
           o.setSpecificationModel(null);
           o.setLowerValue(null);
           o.setDepreciationValue(null);
           o.setRate(null);
           o.setResidualValue(null);
           o.setUsageMonth(null);
           o.setDepreciationTime(null);
           o.setOriginalValue(null);
           o.setLatestValue(null);
           o.setCreateTime(null);
           o.setRemainingMonths(null);
       });
       depreciationDetailMapper.insert(dbDepreciationDetail);
       // 测试 code 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setCode(null)));
       // 测试 accountId 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setAccountId(null)));
       // 测试 accountCode 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setAccountCode(null)));
       // 测试 accountName 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setAccountName(null)));
       // 测试 accountCategoryId 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setAccountCategoryId(null)));
       // 测试 accountCategoryName 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setAccountCategoryName(null)));
       // 测试 deptId 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setDeptId(null)));
       // 测试 deptName 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setDeptName(null)));
       // 测试 type 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setType(null)));
       // 测试 spaceId 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setSpaceId(null)));
       // 测试 spaceName 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setSpaceName(null)));
       // 测试 brand 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setBrand(null)));
       // 测试 specificationModel 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setSpecificationModel(null)));
       // 测试 lowerValue 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setLowerValue(null)));
       // 测试 depreciationValue 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setDepreciationValue(null)));
       // 测试 rate 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setRate(null)));
       // 测试 residualValue 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setResidualValue(null)));
       // 测试 usageMonth 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setUsageMonth(null)));
       // 测试 depreciationTime 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setDepreciationTime(null)));
       // 测试 originalValue 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setOriginalValue(null)));
       // 测试 lastValue 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setLatestValue(null)));
       // 测试 createTime 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setCreateTime(null)));
       // 测试 remainingMonths 不匹配
       depreciationDetailMapper.insert(cloneIgnoreId(dbDepreciationDetail, o -> o.setRemainingMonths(null)));
       // 准备参数
       DepreciationDetailPageReqVO reqVO = new DepreciationDetailPageReqVO();
       reqVO.setCode(null);
       reqVO.setAccountId(null);
       reqVO.setAccountCode(null);
       reqVO.setAccountName(null);
       reqVO.setAccountCategoryId(null);
       reqVO.setAccountCategoryName(null);
       reqVO.setDeptId(null);
       reqVO.setDeptName(null);
       reqVO.setType(null);
       reqVO.setSpaceId(null);
       reqVO.setSpaceName(null);
       reqVO.setBrand(null);
       reqVO.setSpecificationModel(null);
       reqVO.setLowerValue(null);
       reqVO.setDepreciationValue(null);
       reqVO.setRate(null);
       reqVO.setResidualValue(null);
       reqVO.setUsageMonth(null);
       reqVO.setDepreciationTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setOriginalValue(null);
       reqVO.setLatestValue(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemainingMonths(null);

       // 调用
       PageResult<DepreciationDetailDO> pageResult = depreciationDetailService.getDepreciationDetailPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDepreciationDetail, pageResult.getList().get(0));
    }

}