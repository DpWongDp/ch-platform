package com.sn.platform.module.security.service.videobind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindCreateReqVO;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindExportReqVO;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindPageReqVO;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.videobind.VideoBindDO;
import com.sn.platform.module.security.dal.mysql.videobind.VideoBindMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomString;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.VIDEO_BIND_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link VideoBindServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(VideoBindServiceImpl.class)
public class VideoBindServiceImplTest extends BaseDbUnitTest {

    @Resource
    private VideoBindServiceImpl videoBindService;

    @Resource
    private VideoBindMapper videoBindMapper;

    @Test
    public void testCreateVideoBind_success() {
        // 准备参数
        VideoBindCreateReqVO reqVO = randomPojo(VideoBindCreateReqVO.class);

        // 调用
        String videoBindId = videoBindService.createVideoBind(reqVO);
        // 断言
        assertNotNull(videoBindId);
        // 校验记录的属性是否正确
        VideoBindDO videoBind = videoBindMapper.selectById(videoBindId);
        assertPojoEquals(reqVO, videoBind);
    }

    @Test
    public void testUpdateVideoBind_success() {
        // mock 数据
        VideoBindDO dbVideoBind = randomPojo(VideoBindDO.class);
        videoBindMapper.insert(dbVideoBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        VideoBindUpdateReqVO reqVO = randomPojo(VideoBindUpdateReqVO.class, o -> {
            o.setId(dbVideoBind.getId()); // 设置更新的 ID
        });

        // 调用
        videoBindService.updateVideoBind(reqVO);
        // 校验是否更新正确
        VideoBindDO videoBind = videoBindMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, videoBind);
    }

    @Test
    public void testUpdateVideoBind_notExists() {
        // 准备参数
        VideoBindUpdateReqVO reqVO = randomPojo(VideoBindUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> videoBindService.updateVideoBind(reqVO), VIDEO_BIND_NOT_EXISTS);
    }

    @Test
    public void testDeleteVideoBind_success() {
        // mock 数据
        VideoBindDO dbVideoBind = randomPojo(VideoBindDO.class);
        videoBindMapper.insert(dbVideoBind);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbVideoBind.getId();

        // 调用
        videoBindService.deleteVideoBind(id);
       // 校验数据不存在了
       assertNull(videoBindMapper.selectById(id));
    }

    @Test
    public void testDeleteVideoBind_notExists() {
        // 准备参数
        String id = randomString();

        // 调用, 并断言异常
        assertServiceException(() -> videoBindService.deleteVideoBind(id), VIDEO_BIND_NOT_EXISTS);
    }

    private String randomStringId() {
        return randomString();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetVideoBindPage() {
       // mock 数据
       VideoBindDO dbVideoBind = randomPojo(VideoBindDO.class, o -> { // 等会查询到
           o.setOrderType(null);
           o.setDeviceId(null);
           o.setCreateTime(null);
       });
       videoBindMapper.insert(dbVideoBind);
       // 测试 orderType 不匹配
       videoBindMapper.insert(cloneIgnoreId(dbVideoBind, o -> o.setOrderType(null)));
       // 测试 deviceId 不匹配
       videoBindMapper.insert(cloneIgnoreId(dbVideoBind, o -> o.setDeviceId(null)));
       // 测试 createTime 不匹配
       videoBindMapper.insert(cloneIgnoreId(dbVideoBind, o -> o.setCreateTime(null)));
       // 准备参数
       VideoBindPageReqVO reqVO = new VideoBindPageReqVO();
       reqVO.setOrderType(null);
       reqVO.setDeviceId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<VideoBindDO> pageResult = videoBindService.getVideoBindPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbVideoBind, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetVideoBindList() {
       // mock 数据
       VideoBindDO dbVideoBind = randomPojo(VideoBindDO.class, o -> { // 等会查询到
           o.setOrderType(null);
           o.setDeviceId(null);
           o.setCreateTime(null);
       });
       videoBindMapper.insert(dbVideoBind);
       // 测试 orderType 不匹配
       videoBindMapper.insert(cloneIgnoreId(dbVideoBind, o -> o.setOrderType(null)));
       // 测试 deviceId 不匹配
       videoBindMapper.insert(cloneIgnoreId(dbVideoBind, o -> o.setDeviceId(null)));
       // 测试 createTime 不匹配
       videoBindMapper.insert(cloneIgnoreId(dbVideoBind, o -> o.setCreateTime(null)));
       // 准备参数
       VideoBindExportReqVO reqVO = new VideoBindExportReqVO();
       reqVO.setOrderType(null);
       reqVO.setDeviceId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<VideoBindDO> list = videoBindService.getVideoBindList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbVideoBind, list.get(0));
    }

}
