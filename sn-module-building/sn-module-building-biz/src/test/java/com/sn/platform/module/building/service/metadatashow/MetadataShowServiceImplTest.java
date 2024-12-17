package com.sn.platform.module.building.service.metadatashow;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowPageReqVO;
import com.sn.platform.module.building.controller.admin.metadatashow.vo.MetadataShowSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.metadatashow.MetadataShowDO;
import com.sn.platform.module.building.dal.mysql.metadatashow.MetadataShowMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.METADATA_SHOW_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link MetadataShowServiceImpl} 的单元测试类
 *
 * @author laona
 * @date 2024年12月16日
 */
@Import(MetadataShowServiceImpl.class)
public class MetadataShowServiceImplTest extends BaseDbUnitTest {

    @Resource
    private MetadataShowServiceImpl metadataShowService;

    @Resource
    private MetadataShowMapper metadataShowMapper;

    @Test
    public void testCreateMetadataShow_success() {
        // 准备参数
        MetadataShowSaveReqVO createReqVO = randomPojo(MetadataShowSaveReqVO.class).setId(null);

        // 调用
        String metadataShowId = metadataShowService.createMetadataShow(createReqVO);
        // 断言
        assertNotNull(metadataShowId);
        // 校验记录的属性是否正确
        MetadataShowDO metadataShow = metadataShowMapper.selectById(metadataShowId);
        assertPojoEquals(createReqVO, metadataShow, "id");
    }

    @Test
    public void testUpdateMetadataShow_success() {
        // mock 数据
        MetadataShowDO dbMetadataShow = randomPojo(MetadataShowDO.class);
        metadataShowMapper.insert(dbMetadataShow);// @Sql: 先插入出一条存在的数据
        // 准备参数
        MetadataShowSaveReqVO updateReqVO = randomPojo(MetadataShowSaveReqVO.class, o -> {
            o.setId(dbMetadataShow.getId()); // 设置更新的 ID
        });

        // 调用
        metadataShowService.updateMetadataShow(updateReqVO);
        // 校验是否更新正确
        MetadataShowDO metadataShow = metadataShowMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, metadataShow);
    }

    @Test
    public void testUpdateMetadataShow_notExists() {
        // 准备参数
        MetadataShowSaveReqVO updateReqVO = randomPojo(MetadataShowSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> metadataShowService.updateMetadataShow(updateReqVO), METADATA_SHOW_NOT_EXISTS);
    }

    @Test
    public void testDeleteMetadataShow_success() {
        // mock 数据
        MetadataShowDO dbMetadataShow = randomPojo(MetadataShowDO.class);
        metadataShowMapper.insert(dbMetadataShow);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbMetadataShow.getId();

        // 调用
        metadataShowService.deleteMetadataShow(id);
       // 校验数据不存在了
       assertNull(metadataShowMapper.selectById(id));
    }

    @Test
    public void testDeleteMetadataShow_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> metadataShowService.deleteMetadataShow(id), METADATA_SHOW_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled
    public void testGetMetadataShowPage() {
       // mock 数据
       MetadataShowDO dbMetadataShow = randomPojo(MetadataShowDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setType(null);
           o.setDataState(null);
           o.setReplicatedState(null);
           o.setPlaying(null);
           o.setCover(null);
           o.setTerminalSns(null);
           o.setDeviceNames(null);
           o.setCreateTime(null);
       });
       metadataShowMapper.insert(dbMetadataShow);
       // 测试 name 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setName(null)));
       // 测试 type 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setType(null)));
       // 测试 dataState 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setDataState(null)));
       // 测试 replicatedState 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setReplicatedState(null)));
       // 测试 playing 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setPlaying(null)));
       // 测试 cover 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setCover(null)));
       // 测试 terminalSns 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setTerminalSns(null)));
       // 测试 deviceNames 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setDeviceNames(null)));
       // 测试 createTime 不匹配
       metadataShowMapper.insert(cloneIgnoreId(dbMetadataShow, o -> o.setCreateTime(null)));
       // 准备参数
       MetadataShowPageReqVO reqVO = new MetadataShowPageReqVO();
       reqVO.setName(null);
       reqVO.setType(null);
       reqVO.setDataState(null);
       reqVO.setReplicatedState(null);
       reqVO.setPlaying(null);
       reqVO.setCover(null);
       reqVO.setTerminalSns(null);
       reqVO.setDeviceNames(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<MetadataShowDO> pageResult = metadataShowService.getMetadataShowPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbMetadataShow, pageResult.getList().get(0));
    }

}