//package com.sn.platform.module.security.service.defaultvideobind;
//
//import com.sn.platform.framework.test.core.util.RandomUtils;
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.mock.mockito.MockBean;
//
//import jakarta.annotation.Resource;
//
//import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
//
//import com.sn.platform.module.security.controller.admin.defaultvideobind.vo.*;
//import com.sn.platform.module.security.dal.dataobject.defaultvideobind.DefaultVideoBindDO;
//import com.sn.platform.module.security.dal.mysql.defaultvideobind.DefaultVideoBindMapper;
//import com.sn.platform.framework.common.pojo.PageResult;
//
//import jakarta.annotation.Resource;
//import org.springframework.context.annotation.Import;
//import java.util.*;
//import java.time.LocalDateTime;
//
//import static cn.hutool.core.util.RandomUtil.*;
//import static com.sn.platform.module.security.enums.ErrorCodeConstants.*;
//import static com.sn.platform.framework.test.core.util.AssertUtils.*;
//import static com.sn.platform.framework.test.core.util.RandomUtils.*;
//import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.*;
//import static com.sn.platform.framework.common.util.object.ObjectUtils.*;
//import static com.sn.platform.framework.common.util.date.HikDateUtils.*;
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
///**
// * {@link DefaultVideoBindServiceImpl} 的单元测试类
// *
// * @author ZhangHH
// */
//@Import(DefaultVideoBindServiceImpl.class)
//public class DefaultVideoBindServiceImplTest extends BaseDbUnitTest {
//
//    @Resource
//    private DefaultVideoBindServiceImpl defaultVideoBindService;
//
//    @Resource
//    private DefaultVideoBindMapper defaultVideoBindMapper;
//
//    @Test
//    public void testCreateDefaultVideoBind_success() {
//        // 准备参数
//        DefaultVideoBindCreateReqVO reqVO = randomPojo(DefaultVideoBindCreateReqVO.class);
//
//        // 调用
//        String defaultVideoBindId = defaultVideoBindService.createDefaultVideoBind(reqVO);
//        // 断言
//        assertNotNull(defaultVideoBindId);
//        // 校验记录的属性是否正确
//        DefaultVideoBindDO defaultVideoBind = defaultVideoBindMapper.selectById(defaultVideoBindId);
//        assertPojoEquals(reqVO, defaultVideoBind);
//    }
//
//    @Test
//    public void testUpdateDefaultVideoBind_success() {
//        // mock 数据
//        DefaultVideoBindDO dbDefaultVideoBind = randomPojo(DefaultVideoBindDO.class);
//        defaultVideoBindMapper.insert(dbDefaultVideoBind);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        DefaultVideoBindUpdateReqVO reqVO = randomPojo(DefaultVideoBindUpdateReqVO.class, o -> {
//            o.setId(dbDefaultVideoBind.getId()); // 设置更新的 ID
//        });
//
//        // 调用
//        defaultVideoBindService.updateDefaultVideoBind(reqVO);
//        // 校验是否更新正确
//        DefaultVideoBindDO defaultVideoBind = defaultVideoBindMapper.selectById(reqVO.getId()); // 获取最新的
//        assertPojoEquals(reqVO, defaultVideoBind);
//    }
//
//    @Test
//    public void testUpdateDefaultVideoBind_notExists() {
//        // 准备参数
//        DefaultVideoBindUpdateReqVO reqVO = randomPojo(DefaultVideoBindUpdateReqVO.class);
//
//        // 调用, 并断言异常
//        assertServiceException(() -> defaultVideoBindService.updateDefaultVideoBind(reqVO), DEFAULT_VIDEO_BIND_NOT_EXISTS);
//    }
//
//    @Test
//    public void testDeleteDefaultVideoBind_success() {
//        // mock 数据
//        DefaultVideoBindDO dbDefaultVideoBind = randomPojo(DefaultVideoBindDO.class);
//        defaultVideoBindMapper.insert(dbDefaultVideoBind);// @Sql: 先插入出一条存在的数据
//        // 准备参数
//        String id = dbDefaultVideoBind.getId();
//
//        // 调用
//        defaultVideoBindService.deleteDefaultVideoBind(id);
//       // 校验数据不存在了
//       assertNull(defaultVideoBindMapper.selectById(id));
//    }
//
//    private String randomStringId() {
//        return RandomUtils.randomString();
//    }
//
//    @Test
//    public void testDeleteDefaultVideoBind_notExists() {
//        // 准备参数
//        String id = randomStringId();
//
//        // 调用, 并断言异常
//        assertServiceException(() -> defaultVideoBindService.deleteDefaultVideoBind(id), DEFAULT_VIDEO_BIND_NOT_EXISTS);
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetDefaultVideoBindPage() {
//       // mock 数据
//       DefaultVideoBindDO dbDefaultVideoBind = randomPojo(DefaultVideoBindDO.class, o -> { // 等会查询到
//           o.setOrderType(null);
//           o.setDefaultShowId(null);
//           o.setCreateTime(null);
//       });
//       defaultVideoBindMapper.insert(dbDefaultVideoBind);
//       // 测试 orderType 不匹配
//       defaultVideoBindMapper.insert(cloneIgnoreId(dbDefaultVideoBind, o -> o.setOrderType(null)));
//       // 测试 defaultShowIds 不匹配
//       defaultVideoBindMapper.insert(cloneIgnoreId(dbDefaultVideoBind, o -> o.setDefaultShowId(null)));
//       // 测试 createTime 不匹配
//       defaultVideoBindMapper.insert(cloneIgnoreId(dbDefaultVideoBind, o -> o.setCreateTime(null)));
//       // 准备参数
//       DefaultVideoBindPageReqVO reqVO = new DefaultVideoBindPageReqVO();
//       reqVO.setOrderType(null);
//       reqVO.setDefaultShowId(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//
//       // 调用
//       PageResult<DefaultVideoBindDO> pageResult = defaultVideoBindService.getDefaultVideoBindPage(reqVO);
//       // 断言
//       assertEquals(1, pageResult.getTotal());
//       assertEquals(1, pageResult.getList().size());
//       assertPojoEquals(dbDefaultVideoBind, pageResult.getList().get(0));
//    }
//
//    @Test
//    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
//    public void testGetDefaultVideoBindList() {
//       // mock 数据
//       DefaultVideoBindDO dbDefaultVideoBind = randomPojo(DefaultVideoBindDO.class, o -> { // 等会查询到
//           o.setOrderType(null);
//           o.setDefaultShowId(null);
//           o.setCreateTime(null);
//       });
//       defaultVideoBindMapper.insert(dbDefaultVideoBind);
//       // 测试 orderType 不匹配
//       defaultVideoBindMapper.insert(cloneIgnoreId(dbDefaultVideoBind, o -> o.setOrderType(null)));
//       // 测试 defaultShowIds 不匹配
//       defaultVideoBindMapper.insert(cloneIgnoreId(dbDefaultVideoBind, o -> o.setDefaultShowId(null)));
//       // 测试 createTime 不匹配
//       defaultVideoBindMapper.insert(cloneIgnoreId(dbDefaultVideoBind, o -> o.setCreateTime(null)));
//       // 准备参数
//       DefaultVideoBindExportReqVO reqVO = new DefaultVideoBindExportReqVO();
//       reqVO.setOrderType(null);
//       reqVO.setDefaultShowId(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//
//       // 调用
//       List<DefaultVideoBindDO> list = defaultVideoBindService.getDefaultVideoBindList(reqVO);
//       // 断言
//       assertEquals(1, list.size());
//       assertPojoEquals(dbDefaultVideoBind, list.get(0));
//    }
//
//}
