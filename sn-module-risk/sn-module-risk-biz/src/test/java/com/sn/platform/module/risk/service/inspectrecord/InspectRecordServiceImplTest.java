package com.sn.platform.module.risk.service.inspectrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordCreateReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordExportReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordPageReqVO;
import com.sn.platform.module.risk.controller.admin.inspectrecord.vo.InspectRecordUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.inspectrecord.InspectRecordDO;
import com.sn.platform.module.risk.dal.mysql.inspectrecord.InspectRecordMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.INSPECT_RECORD_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link InspectRecordServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(InspectRecordServiceImpl.class)
public class InspectRecordServiceImplTest extends BaseDbUnitTest {

    @Resource
    private InspectRecordServiceImpl inspectRecordService;

    @Resource
    private InspectRecordMapper inspectRecordMapper;

    @Test
    public void testCreateInspectRecord_success() {
        // 准备参数
        InspectRecordCreateReqVO reqVO = randomPojo(InspectRecordCreateReqVO.class);

        // 调用
        Long inspectRecordId = inspectRecordService.createInspectRecord(reqVO);
        // 断言
        assertNotNull(inspectRecordId);
        // 校验记录的属性是否正确
        InspectRecordDO inspectRecord = inspectRecordMapper.selectById(inspectRecordId);
        assertPojoEquals(reqVO, inspectRecord);
    }

    @Test
    public void testUpdateInspectRecord_success() {
        // mock 数据
        InspectRecordDO dbInspectRecord = randomPojo(InspectRecordDO.class);
        inspectRecordMapper.insert(dbInspectRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        InspectRecordUpdateReqVO reqVO = randomPojo(InspectRecordUpdateReqVO.class, o -> {
            o.setId(dbInspectRecord.getId()); // 设置更新的 ID
        });

        // 调用
        inspectRecordService.updateInspectRecord(reqVO);
        // 校验是否更新正确
        InspectRecordDO inspectRecord = inspectRecordMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, inspectRecord);
    }

    @Test
    public void testUpdateInspectRecord_notExists() {
        // 准备参数
        InspectRecordUpdateReqVO reqVO = randomPojo(InspectRecordUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> inspectRecordService.updateInspectRecord(reqVO), INSPECT_RECORD_NOT_EXISTS);
    }

    @Test
    public void testDeleteInspectRecord_success() {
        // mock 数据
        InspectRecordDO dbInspectRecord = randomPojo(InspectRecordDO.class);
        inspectRecordMapper.insert(dbInspectRecord);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbInspectRecord.getId();

        // 调用
        inspectRecordService.deleteInspectRecord(id);
        // 校验数据不存在了
        assertNull(inspectRecordMapper.selectById(id));
    }

    @Test
    public void testDeleteInspectRecord_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> inspectRecordService.deleteInspectRecord(id), INSPECT_RECORD_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectRecordPage() {
        // mock 数据
        InspectRecordDO dbInspectRecord = randomPojo(InspectRecordDO.class, o -> { // 等会查询到
            o.setInspectName(null);
            o.setProcessInstanceId(null);
            o.setCheckTypeId(null);
            o.setCheckTypeName(null);
            o.setInitiatorId(null);
            o.setInitiatorName(null);
            o.setInitiatorDeptId(null);
            o.setInitiatorDeptName(null);
            o.setLeaderId(null);
            o.setLeaderName(null);
            o.setInspectorId(null);
            o.setInspectorName(null);
            o.setAssemblingPlace(null);
            o.setInspectState(null);
            o.setResult(null);
            o.setAcceptorId(null);
            o.setAcceptorName(null);
            o.setAssessmentId(null);
            o.setAssessmentName(null);
            o.setAssessmentPic(null);
            o.setCreateTime(null);
        });
        inspectRecordMapper.insert(dbInspectRecord);
        // 测试 name 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectName(null)));
        // 测试 processInstanceId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setProcessInstanceId(null)));
        // 测试 checkTypeId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setCheckTypeId(null)));
        // 测试 checkTypeName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setCheckTypeName(null)));
        // 测试 initiatorId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorId(null)));
        // 测试 initiatorName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorName(null)));
        // 测试 initiatorDeptId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorDeptId(null)));
        // 测试 initiatorDeptName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorDeptName(null)));
        // 测试 leaderId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setLeaderId(null)));
        // 测试 leaderName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setLeaderName(null)));
        // 测试 inspectorId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectorId(null)));
        // 测试 inspectorName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectorName(null)));
        // 测试 assemblingPlace 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssemblingPlace(null)));
        // 测试 inspectState 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectState(null)));
        // 测试 result 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setResult(null)));
        // 测试 acceptorId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAcceptorId(null)));
        // 测试 acceptorName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAcceptorName(null)));
        // 测试 assessmentId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssessmentId(null)));
        // 测试 assessmentName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssessmentName(null)));
        // 测试 assessmentPic 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssessmentPic(null)));
        // 测试 createTime 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setCreateTime(null)));
        // 准备参数
        InspectRecordPageReqVO reqVO = new InspectRecordPageReqVO();
        reqVO.setProcessInstanceId(null);
        reqVO.setCheckTypeId(null);
        reqVO.setCheckTypeName(null);
        reqVO.setInitiatorId(null);
        reqVO.setInitiatorName(null);
        reqVO.setInitiatorDeptId(null);
        reqVO.setInitiatorDeptName(null);
        reqVO.setLeaderId(null);
        reqVO.setLeaderName(null);
        reqVO.setInspectorId(null);
        reqVO.setInspectorName(null);
        reqVO.setAssemblingPlace(null);
        reqVO.setInspectState(null);
        reqVO.setResult(null);
        reqVO.setAcceptorId(null);
        reqVO.setAcceptorName(null);
        reqVO.setAssessmentId(null);
        reqVO.setAssessmentName(null);
        reqVO.setAssessmentPic(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<InspectRecordDO> pageResult = inspectRecordService.getInspectRecordPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbInspectRecord, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetInspectRecordList() {
        // mock 数据
        InspectRecordDO dbInspectRecord = randomPojo(InspectRecordDO.class, o -> { // 等会查询到
            o.setInspectName(null);
            o.setProcessInstanceId(null);
            o.setCheckTypeId(null);
            o.setCheckTypeName(null);
            o.setInitiatorId(null);
            o.setInitiatorName(null);
            o.setInitiatorDeptId(null);
            o.setInitiatorDeptName(null);
            o.setLeaderId(null);
            o.setLeaderName(null);
            o.setInspectorId(null);
            o.setInspectorName(null);
            o.setAssemblingPlace(null);
            o.setInspectState(null);
            o.setResult(null);
            o.setAcceptorId(null);
            o.setAcceptorName(null);
            o.setAssessmentId(null);
            o.setAssessmentName(null);
            o.setAssessmentPic(null);
            o.setCreateTime(null);
        });
        inspectRecordMapper.insert(dbInspectRecord);
        // 测试 name 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectName(null)));
        // 测试 processInstanceId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setProcessInstanceId(null)));
        // 测试 checkTypeId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setCheckTypeId(null)));
        // 测试 checkTypeName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setCheckTypeName(null)));
        // 测试 initiatorId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorId(null)));
        // 测试 initiatorName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorName(null)));
        // 测试 initiatorDeptId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorDeptId(null)));
        // 测试 initiatorDeptName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInitiatorDeptName(null)));
        // 测试 leaderId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setLeaderId(null)));
        // 测试 leaderName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setLeaderName(null)));
        // 测试 inspectorId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectorId(null)));
        // 测试 inspectorName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectorName(null)));
        // 测试 assemblingPlace 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssemblingPlace(null)));
        // 测试 inspectState 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setInspectState(null)));
        // 测试 result 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setResult(null)));
        // 测试 acceptorId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAcceptorId(null)));
        // 测试 acceptorName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAcceptorName(null)));
        // 测试 assessmentId 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssessmentId(null)));
        // 测试 assessmentName 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssessmentName(null)));
        // 测试 assessmentPic 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setAssessmentPic(null)));
        // 测试 createTime 不匹配
        inspectRecordMapper.insert(cloneIgnoreId(dbInspectRecord, o -> o.setCreateTime(null)));
        // 准备参数
        InspectRecordExportReqVO reqVO = new InspectRecordExportReqVO();
        reqVO.setProcessInstanceId(null);
        reqVO.setCheckTypeId(null);
        reqVO.setCheckTypeName(null);
        reqVO.setInitiatorId(null);
        reqVO.setInitiatorName(null);
        reqVO.setInitiatorDeptId(null);
        reqVO.setInitiatorDeptName(null);
        reqVO.setLeaderId(null);
        reqVO.setLeaderName(null);
        reqVO.setInspectorId(null);
        reqVO.setInspectorName(null);
        reqVO.setAssemblingPlace(null);
        reqVO.setInspectState(null);
        reqVO.setResult(null);
        reqVO.setAcceptorId(null);
        reqVO.setAcceptorName(null);
        reqVO.setAssessmentId(null);
        reqVO.setAssessmentName(null);
        reqVO.setAssessmentPic(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        List<InspectRecordDO> list = inspectRecordService.getInspectRecordList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbInspectRecord, list.get(0));
    }
}
