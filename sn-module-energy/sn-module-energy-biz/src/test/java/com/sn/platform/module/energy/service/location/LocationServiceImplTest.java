package com.sn.platform.module.energy.service.location;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;

import com.sn.platform.module.energy.controller.admin.location.vo.*;
import com.sn.platform.module.energy.dal.dataobject.location.LocationDO;
import com.sn.platform.module.energy.dal.mysql.location.LocationMapper;
import com.sn.platform.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.*;
import static com.sn.platform.framework.test.core.util.AssertUtils.*;
import static com.sn.platform.framework.test.core.util.RandomUtils.*;
import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.*;
import static com.sn.platform.framework.common.util.object.ObjectUtils.*;
import static com.sn.platform.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link LocationServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(LocationServiceImpl.class)
public class LocationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private LocationServiceImpl locationService;

    @Resource
    private LocationMapper locationMapper;

    @Test
    public void testCreateLocation_success() {
        // 准备参数
        LocationSaveReqVO createReqVO = randomPojo(LocationSaveReqVO.class).setId(null);

        // 调用
        String locationId = locationService.createLocation(createReqVO);
        // 断言
        assertNotNull(locationId);
        // 校验记录的属性是否正确
        LocationDO location = locationMapper.selectById(locationId);
        assertPojoEquals(createReqVO, location, "id");
    }

    @Test
    public void testUpdateLocation_success() {
        // mock 数据
        LocationDO dbLocation = randomPojo(LocationDO.class);
        locationMapper.insert(dbLocation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        LocationSaveReqVO updateReqVO = randomPojo(LocationSaveReqVO.class, o -> {
            o.setId(dbLocation.getId()); // 设置更新的 ID
        });

        // 调用
        locationService.updateLocation(updateReqVO);
        // 校验是否更新正确
        LocationDO location = locationMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, location);
    }

    @Test
    public void testUpdateLocation_notExists() {
        // 准备参数
        LocationSaveReqVO updateReqVO = randomPojo(LocationSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> locationService.updateLocation(updateReqVO), LOCATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteLocation_success() {
        // mock 数据
        LocationDO dbLocation = randomPojo(LocationDO.class);
        locationMapper.insert(dbLocation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbLocation.getId();

        // 调用
        locationService.deleteLocation(id);
       // 校验数据不存在了
       assertNull(locationMapper.selectById(id));
    }

    @Test
    public void testDeleteLocation_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> locationService.deleteLocation(id), LOCATION_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetLocationPage() {
       // mock 数据
       LocationDO dbLocation = randomPojo(LocationDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setSort(null);
           o.setParentId(null);
           o.setCreateTime(null);
       });
       locationMapper.insert(dbLocation);
       // 测试 name 不匹配
       locationMapper.insert(cloneIgnoreId(dbLocation, o -> o.setName(null)));
       // 测试 sort 不匹配
       locationMapper.insert(cloneIgnoreId(dbLocation, o -> o.setSort(null)));
       // 测试 parentId 不匹配
       locationMapper.insert(cloneIgnoreId(dbLocation, o -> o.setParentId(null)));
       // 测试 createTime 不匹配
       locationMapper.insert(cloneIgnoreId(dbLocation, o -> o.setCreateTime(null)));
       // 准备参数
       LocationPageReqVO reqVO = new LocationPageReqVO();
       reqVO.setName(null);
       reqVO.setSort(null);
       reqVO.setParentId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<LocationDO> pageResult = locationService.getLocationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbLocation, pageResult.getList().get(0));
    }

}