package com.sn.platform.module.rules.service.manufacturingtechnique;

import cn.hutool.core.lang.UUID;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniquePageReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.manufacturingtechnique.ManufacturingTechniqueDO;
import com.sn.platform.module.rules.dal.mysql.manufacturingtechnique.ManufacturingTechniqueMapper;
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
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.MANUFACTURING_TECHNIQUE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link ManufacturingTechniqueServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(ManufacturingTechniqueServiceImpl.class)
public class ManufacturingTechniqueServiceImplTest extends BaseDbUnitTest {

    @Resource
    private ManufacturingTechniqueServiceImpl manufacturingTechniqueService;

    @Resource
    private ManufacturingTechniqueMapper manufacturingTechniqueMapper;

    @Test
    public void testCreateManufacturingTechnique_success() {
        // 准备参数
        ManufacturingTechniqueCreateReqVO reqVO = randomPojo(ManufacturingTechniqueCreateReqVO.class);

        // 调用
        String manufacturingTechniqueId = manufacturingTechniqueService.createManufacturingTechnique(reqVO);
        // 断言
        assertNotNull(manufacturingTechniqueId);
        // 校验记录的属性是否正确
        ManufacturingTechniqueDO manufacturingTechnique = manufacturingTechniqueMapper.selectById(manufacturingTechniqueId);
        assertPojoEquals(reqVO, manufacturingTechnique);
    }

    @Test
    public void testUpdateManufacturingTechnique_success() {
        // mock 数据
        ManufacturingTechniqueDO dbManufacturingTechnique = randomPojo(ManufacturingTechniqueDO.class);
        manufacturingTechniqueMapper.insert(dbManufacturingTechnique);// @Sql: 先插入出一条存在的数据
        // 准备参数
        ManufacturingTechniqueUpdateReqVO reqVO = randomPojo(ManufacturingTechniqueUpdateReqVO.class, o -> {
            o.setId(dbManufacturingTechnique.getId()); // 设置更新的 ID
        });

        // 调用
        manufacturingTechniqueService.updateManufacturingTechnique(reqVO);
        // 校验是否更新正确
        ManufacturingTechniqueDO manufacturingTechnique = manufacturingTechniqueMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, manufacturingTechnique);
    }

    @Test
    public void testUpdateManufacturingTechnique_notExists() {
        // 准备参数
        ManufacturingTechniqueUpdateReqVO reqVO = randomPojo(ManufacturingTechniqueUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> manufacturingTechniqueService.updateManufacturingTechnique(reqVO), MANUFACTURING_TECHNIQUE_NOT_EXISTS);
    }

    @Test
    public void testDeleteManufacturingTechnique_success() {
        // mock 数据
        ManufacturingTechniqueDO dbManufacturingTechnique = randomPojo(ManufacturingTechniqueDO.class);
        manufacturingTechniqueMapper.insert(dbManufacturingTechnique);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbManufacturingTechnique.getId();

        // 调用
        manufacturingTechniqueService.deleteManufacturingTechnique(id);
       // 校验数据不存在了
       assertNull(manufacturingTechniqueMapper.selectById(id));
    }

    @Test
    public void testDeleteManufacturingTechnique_notExists() {
        // 准备参数
        String id = UUID.fastUUID().toString();

        // 调用, 并断言异常
        assertServiceException(() -> manufacturingTechniqueService.deleteManufacturingTechnique(id), MANUFACTURING_TECHNIQUE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetManufacturingTechniquePage() {
       // mock 数据
       ManufacturingTechniqueDO dbManufacturingTechnique = randomPojo(ManufacturingTechniqueDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setProjectCategoryCode(null);
           o.setOrderCode(null);
           o.setOrderName(null);
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setApprovalStatus(null);
           o.setPlanDetailStatus(null);
           o.setSeatCode(null);
           o.setPipeCode(null);
           o.setPipeJointCode(null);
           o.setProjectTechnology(null);
           o.setCorrelationDeviceId(null);
           o.setCorrelationDeviceName(null);
           o.setDeviceId(null);
           o.setAttributeCode(null);
           o.setAttributeName(null);
           o.setDeviceDataType(null);
           o.setUnit(null);
           o.setAttribute(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setRespStartTime(null);
           o.setRespEndTime(null);
           o.setCycle(null);
           o.setRespUserName(null);
           o.setResponsibleDept(null);
           o.setVolume(null);
           o.setVolumeUnit(null);
           o.setVolumeType(null);
           o.setMainVolumeFlag(null);
           o.setFeedbackVolume(null);
           o.setFeedbackVolumeUnit(null);
           o.setFeedbackVolumeType(null);
           o.setFeedbackTime(null);
           o.setFeedbackUserName(null);
           o.setLeftVolume(null);
           o.setLeftVolumeUnit(null);
           o.setLeftVolumeType(null);
       });
       manufacturingTechniqueMapper.insert(dbManufacturingTechnique);
       // 测试 code 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCode(null)));
       // 测试 name 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setName(null)));
       // 测试 projectCategoryCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setProjectCategoryCode(null)));
       // 测试 orderCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setOrderCode(null)));
       // 测试 orderName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setOrderName(null)));
       // 测试 planDetailCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPlanDetailName(null)));
       // 测试 approvalStatus 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setApprovalStatus(null)));
       // 测试 planDetailStatus 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPlanDetailStatus(null)));
       // 测试 seatCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setSeatCode(null)));
       // 测试 pipeCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPipeCode(null)));
       // 测试 pipeJointCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPipeJointCode(null)));
       // 测试 projectTechnology 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setProjectTechnology(null)));
       // 测试 correlationDeviceid 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCorrelationDeviceId(null)));
       // 测试 correlationDeviceName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCorrelationDeviceName(null)));
       // 测试 deviceId 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setDeviceId(null)));
       // 测试 attributeCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setAttributeCode(null)));
       // 测试 attributeName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setAttributeName(null)));
       // 测试 deviceDataType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setDeviceDataType(null)));
       // 测试 unit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setUnit(null)));
       // 测试 attribute 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setAttribute(null)));
       // 测试 startTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setEndTime(null)));
       // 测试 respStartTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setRespStartTime(null)));
       // 测试 respEndTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setRespEndTime(null)));
       // 测试 cycle 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCycle(null)));
       // 测试 respUserName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setRespUserName(null)));
       // 测试 responsibleDept 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setResponsibleDept(null)));
       // 测试 volume 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setVolume(null)));
       // 测试 volumeUnit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setVolumeUnit(null)));
       // 测试 volumeType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setVolumeType(null)));
       // 测试 mainVolumeFlag 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setMainVolumeFlag(null)));
       // 测试 feedbackVolume 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackVolume(null)));
       // 测试 feedbackVolumeUnit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackVolumeUnit(null)));
       // 测试 feedbackVolumeType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackVolumeType(null)));
       // 测试 feedbackTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackTime(null)));
       // 测试 feedbackUserName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackUserName(null)));
       // 测试 leftVolume 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setLeftVolume(null)));
       // 测试 leftVolumeUnit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setLeftVolumeUnit(null)));
       // 测试 leftVolumeType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setLeftVolumeType(null)));
       // 准备参数
       ManufacturingTechniquePageReqVO reqVO = new ManufacturingTechniquePageReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setProjectCategoryCode(null);
       reqVO.setOrderCode(null);
       reqVO.setOrderName(null);
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setApprovalStatus(null);
       reqVO.setPlanDetailStatus(null);
       reqVO.setSeatCode(null);
       reqVO.setPipeCode(null);
       reqVO.setPipeJointCode(null);
       reqVO.setProjectTechnology(null);
       reqVO.setCorrelationDeviceId(null);
       reqVO.setCorrelationDeviceName(null);
       reqVO.setDeviceId(null);
       reqVO.setAttributeCode(null);
       reqVO.setAttributeName(null);
       reqVO.setDeviceDataType(null);
       reqVO.setUnit(null);
       reqVO.setAttribute(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCycle(null);
       reqVO.setRespUserName(null);
       reqVO.setResponsibleDept(null);
       reqVO.setVolume(null);
       reqVO.setVolumeUnit(null);
       reqVO.setVolumeType(null);
       reqVO.setMainVolumeFlag(null);
       reqVO.setFeedbackVolume(null);
       reqVO.setFeedbackVolumeUnit(null);
       reqVO.setFeedbackVolumeType(null);
       reqVO.setFeedbackTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setFeedbackUserName(null);
       reqVO.setLeftVolume(null);
       reqVO.setLeftVolumeUnit(null);
       reqVO.setLeftVolumeType(null);

       // 调用
       PageResult<ManufacturingTechniqueDO> pageResult = manufacturingTechniqueService.getManufacturingTechniquePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbManufacturingTechnique, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetManufacturingTechniqueList() {
       // mock 数据
       ManufacturingTechniqueDO dbManufacturingTechnique = randomPojo(ManufacturingTechniqueDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setProjectCategoryCode(null);
           o.setOrderCode(null);
           o.setOrderName(null);
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setApprovalStatus(null);
           o.setPlanDetailStatus(null);
           o.setSeatCode(null);
           o.setPipeCode(null);
           o.setPipeJointCode(null);
           o.setProjectTechnology(null);
           o.setCorrelationDeviceId(null);
           o.setCorrelationDeviceName(null);
           o.setDeviceId(null);
           o.setAttributeCode(null);
           o.setAttributeName(null);
           o.setDeviceDataType(null);
           o.setUnit(null);
           o.setAttribute(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setRespStartTime(null);
           o.setRespEndTime(null);
           o.setCycle(null);
           o.setRespUserName(null);
           o.setResponsibleDept(null);
           o.setVolume(null);
           o.setVolumeUnit(null);
           o.setVolumeType(null);
           o.setMainVolumeFlag(null);
           o.setFeedbackVolume(null);
           o.setFeedbackVolumeUnit(null);
           o.setFeedbackVolumeType(null);
           o.setFeedbackTime(null);
           o.setFeedbackUserName(null);
           o.setLeftVolume(null);
           o.setLeftVolumeUnit(null);
           o.setLeftVolumeType(null);
       });
       manufacturingTechniqueMapper.insert(dbManufacturingTechnique);
       // 测试 code 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCode(null)));
       // 测试 name 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setName(null)));
       // 测试 projectCategoryCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setProjectCategoryCode(null)));
       // 测试 orderCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setOrderCode(null)));
       // 测试 orderName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setOrderName(null)));
       // 测试 planDetailCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPlanDetailName(null)));
       // 测试 approvalStatus 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setApprovalStatus(null)));
       // 测试 planDetailStatus 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPlanDetailStatus(null)));
       // 测试 seatCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setSeatCode(null)));
       // 测试 pipeCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPipeCode(null)));
       // 测试 pipeJointCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setPipeJointCode(null)));
       // 测试 projectTechnology 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setProjectTechnology(null)));
       // 测试 correlationDeviceid 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCorrelationDeviceId(null)));
       // 测试 correlationDeviceName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCorrelationDeviceName(null)));
       // 测试 deviceId 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setDeviceId(null)));
       // 测试 attributeCode 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setAttributeCode(null)));
       // 测试 attributeName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setAttributeName(null)));
       // 测试 deviceDataType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setDeviceDataType(null)));
       // 测试 unit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setUnit(null)));
       // 测试 attribute 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setAttribute(null)));
       // 测试 startTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setEndTime(null)));
       // 测试 respStartTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setRespStartTime(null)));
       // 测试 respEndTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setRespEndTime(null)));
       // 测试 cycle 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setCycle(null)));
       // 测试 respUserName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setRespUserName(null)));
       // 测试 responsibleDept 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setResponsibleDept(null)));
       // 测试 volume 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setVolume(null)));
       // 测试 volumeUnit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setVolumeUnit(null)));
       // 测试 volumeType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setVolumeType(null)));
       // 测试 mainVolumeFlag 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setMainVolumeFlag(null)));
       // 测试 feedbackVolume 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackVolume(null)));
       // 测试 feedbackVolumeUnit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackVolumeUnit(null)));
       // 测试 feedbackVolumeType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackVolumeType(null)));
       // 测试 feedbackTime 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackTime(null)));
       // 测试 feedbackUserName 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setFeedbackUserName(null)));
       // 测试 leftVolume 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setLeftVolume(null)));
       // 测试 leftVolumeUnit 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setLeftVolumeUnit(null)));
       // 测试 leftVolumeType 不匹配
       manufacturingTechniqueMapper.insert(cloneIgnoreId(dbManufacturingTechnique, o -> o.setLeftVolumeType(null)));
       // 准备参数
       ManufacturingTechniqueExportReqVO reqVO = new ManufacturingTechniqueExportReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setProjectCategoryCode(null);
       reqVO.setOrderCode(null);
       reqVO.setOrderName(null);
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setApprovalStatus(null);
       reqVO.setPlanDetailStatus(null);
       reqVO.setSeatCode(null);
       reqVO.setPipeCode(null);
       reqVO.setPipeJointCode(null);
       reqVO.setProjectTechnology(null);
       reqVO.setCorrelationDeviceId(null);
       reqVO.setCorrelationDeviceName(null);
       reqVO.setDeviceId(null);
       reqVO.setAttributeCode(null);
       reqVO.setAttributeName(null);
       reqVO.setDeviceDataType(null);
       reqVO.setUnit(null);
       reqVO.setAttribute(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCycle(null);
       reqVO.setRespUserName(null);
       reqVO.setResponsibleDept(null);
       reqVO.setVolume(null);
       reqVO.setVolumeUnit(null);
       reqVO.setVolumeType(null);
       reqVO.setMainVolumeFlag(null);
       reqVO.setFeedbackVolume(null);
       reqVO.setFeedbackVolumeUnit(null);
       reqVO.setFeedbackVolumeType(null);
       reqVO.setFeedbackTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setFeedbackUserName(null);
       reqVO.setLeftVolume(null);
       reqVO.setLeftVolumeUnit(null);
       reqVO.setLeftVolumeType(null);

       // 调用
       List<ManufacturingTechniqueDO> list = manufacturingTechniqueService.getManufacturingTechniqueList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbManufacturingTechnique, list.get(0));
    }
    
    private String randomStringId() {
        return java.util.UUID.randomUUID().toString();
    }

}
