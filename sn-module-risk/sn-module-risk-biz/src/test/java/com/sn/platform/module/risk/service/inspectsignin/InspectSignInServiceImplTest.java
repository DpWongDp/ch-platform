package com.sn.platform.module.risk.service.inspectsignin;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectsignin.vo.InspectSignInUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectsignin.InspectSignInDO;
import com.sn.platform.module.risk.dal.mysql.inspectsignin.InspectSignInMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_SIGN_IN_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link InspectSignInServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(InspectSignInServiceImpl.class)
public class InspectSignInServiceImplTest extends BaseDbUnitTest {

    @Resource
    private InspectSignInServiceImpl inspectSignInService;

    @Resource
    private InspectSignInMapper inspectSignInMapper;

    @Test
    public void testCreateInspectSignIn_success() {
        // 准备参数
        InspectSignInCreateReqVO reqVO = randomPojo(InspectSignInCreateReqVO.class);

        // 调用
        Long inspectSignInId = inspectSignInService.createInspectSignIn(reqVO);
        // 断言
        assertNotNull(inspectSignInId);
        // 校验记录的属性是否正确
        InspectSignInDO inspectSignIn = inspectSignInMapper.selectById(inspectSignInId);
        assertPojoEquals(reqVO, inspectSignIn);
    }

    @Test
    public void testUpdateInspectSignIn_success() {
        // mock 数据
        InspectSignInDO dbInspectSignIn = randomPojo(InspectSignInDO.class);
        inspectSignInMapper.insert(dbInspectSignIn);// @Sql: 先插入出一条存在的数据
        // 准备参数
        InspectSignInUpdateReqVO reqVO = randomPojo(InspectSignInUpdateReqVO.class, o -> {
            o.setId(dbInspectSignIn.getId()); // 设置更新的 ID
        });

        // 调用
        inspectSignInService.updateInspectSignIn(reqVO);
        // 校验是否更新正确
        InspectSignInDO inspectSignIn = inspectSignInMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, inspectSignIn);
    }

    @Test
    public void testUpdateInspectSignIn_notExists() {
        // 准备参数
        InspectSignInUpdateReqVO reqVO = randomPojo(InspectSignInUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> inspectSignInService.updateInspectSignIn(reqVO), INSPECT_SIGN_IN_NOT_EXISTS);
    }

    @Test
    public void testDeleteInspectSignIn_success() {
        // mock 数据
        InspectSignInDO dbInspectSignIn = randomPojo(InspectSignInDO.class);
        inspectSignInMapper.insert(dbInspectSignIn);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInspectSignIn.getId();

        // 调用
        inspectSignInService.deleteInspectSignIn(id);
       // 校验数据不存在了
       assertNull(inspectSignInMapper.selectById(id));
    }

    @Test
    public void testDeleteInspectSignIn_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> inspectSignInService.deleteInspectSignIn(id), INSPECT_SIGN_IN_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectSignInPage() {
       // mock 数据
       InspectSignInDO dbInspectSignIn = randomPojo(InspectSignInDO.class, o -> { // 等会查询到
           o.setRecordId(null);
           o.setRecordName(null);
           o.setType(null);
           o.setInspectorId(null);
           o.setInspectorName(null);
           o.setSignInPic(null);
           o.setSignInTime(null);
           o.setCreateTime(null);
       });
       inspectSignInMapper.insert(dbInspectSignIn);
       // 测试 recordId 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setRecordId(null)));
       // 测试 recordName 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setRecordName(null)));
       // 测试 type 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setType(null)));
       // 测试 inspectorId 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setInspectorId(null)));
       // 测试 inspectorName 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setInspectorName(null)));
       // 测试 signInPic 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setSignInPic(null)));
       // 测试 signInTime 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setSignInTime(null)));
       // 测试 createTime 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setCreateTime(null)));
       // 准备参数
       InspectSignInPageReqVO reqVO = new InspectSignInPageReqVO();
       reqVO.setRecordId(null);
       reqVO.setRecordName(null);
       reqVO.setType(null);
       reqVO.setInspectorId(null);
       reqVO.setInspectorName(null);
       reqVO.setSignInPic(null);
       reqVO.setSignInTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<InspectSignInDO> pageResult = inspectSignInService.getInspectSignInPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbInspectSignIn, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectSignInList() {
       // mock 数据
       InspectSignInDO dbInspectSignIn = randomPojo(InspectSignInDO.class, o -> { // 等会查询到
           o.setRecordId(null);
           o.setRecordName(null);
           o.setType(null);
           o.setInspectorId(null);
           o.setInspectorName(null);
           o.setSignInPic(null);
           o.setSignInTime(null);
           o.setCreateTime(null);
       });
       inspectSignInMapper.insert(dbInspectSignIn);
       // 测试 recordId 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setRecordId(null)));
       // 测试 recordName 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setRecordName(null)));
       // 测试 type 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setType(null)));
       // 测试 inspectorId 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setInspectorId(null)));
       // 测试 inspectorName 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setInspectorName(null)));
       // 测试 signInPic 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setSignInPic(null)));
       // 测试 signInTime 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setSignInTime(null)));
       // 测试 createTime 不匹配
       inspectSignInMapper.insert(cloneIgnoreId(dbInspectSignIn, o -> o.setCreateTime(null)));
       // 准备参数
       InspectSignInExportReqVO reqVO = new InspectSignInExportReqVO();
       reqVO.setRecordId(null);
       reqVO.setRecordName(null);
       reqVO.setType(null);
       reqVO.setInspectorId(null);
       reqVO.setInspectorName(null);
       reqVO.setSignInPic(null);
       reqVO.setSignInTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<InspectSignInDO> list = inspectSignInService.getInspectSignInList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbInspectSignIn, list.get(0));
    }

}
