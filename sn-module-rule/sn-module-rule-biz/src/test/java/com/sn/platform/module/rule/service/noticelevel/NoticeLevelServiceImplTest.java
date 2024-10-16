package com.sn.platform.module.rule.service.noticelevel;

import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelPageReqVO;
import com.sn.platform.module.rule.controller.admin.noticelevel.vo.NoticeLevelSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.noticelevel.NoticeLevelDO;
import com.sn.platform.module.rule.dal.mysql.noticelevel.NoticeLevelMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.NOTICE_LEVEL_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link NoticeLevelServiceImpl} 的单元测试类
 *
 * @author laona
 */
@Import(NoticeLevelServiceImpl.class)
public class NoticeLevelServiceImplTest extends BaseDbUnitTest {

    @Resource
    private NoticeLevelServiceImpl noticeLevelService;

    @Resource
    private NoticeLevelMapper noticeLevelMapper;

    @Test
    public void testCreateNoticeLevel_success() {
        // 准备参数
        NoticeLevelSaveReqVO createReqVO = randomPojo(NoticeLevelSaveReqVO.class).setId(null);
        createReqVO.setId(IdUtil.simpleUUID());
        // 调用
        String noticeLevelId = noticeLevelService.createNoticeLevel(createReqVO);
        // 断言
        assertNotNull(noticeLevelId);
        // 校验记录的属性是否正确
        NoticeLevelDO noticeLevel = noticeLevelMapper.selectById(noticeLevelId);
        assertPojoEquals(createReqVO, noticeLevel, "id");
    }

    @Test
    public void testUpdateNoticeLevel_success() {
        // mock 数据
        NoticeLevelDO dbNoticeLevel = randomPojo(NoticeLevelDO.class);
        noticeLevelMapper.insert(dbNoticeLevel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        NoticeLevelSaveReqVO updateReqVO = randomPojo(NoticeLevelSaveReqVO.class, o -> {
            o.setId(dbNoticeLevel.getId()); // 设置更新的 ID
        });

        // 调用
        noticeLevelService.updateNoticeLevel(updateReqVO);
        // 校验是否更新正确
        NoticeLevelDO noticeLevel = noticeLevelMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, noticeLevel);
    }

    @Test
    public void testUpdateNoticeLevel_notExists() {
        // 准备参数
        NoticeLevelSaveReqVO updateReqVO = randomPojo(NoticeLevelSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> noticeLevelService.updateNoticeLevel(updateReqVO), NOTICE_LEVEL_NOT_EXISTS);
    }

    @Test
    public void testDeleteNoticeLevel_success() {
        // mock 数据
        NoticeLevelDO dbNoticeLevel = randomPojo(NoticeLevelDO.class);
        noticeLevelMapper.insert(dbNoticeLevel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbNoticeLevel.getId();

        // 调用
        noticeLevelService.deleteNoticeLevel(id);
       // 校验数据不存在了
       assertNull(noticeLevelMapper.selectById(id));
    }

    @Test
    public void testDeleteNoticeLevel_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> noticeLevelService.deleteNoticeLevel(id), NOTICE_LEVEL_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled
    public void testGetNoticeLevelPage() {
       // mock 数据
       NoticeLevelDO dbNoticeLevel = randomPojo(NoticeLevelDO.class, o -> { // 等会查询到
           o.setOrdinal(null);
           o.setName(null);
           o.setPublishType(null);
           o.setRemarks(null);
           o.setCreateTime(null);
       });
       noticeLevelMapper.insert(dbNoticeLevel);
       // 测试 ordinal 不匹配
       noticeLevelMapper.insert(cloneIgnoreId(dbNoticeLevel, o -> o.setOrdinal(null)));
       // 测试 name 不匹配
       noticeLevelMapper.insert(cloneIgnoreId(dbNoticeLevel, o -> o.setName(null)));
       // 测试 publishType 不匹配
       noticeLevelMapper.insert(cloneIgnoreId(dbNoticeLevel, o -> o.setPublishType(null)));
       // 测试 remarks 不匹配
       noticeLevelMapper.insert(cloneIgnoreId(dbNoticeLevel, o -> o.setRemarks(null)));
       // 测试 createTime 不匹配
       noticeLevelMapper.insert(cloneIgnoreId(dbNoticeLevel, o -> o.setCreateTime(null)));
       // 准备参数
       NoticeLevelPageReqVO reqVO = new NoticeLevelPageReqVO();
       reqVO.setOrdinal(null);
       reqVO.setName(null);
       reqVO.setPublishType(null);
       reqVO.setRemarks(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<NoticeLevelDO> pageResult = noticeLevelService.getNoticeLevelPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbNoticeLevel, pageResult.getList().get(0));
    }

}