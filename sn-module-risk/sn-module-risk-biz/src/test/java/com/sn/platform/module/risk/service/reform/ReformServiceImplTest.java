package com.sn.platform.module.risk.service.reform;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformCreateReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformExportReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformPageReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.reform.ReformDO;
import com.sn.platform.module.risk.dal.mysql.reform.ReformMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.REFORM_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ReformServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(ReformServiceImpl.class)
public class ReformServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ReformServiceImpl reformService;

    @Resource
    private ReformMapper reformMapper;

    @Test
    public void testCreateReform_success() {
        // 准备参数
        ReformCreateReqVO reqVO = randomPojo(ReformCreateReqVO.class);

        // 调用
        Long reformId = reformService.createReform(reqVO);
        // 断言
        assertNotNull(reformId);
        // 校验记录的属性是否正确
        ReformDO reform = reformMapper.selectById(reformId);
        assertPojoEquals(reqVO, reform);
    }

    @Test
    public void testUpdateReform_success() {
        // mock 数据
        ReformDO dbReform = randomPojo(ReformDO.class);
        reformMapper.insert(dbReform);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ReformUpdateReqVO reqVO = randomPojo(ReformUpdateReqVO.class, o -> {
            o.setId(dbReform.getId()); // 设置更新的 ID
        });

        // 调用
        reformService.updateReform(reqVO);
        // 校验是否更新正确
        ReformDO reform = reformMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, reform);
    }

    @Test
    public void testUpdateReform_notExists() {
        // 准备参数
        ReformUpdateReqVO reqVO = randomPojo(ReformUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> reformService.updateReform(reqVO), REFORM_NOT_EXISTS);
    }

    @Test
    public void testDeleteReform_success() {
        // mock 数据
        ReformDO dbReform = randomPojo(ReformDO.class);
        reformMapper.insert(dbReform);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbReform.getId();

        // 调用
        reformService.deleteReform(id);
       // 校验数据不存在了
       assertNull(reformMapper.selectById(id));
    }

    @Test
    public void testDeleteReform_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> reformService.deleteReform(id), REFORM_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetReformPage() {
       // mock 数据
       ReformDO dbReform = randomPojo(ReformDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setDeptId(null);
           o.setDeptName(null);
           o.setReformId(null);
           o.setReformName(null);
           o.setAcceptanceId(null);
           o.setAcceptanceName(null);
           o.setReviewId(null);
           o.setReviewName(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       reformMapper.insert(dbReform);
       // 测试 name 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setName(null)));
       // 测试 deptId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setDeptId(null)));
       // 测试 deptName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setDeptName(null)));
       // 测试 reformId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReformId(null)));
       // 测试 reformName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReformName(null)));
       // 测试 acceptanceId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setAcceptanceId(null)));
       // 测试 acceptanceName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setAcceptanceName(null)));
       // 测试 reviewId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReviewId(null)));
       // 测试 reviewName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReviewName(null)));
       // 测试 desc 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setCreateTime(null)));
       // 准备参数
       ReformPageReqVO reqVO = new ReformPageReqVO();
       reqVO.setName(null);
       reqVO.setDeptId(null);
       reqVO.setDeptName(null);
       reqVO.setReformId(null);
       reqVO.setReformName(null);
       reqVO.setAcceptanceId(null);
       reqVO.setAcceptanceName(null);
       reqVO.setReviewId(null);
       reqVO.setReviewName(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<ReformDO> pageResult = reformService.getReformPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbReform, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetReformList() {
       // mock 数据
       ReformDO dbReform = randomPojo(ReformDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setDeptId(null);
           o.setDeptName(null);
           o.setReformId(null);
           o.setReformName(null);
           o.setAcceptanceId(null);
           o.setAcceptanceName(null);
           o.setReviewId(null);
           o.setReviewName(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       reformMapper.insert(dbReform);
       // 测试 name 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setName(null)));
       // 测试 deptId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setDeptId(null)));
       // 测试 deptName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setDeptName(null)));
       // 测试 reformId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReformId(null)));
       // 测试 reformName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReformName(null)));
       // 测试 acceptanceId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setAcceptanceId(null)));
       // 测试 acceptanceName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setAcceptanceName(null)));
       // 测试 reviewId 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReviewId(null)));
       // 测试 reviewName 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setReviewName(null)));
       // 测试 desc 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       reformMapper.insert(cloneIgnoreId(dbReform, o -> o.setCreateTime(null)));
       // 准备参数
       ReformExportReqVO reqVO = new ReformExportReqVO();
       reqVO.setName(null);
       reqVO.setDeptId(null);
       reqVO.setDeptName(null);
       reqVO.setReformId(null);
       reqVO.setReformName(null);
       reqVO.setAcceptanceId(null);
       reqVO.setAcceptanceName(null);
       reqVO.setReviewId(null);
       reqVO.setReviewName(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<ReformDO> list = reformService.getReformList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbReform, list.get(0));
    }

}
