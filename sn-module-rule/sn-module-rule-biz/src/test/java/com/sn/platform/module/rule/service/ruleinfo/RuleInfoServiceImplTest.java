package com.sn.platform.module.rule.service.ruleinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoPageReqVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleInfoSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.ruleinfo.RuleInfoDO;
import com.sn.platform.module.rule.dal.mysql.ruleinfo.RuleInfoMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.INFO_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link RuleInfoServiceImpl} 的单元测试类
 *
 * @author laona
 */
@Import(RuleInfoServiceImpl.class)
public class RuleInfoServiceImplTest extends BaseDbUnitTest {

    @Resource
    private RuleInfoServiceImpl infoService;

    @Resource
    private RuleInfoMapper infoMapper;

    @Test
    public void testCreateInfo_success() {
        // 准备参数
        RuleInfoSaveReqVO createReqVO = randomPojo(RuleInfoSaveReqVO.class).setId(null);
        createReqVO.setEnabled(false);
        createReqVO.setAutoCancel(true);
        // 调用
        String infoId = infoService.createInfo(createReqVO);
        // 断言
        assertNotNull(infoId);
        // 校验记录的属性是否正确
        RuleInfoDO info = infoMapper.selectById(infoId);
        assertPojoEquals(createReqVO, info, "id");
    }

    @Test
    public void testUpdateInfo_success() {
        // mock 数据
        RuleInfoDO dbInfo = randomPojo(RuleInfoDO.class);
        infoMapper.insert(dbInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        RuleInfoSaveReqVO updateReqVO = randomPojo(RuleInfoSaveReqVO.class, o -> {
            o.setId(dbInfo.getId()); // 设置更新的 ID
        });

        // 调用
        infoService.updateInfo(updateReqVO);
        // 校验是否更新正确
        RuleInfoDO info = infoMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, info);
    }

    @Test
    public void testUpdateInfo_notExists() {
        // 准备参数
        RuleInfoSaveReqVO updateReqVO = randomPojo(RuleInfoSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> infoService.updateInfo(updateReqVO), INFO_NOT_EXISTS);
    }

    @Test
    public void testDeleteInfo_success() {
        // mock 数据
        RuleInfoDO dbInfo = randomPojo(RuleInfoDO.class);
        infoMapper.insert(dbInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbInfo.getId();

        // 调用
        infoService.deleteInfo(id);
       // 校验数据不存在了
       assertNull(infoMapper.selectById(id));
    }

    @Test
    public void testDeleteInfo_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> infoService.deleteInfo(id), INFO_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled
    public void testGetInfoPage() {
       // mock 数据
       RuleInfoDO dbInfo = randomPojo(RuleInfoDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setType(null);
           o.setAlarmType(null);
           o.setFrequency(null);
           o.setProductId(null);
           o.setDevices(null);
           o.setTriggerType(null);
           o.setTriggers(null);
           o.setLevelId(null);
           o.setAutoCancel(null);
           o.setRemarks(null);
           o.setEnabled(null);
           o.setCreateTime(null);
           o.setUpdateTime(null);
       });
       infoMapper.insert(dbInfo);
       // 测试 name 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setName(null)));
       // 测试 type 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setType(null)));
       // 测试 alarmType 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setAlarmType(null)));
       // 测试 frequency 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setFrequency(null)));
       // 测试 productId 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setProductId(null)));
       // 测试 devices 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setDevices(null)));
       // 测试 triggerType 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setTriggerType(null)));
       // 测试 triggers 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setTriggers(null)));
       // 测试 levelId 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setLevelId(null)));
       // 测试 autoCancel 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setAutoCancel(null)));
       // 测试 remarks 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setRemarks(null)));
       // 测试 enabled 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setEnabled(null)));
       // 测试 createTime 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setCreateTime(null)));
       // 测试 updateTime 不匹配
       infoMapper.insert(cloneIgnoreId(dbInfo, o -> o.setUpdateTime(null)));
       // 准备参数
       RuleInfoPageReqVO reqVO = new RuleInfoPageReqVO();
       reqVO.setName(null);
       reqVO.setType(null);
       reqVO.setAlarmType(null);
       reqVO.setFrequency(null);
       reqVO.setProductId(null);
       reqVO.setDevices(null);
       reqVO.setTriggerType(null);
       reqVO.setTriggers(null);
       reqVO.setLevelId(null);
       reqVO.setAutoCancel(null);
       reqVO.setRemarks(null);
       reqVO.setEnabled(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setUpdateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<RuleInfoDO> pageResult = infoService.getInfoPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbInfo, pageResult.getList().get(0));
    }

}