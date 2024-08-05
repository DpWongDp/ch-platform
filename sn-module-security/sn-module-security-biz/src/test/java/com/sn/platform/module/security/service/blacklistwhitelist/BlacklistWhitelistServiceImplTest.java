package com.sn.platform.module.security.service.blacklistwhitelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistExportReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistPageReqVO;
import com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo.BlacklistWhitelistUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.blacklistwhitelist.BlacklistWhitelistDO;
import com.sn.platform.module.security.dal.mysql.blacklistwhitelist.BlacklistWhitelistMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.BLACKLIST_WHITELIST_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link BlacklistWhitelistServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(BlacklistWhitelistServiceImpl.class)
public class BlacklistWhitelistServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BlacklistWhitelistServiceImpl blacklistWhitelistService;

    @Resource
    private BlacklistWhitelistMapper blacklistWhitelistMapper;

    @Test
    public void testCreateBlacklistWhitelist_success() {
        // 准备参数
        BlacklistWhitelistCreateReqVO reqVO = randomPojo(BlacklistWhitelistCreateReqVO.class);

        // 调用
        Long blacklistWhitelistId = blacklistWhitelistService.createBlacklistWhitelist(reqVO);
        // 断言
        assertNotNull(blacklistWhitelistId);
        // 校验记录的属性是否正确
        BlacklistWhitelistDO blacklistWhitelist = blacklistWhitelistMapper.selectById(blacklistWhitelistId);
        assertPojoEquals(reqVO, blacklistWhitelist);
    }

    @Test
    public void testUpdateBlacklistWhitelist_success() {
        // mock 数据
        BlacklistWhitelistDO dbBlacklistWhitelist = randomPojo(BlacklistWhitelistDO.class);
        blacklistWhitelistMapper.insert(dbBlacklistWhitelist);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BlacklistWhitelistUpdateReqVO reqVO = randomPojo(BlacklistWhitelistUpdateReqVO.class, o -> {
            o.setId(dbBlacklistWhitelist.getId()); // 设置更新的 ID
        });

        // 调用
        blacklistWhitelistService.updateBlacklistWhitelist(reqVO);
        // 校验是否更新正确
        BlacklistWhitelistDO blacklistWhitelist = blacklistWhitelistMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, blacklistWhitelist);
    }

    @Test
    public void testUpdateBlacklistWhitelist_notExists() {
        // 准备参数
        BlacklistWhitelistUpdateReqVO reqVO = randomPojo(BlacklistWhitelistUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> blacklistWhitelistService.updateBlacklistWhitelist(reqVO), BLACKLIST_WHITELIST_NOT_EXISTS);
    }

    @Test
    public void testDeleteBlacklistWhitelist_success() {
        // mock 数据
        BlacklistWhitelistDO dbBlacklistWhitelist = randomPojo(BlacklistWhitelistDO.class);
        blacklistWhitelistMapper.insert(dbBlacklistWhitelist);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbBlacklistWhitelist.getId();

        // 调用
        blacklistWhitelistService.deleteBlacklistWhitelist(id);
       // 校验数据不存在了
       assertNull(blacklistWhitelistMapper.selectById(id));
    }

    @Test
    public void testDeleteBlacklistWhitelist_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> blacklistWhitelistService.deleteBlacklistWhitelist(id), BLACKLIST_WHITELIST_NOT_EXISTS);
    }

    @Test
    @Disabled
    public void testGetBlacklistWhitelistPage() {
       // mock 数据
       BlacklistWhitelistDO dbBlacklistWhitelist = randomPojo(BlacklistWhitelistDO.class, o -> { // 等会查询到
           o.setPhotoUrl(null);
           o.setGroupName(null);
           o.setAlarmEventCode(null);
           o.setAlarmEventName(null);
           o.setAlarmType(null);
           o.setAlarmTypeName(null);
           o.setAlarmRecordId(null);
           o.setAlarmEventId(null);
           o.setName(null);
           o.setGender(null);
           o.setPhone(null);
           o.setIdCardType(null);
           o.setIdCard(null);
           o.setWorkUnit(null);
           o.setDept(null);
           o.setJob(null);
           o.setCreateTime(null);
       });
       blacklistWhitelistMapper.insert(dbBlacklistWhitelist);
       // 测试 photoUrl 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setPhotoUrl(null)));
       // 测试 groupName 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setGroupName(null)));
       // 测试 alarmEventCode 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmEventCode(null)));
       // 测试 alarmEventName 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmEventName(null)));
       // 测试 alarmType 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmType(null)));
       // 测试 alarmTypeName 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmTypeName(null)));
       // 测试 alarmRecordId 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmRecordId(null)));
       // 测试 alarmEventId 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmEventId(null)));
       // 测试 name 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setName(null)));
       // 测试 gender 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setGender(null)));
       // 测试 phone 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setPhone(null)));
       // 测试 idCardType 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setIdCardType(null)));
       // 测试 idCard 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setIdCard(null)));
       // 测试 workUnit 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setWorkUnit(null)));
       // 测试 dept 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setDept(null)));
       // 测试 job 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setJob(null)));
       // 测试 createTime 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setCreateTime(null)));
       // 准备参数
       BlacklistWhitelistPageReqVO reqVO = new BlacklistWhitelistPageReqVO();
       reqVO.setPhotoUrl(null);
       reqVO.setGroupName(null);
       reqVO.setAlarmEventCode(null);
       reqVO.setAlarmEventName(null);
       reqVO.setAlarmType(null);
       reqVO.setAlarmTypeName(null);
       reqVO.setAlarmRecordId(null);
       reqVO.setAlarmEventId(null);
       reqVO.setName(null);
       reqVO.setGender(null);
       reqVO.setPhone(null);
       reqVO.setIdCardType(null);
       reqVO.setIdCard(null);
       reqVO.setWorkUnit(null);
       reqVO.setDept(null);
       reqVO.setJob(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<BlacklistWhitelistDO> pageResult = blacklistWhitelistService.getBlacklistWhitelistPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbBlacklistWhitelist, pageResult.getList().get(0));
    }

    @Test
    @Disabled
    public void testGetBlacklistWhitelistList() {
       // mock 数据
       BlacklistWhitelistDO dbBlacklistWhitelist = randomPojo(BlacklistWhitelistDO.class, o -> { // 等会查询到
           o.setPhotoUrl(null);
           o.setGroupName(null);
           o.setAlarmEventCode(null);
           o.setAlarmEventName(null);
           o.setAlarmType(null);
           o.setAlarmTypeName(null);
           o.setAlarmRecordId(null);
           o.setAlarmEventId(null);
           o.setName(null);
           o.setGender(null);
           o.setPhone(null);
           o.setIdCardType(null);
           o.setIdCard(null);
           o.setWorkUnit(null);
           o.setDept(null);
           o.setJob(null);
           o.setCreateTime(null);
       });
       blacklistWhitelistMapper.insert(dbBlacklistWhitelist);
       // 测试 photoUrl 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setPhotoUrl(null)));
       // 测试 groupName 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setGroupName(null)));
       // 测试 alarmEventCode 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmEventCode(null)));
       // 测试 alarmEventName 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmEventName(null)));
       // 测试 alarmType 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmType(null)));
       // 测试 alarmTypeName 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmTypeName(null)));
       // 测试 alarmRecordId 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmRecordId(null)));
       // 测试 alarmEventId 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setAlarmEventId(null)));
       // 测试 name 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setName(null)));
       // 测试 gender 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setGender(null)));
       // 测试 phone 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setPhone(null)));
       // 测试 idCardType 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setIdCardType(null)));
       // 测试 idCard 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setIdCard(null)));
       // 测试 workUnit 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setWorkUnit(null)));
       // 测试 dept 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setDept(null)));
       // 测试 job 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setJob(null)));
       // 测试 createTime 不匹配
       blacklistWhitelistMapper.insert(cloneIgnoreId(dbBlacklistWhitelist, o -> o.setCreateTime(null)));
       // 准备参数
       BlacklistWhitelistExportReqVO reqVO = new BlacklistWhitelistExportReqVO();
       reqVO.setPhotoUrl(null);
       reqVO.setGroupName(null);
       reqVO.setAlarmEventCode(null);
       reqVO.setAlarmEventName(null);
       reqVO.setAlarmType(null);
       reqVO.setAlarmTypeName(null);
       reqVO.setAlarmRecordId(null);
       reqVO.setAlarmEventId(null);
       reqVO.setName(null);
       reqVO.setGender(null);
       reqVO.setPhone(null);
       reqVO.setIdCardType(null);
       reqVO.setIdCard(null);
       reqVO.setWorkUnit(null);
       reqVO.setDept(null);
       reqVO.setJob(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<BlacklistWhitelistDO> list = blacklistWhitelistService.getBlacklistWhitelistList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbBlacklistWhitelist, list.get(0));
    }

}
