package com.sn.platform.module.rules.service.technique;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniquePageReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueUpdateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeCreateReqVO;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import com.sn.platform.module.rules.dal.mysql.technique.TechniqueMapper;
import com.sn.platform.module.rules.mes.Technique4MesDTO;
import com.sn.platform.module.rules.mes.TechniqueDeviceAttribute4MesDTO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.TECHNIQUE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link TechniqueServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Slf4j
@Import(TechniqueServiceImpl.class)
public class TechniqueServiceImplTest extends BaseDbUnitTest {

    @Resource
    private TechniqueServiceImpl techniqueService;

    @Resource
    private TechniqueMapper techniqueMapper;
    
    public static void main(String[] args) {
        String str = ResourceUtil.readUtf8Str("demo.json");
        Technique4MesDTO technique4MesDTO = JSONObject.parseObject(str, Technique4MesDTO.class);
        log.info("techniqueDO: [{}]", JSONObject.toJSON(technique4MesDTO));
        
        TechniqueCreateReqVO createReqVO = new TechniqueCreateReqVO();
        BeanUtils.copyProperties(technique4MesDTO, createReqVO);
        log.info("生产工艺计划信息: [{}]", JSONUtil.toJsonStr(createReqVO));
        technique4MesDTO.setDeviceList(null);
        
        assert CollUtil.isNotEmpty(technique4MesDTO.getDeviceList()) : "发生错误   撒旦法撒旦法萨达";
        technique4MesDTO.getDeviceList()
                .parallelStream()
                .flatMap(device -> {
                    // 属性不能为空
                    assert ObjectUtil.isNotNull(device) && CollUtil.isNotEmpty(device.getAttributeList());
                    List<TechniqueDeviceAttribute4MesDTO> attributeList = device.getAttributeList();
                    return attributeList.parallelStream()
                            .map(attr -> {
                                TechniqueDeviceCreateReqVO deviceCreateReqVO = new TechniqueDeviceCreateReqVO();
                                // 填充设备信息
                                BeanUtils.copyProperties(device, deviceCreateReqVO);
                                // 填充计划信息
                                deviceCreateReqVO.setPlanDetailCode(technique4MesDTO.getPlanDetailCode());
                                deviceCreateReqVO.setPlanDetailName(technique4MesDTO.getPlanDetailName());
                                // 填充设备属性信息
                                BeanUtils.copyProperties(attr, deviceCreateReqVO);
                                return deviceCreateReqVO;
                            });
                })
                .forEach(r -> log.info("设备信息: [{}]", JSONUtil.toJsonStr(r)));
        
        assert CollUtil.isNotEmpty(technique4MesDTO.getVolumeList());
        technique4MesDTO.getVolumeList()
                .parallelStream()
                .map(volume -> {
                    TechniqueVolumeCreateReqVO volumeCreateReqVO = new TechniqueVolumeCreateReqVO();
                    BeanUtils.copyProperties(volume, volumeCreateReqVO);
                    volumeCreateReqVO.setPlanDetailCode(technique4MesDTO.getPlanDetailCode());
                    volumeCreateReqVO.setPlanDetailName(technique4MesDTO.getPlanDetailName());
                    return volumeCreateReqVO;
                })
                .forEach(r -> log.info("设备物料信息: [{}]", JSONUtil.toJsonStr(r)));
    }
    
    @Test
    public void testFormatDemoJSON() {
        String str = ResourceUtil.readUtf8Str("demo.json");
        TechniqueCreateReqVO createReqVO = JSONObject.parseObject(str, TechniqueCreateReqVO.class);
        log.info("techniqueDO: [{}]", JSONObject.toJSON(createReqVO));
    }
  
    @Test
    public void testCreateTechnique_success() {
        // 准备参数
        TechniqueCreateReqVO reqVO = randomPojo(TechniqueCreateReqVO.class);

        // 调用
        String techniqueId = techniqueService.createTechnique(reqVO);
        // 断言
        assertNotNull(techniqueId);
        // 校验记录的属性是否正确
        TechniqueDO technique = techniqueMapper.selectById(techniqueId);
        assertPojoEquals(reqVO, technique);
    }

    @Test
    public void testUpdateTechnique_success() {
        // mock 数据
        TechniqueDO dbTechnique = randomPojo(TechniqueDO.class);
        techniqueMapper.insert(dbTechnique);// @Sql: 先插入出一条存在的数据
        // 准备参数
        TechniqueUpdateReqVO reqVO = randomPojo(TechniqueUpdateReqVO.class, o -> {
            o.setId(dbTechnique.getId()); // 设置更新的 ID
        });

        // 调用
        techniqueService.updateTechnique(reqVO);
        // 校验是否更新正确
        TechniqueDO technique = techniqueMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, technique);
    }

    @Test
    public void testUpdateTechnique_notExists() {
        // 准备参数
        TechniqueUpdateReqVO reqVO = randomPojo(TechniqueUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> techniqueService.updateTechnique(reqVO), TECHNIQUE_NOT_EXISTS);
    }

    @Test
    public void testDeleteTechnique_success() {
        // mock 数据
        TechniqueDO dbTechnique = randomPojo(TechniqueDO.class);
        techniqueMapper.insert(dbTechnique);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbTechnique.getId();

        // 调用
        techniqueService.deleteTechnique(id);
       // 校验数据不存在了
       assertNull(techniqueMapper.selectById(id));
    }

    @Test
    public void testDeleteTechnique_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> techniqueService.deleteTechnique(id), TECHNIQUE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTechniquePage() {
       // mock 数据
       TechniqueDO dbTechnique = randomPojo(TechniqueDO.class, o -> { // 等会查询到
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
           o.setCorrelationDeviceName(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setRespStartTime(null);
           o.setRespEndTime(null);
           o.setCycle(null);
           o.setRespUserName(null);
           o.setResponsibleDept(null);
           o.setMainVolumeFlag(null);
           o.setCorrelationDeviceId(null);
       });
       techniqueMapper.insert(dbTechnique);
       // 测试 code 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCode(null)));
       // 测试 name 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setName(null)));
       // 测试 projectCategoryCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setProjectCategoryCode(null)));
       // 测试 orderCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setOrderCode(null)));
       // 测试 orderName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setOrderName(null)));
       // 测试 planDetailCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPlanDetailName(null)));
       // 测试 approvalStatus 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setApprovalStatus(null)));
       // 测试 planDetailStatus 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPlanDetailStatus(null)));
       // 测试 seatCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setSeatCode(null)));
       // 测试 pipeCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPipeCode(null)));
       // 测试 pipeJointCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPipeJointCode(null)));
       // 测试 projectTechnology 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setProjectTechnology(null)));
       // 测试 correlationDeviceName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCorrelationDeviceName(null)));
       // 测试 startTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setEndTime(null)));
       // 测试 respStartTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setRespStartTime(null)));
       // 测试 respEndTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setRespEndTime(null)));
       // 测试 cycle 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCycle(null)));
       // 测试 respUserName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setRespUserName(null)));
       // 测试 responsibleDept 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setResponsibleDept(null)));
       // 测试 mainVolumeFlag 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setMainVolumeFlag(null)));
       // 测试 correlationDeviceId 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCorrelationDeviceId(null)));
       // 准备参数
       TechniquePageReqVO reqVO = new TechniquePageReqVO();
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
       reqVO.setCorrelationDeviceName(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCycle(null);
       reqVO.setRespUserName(null);
       reqVO.setResponsibleDept(null);
       reqVO.setMainVolumeFlag(null);
       reqVO.setCorrelationDeviceId(null);

       // 调用
       PageResult<TechniqueDO> pageResult = techniqueService.getTechniquePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbTechnique, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTechniqueList() {
       // mock 数据
       TechniqueDO dbTechnique = randomPojo(TechniqueDO.class, o -> { // 等会查询到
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
           o.setCorrelationDeviceName(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setRespStartTime(null);
           o.setRespEndTime(null);
           o.setCycle(null);
           o.setRespUserName(null);
           o.setResponsibleDept(null);
           o.setMainVolumeFlag(null);
           o.setCorrelationDeviceId(null);
       });
       techniqueMapper.insert(dbTechnique);
       // 测试 code 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCode(null)));
       // 测试 name 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setName(null)));
       // 测试 projectCategoryCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setProjectCategoryCode(null)));
       // 测试 orderCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setOrderCode(null)));
       // 测试 orderName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setOrderName(null)));
       // 测试 planDetailCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPlanDetailName(null)));
       // 测试 approvalStatus 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setApprovalStatus(null)));
       // 测试 planDetailStatus 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPlanDetailStatus(null)));
       // 测试 seatCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setSeatCode(null)));
       // 测试 pipeCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPipeCode(null)));
       // 测试 pipeJointCode 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setPipeJointCode(null)));
       // 测试 projectTechnology 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setProjectTechnology(null)));
       // 测试 correlationDeviceName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCorrelationDeviceName(null)));
       // 测试 startTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setEndTime(null)));
       // 测试 respStartTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setRespStartTime(null)));
       // 测试 respEndTime 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setRespEndTime(null)));
       // 测试 cycle 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCycle(null)));
       // 测试 respUserName 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setRespUserName(null)));
       // 测试 responsibleDept 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setResponsibleDept(null)));
       // 测试 mainVolumeFlag 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setMainVolumeFlag(null)));
       // 测试 correlationDeviceId 不匹配
       techniqueMapper.insert(cloneIgnoreId(dbTechnique, o -> o.setCorrelationDeviceId(null)));
       // 准备参数
       TechniqueExportReqVO reqVO = new TechniqueExportReqVO();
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
       reqVO.setCorrelationDeviceName(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRespEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCycle(null);
       reqVO.setRespUserName(null);
       reqVO.setResponsibleDept(null);
       reqVO.setMainVolumeFlag(null);
       reqVO.setCorrelationDeviceId(null);

       // 调用
       List<TechniqueDO> list = techniqueService.getTechniqueList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbTechnique, list.get(0));
    }
    
    private String randomStringId() {
        return IdUtil.fastSimpleUUID();
    }
}
