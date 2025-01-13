package com.sn.platform.module.building.service.depreciationrecord;

import cn.hutool.core.bean.BeanUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.module.building.dal.mysql.depreciationrecord.DepreciationRecordMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DEPRECIATION_RECORD_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link DepreciationRecordServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@SpringBootTest
public class DepreciationRecordServiceImplTest {

    @Resource
    private DepreciationRecordServiceImpl depreciationRecordService;

    @Resource
    private DepreciationRecordMapper depreciationRecordMapper;

    @BeforeEach
    public void init() {
        TenantContextHolder.setTenantId(1862435255707201537L);
        SecurityFrameworkUtils.setLoginUserNoRequest(new LoginUser().setId(1862435259423354882L));
    }

    @Test
    public void testCreateDepreciationRecord_success() {
        // 准备参数
        DepreciationRecordSaveReqVO createReqVO = randomPojo(DepreciationRecordSaveReqVO.class).setId(null);

        // 调用
        String depreciationRecordId = depreciationRecordService.createDepreciationRecord(createReqVO);
        // 断言
        assertNotNull(depreciationRecordId);
        // 校验记录的属性是否正确
        DepreciationRecordDO depreciationRecord = depreciationRecordMapper.selectById(depreciationRecordId);
        assertPojoEquals(createReqVO, depreciationRecord, "id", "code");
    }

    @Test
    public void testUpdateDepreciationRecord_success() {
        // mock 数据
        DepreciationRecordDO dbDepreciationRecord = randomPojo(DepreciationRecordDO.class);
        depreciationRecordMapper.insert(dbDepreciationRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DepreciationRecordSaveReqVO updateReqVO = randomPojo(DepreciationRecordSaveReqVO.class, o -> {
            o.setId(dbDepreciationRecord.getId()); // 设置更新的 ID
        });

        // 调用
        depreciationRecordService.updateDepreciationRecord(updateReqVO);
        // 校验是否更新正确
        DepreciationRecordDO depreciationRecord = depreciationRecordMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, depreciationRecord);
    }

    @Test
    public void testUpdateDepreciationRecord_andCreateDetails_success() {
        // mock 数据
        DepreciationRecordDO dbDepreciationRecord = depreciationRecordMapper.selectById(1877643206776823810L);
        // depreciationRecordMapper.insert(dbDepreciationRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DepreciationRecordSaveReqVO updateReqVO = BeanUtil.copyProperties(dbDepreciationRecord, DepreciationRecordSaveReqVO.class);
        updateReqVO.setStatus(1);
        // 调用
        depreciationRecordService.updateDepreciationRecord(updateReqVO);
        // 校验是否更新正确
        DepreciationRecordDO depreciationRecord = depreciationRecordMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, depreciationRecord, "status");
    }

    @Test
    public void testUpdateDepreciationRecord_notExists() {
        // 准备参数
        DepreciationRecordSaveReqVO updateReqVO = randomPojo(DepreciationRecordSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> depreciationRecordService.updateDepreciationRecord(updateReqVO), DEPRECIATION_RECORD_NOT_EXISTS);
    }

    @Test
    public void testDeleteDepreciationRecord_success() {
        // mock 数据
        DepreciationRecordDO dbDepreciationRecord = randomPojo(DepreciationRecordDO.class);
        depreciationRecordMapper.insert(dbDepreciationRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbDepreciationRecord.getId();

        // 调用
        depreciationRecordService.deleteDepreciationRecord(id);
        // 校验数据不存在了
        assertNull(depreciationRecordMapper.selectById(id));
    }

    @Test
    public void testDeleteDepreciationRecord_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> depreciationRecordService.deleteDepreciationRecord(id), DEPRECIATION_RECORD_NOT_EXISTS);
    }

    private String randomStringId() {
        return cn.hutool.core.util.IdUtil.randomUUID();
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDepreciationRecordPage() {
        // mock 数据
        DepreciationRecordDO dbDepreciationRecord = randomPojo(DepreciationRecordDO.class, o -> { // 等会查询到
            o.setCode(null);
            o.setTotal(null);
            o.setReason(null);
            o.setRegisterTime(null);
            o.setStatus(null);
            o.setApprover(null);
            o.setApproverName(null);
            o.setCreateTime(null);
            o.setRegistrant(null);
        });
        depreciationRecordMapper.insert(dbDepreciationRecord);
        // 测试 code 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setCode(null)));
        // 测试 total 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setTotal(null)));
        // 测试 reason 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setReason(null)));
        // 测试 registerTime 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setRegisterTime(null)));
        // 测试 status 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setStatus(null)));
        // 测试 approver 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setApprover(null)));
        // 测试 approverName 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setApproverName(null)));
        // 测试 createTime 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setCreateTime(null)));
        // 测试 registrant 不匹配
        depreciationRecordMapper.insert(cloneIgnoreId(dbDepreciationRecord, o -> o.setRegistrant(null)));
        // 准备参数
        DepreciationRecordPageReqVO reqVO = new DepreciationRecordPageReqVO();
        reqVO.setCode(null);
        reqVO.setTotal(null);
        reqVO.setReason(null);
        reqVO.setRegisterTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setStatus(null);
        reqVO.setApprover(null);
        reqVO.setApproverName(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setRegistrant(null);

        // 调用
        PageResult<DepreciationRecordDO> pageResult = depreciationRecordService.getDepreciationRecordPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbDepreciationRecord, pageResult.getList().get(0));
    }

}