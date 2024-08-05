package com.sn.platform.module.rules.service.alarmtype;

import cn.hutool.core.util.RandomUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeExportReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypePageReqVO;
import com.sn.platform.module.rules.controller.admin.alarmtype.vo.AlarmTypeUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.alarmtype.AlarmTypeDO;
import com.sn.platform.module.rules.dal.mysql.alarmtype.AlarmTypeMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.UUID;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.ALARM_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AlarmTypeServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(AlarmTypeServiceImpl.class)
public class AlarmTypeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AlarmTypeServiceImpl alarmTypeService;

    @Resource
    private AlarmTypeMapper alarmTypeMapper;

    @Test
    public void testCreateAlarmType_success() {
        // 准备参数
        AlarmTypeCreateReqVO reqVO = randomPojo(AlarmTypeCreateReqVO.class);

        // 调用
        String alarmTypeId = alarmTypeService.createAlarmType(reqVO);
        // 断言
        assertNotNull(alarmTypeId);
        // 校验记录的属性是否正确
        AlarmTypeDO alarmType = alarmTypeMapper.selectById(alarmTypeId);
        assertPojoEquals(reqVO, alarmType);
    }

    @Test
    public void testUpdateAlarmType_success() {
        // mock 数据
        AlarmTypeDO dbAlarmType = randomPojo(AlarmTypeDO.class);
        alarmTypeMapper.insert(dbAlarmType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AlarmTypeUpdateReqVO reqVO = randomPojo(AlarmTypeUpdateReqVO.class, o -> {
            o.setId(dbAlarmType.getId()); // 设置更新的 ID
        });

        // 调用
        alarmTypeService.updateAlarmType(reqVO);
        // 校验是否更新正确
        AlarmTypeDO alarmType = alarmTypeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, alarmType);
    }

    @Test
    public void testUpdateAlarmType_notExists() {
        // 准备参数
        AlarmTypeUpdateReqVO reqVO = randomPojo(AlarmTypeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> alarmTypeService.updateAlarmType(reqVO), ALARM_TYPE_NOT_EXISTS);
    }

    @Test
    public void testDeleteAlarmType_success() {
        // mock 数据
        AlarmTypeDO dbAlarmType = randomPojo(AlarmTypeDO.class);
        alarmTypeMapper.insert(dbAlarmType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAlarmType.getId();

        // 调用
        alarmTypeService.deleteAlarmType(id);
       // 校验数据不存在了
       assertNull(alarmTypeMapper.selectById(id));
    }

    @Test
    public void testDeleteAlarmType_notExists() {
        // 准备参数
        String id = RandomUtil.randomString(32);

        // 调用, 并断言异常
        assertServiceException(() -> alarmTypeService.deleteAlarmType(id), ALARM_TYPE_NOT_EXISTS);
    }
    
    private String randomStringId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAlarmTypePage() {
       // mock 数据
       AlarmTypeDO dbAlarmType = randomPojo(AlarmTypeDO.class, o -> { // 等会查询到
           o.setRuleAlarmType(null);
           o.setRemarks(null);
           o.setCreateTime(null);
       });
       alarmTypeMapper.insert(dbAlarmType);
       // 测试 ruleAlarmType 不匹配
       alarmTypeMapper.insert(cloneIgnoreId(dbAlarmType, o -> o.setRuleAlarmType(null)));
       // 测试 remarks 不匹配
       alarmTypeMapper.insert(cloneIgnoreId(dbAlarmType, o -> o.setRemarks(null)));
       // 测试 createTime 不匹配
       alarmTypeMapper.insert(cloneIgnoreId(dbAlarmType, o -> o.setCreateTime(null)));
       // 准备参数
       AlarmTypePageReqVO reqVO = new AlarmTypePageReqVO();
       reqVO.setRuleAlarmType(null);
       reqVO.setRemarks(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<AlarmTypeDO> pageResult = alarmTypeService.getAlarmTypePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAlarmType, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAlarmTypeList() {
       // mock 数据
       AlarmTypeDO dbAlarmType = randomPojo(AlarmTypeDO.class, o -> { // 等会查询到
           o.setRuleAlarmType(null);
           o.setRemarks(null);
           o.setCreateTime(null);
       });
       alarmTypeMapper.insert(dbAlarmType);
       // 测试 ruleAlarmType 不匹配
       alarmTypeMapper.insert(cloneIgnoreId(dbAlarmType, o -> o.setRuleAlarmType(null)));
       // 测试 remarks 不匹配
       alarmTypeMapper.insert(cloneIgnoreId(dbAlarmType, o -> o.setRemarks(null)));
       // 测试 createTime 不匹配
       alarmTypeMapper.insert(cloneIgnoreId(dbAlarmType, o -> o.setCreateTime(null)));
       // 准备参数
       AlarmTypeExportReqVO reqVO = new AlarmTypeExportReqVO();
       reqVO.setRuleAlarmType(null);
       reqVO.setRemarks(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<AlarmTypeDO> list = alarmTypeService.getAlarmTypeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbAlarmType, list.get(0));
    }

}
