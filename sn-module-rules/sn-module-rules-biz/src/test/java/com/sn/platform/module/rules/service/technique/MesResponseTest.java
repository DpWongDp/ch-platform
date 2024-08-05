package com.sn.platform.module.rules.service.technique;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.module.rules.controller.admin.ruleconfig.vo.RuleConfigCreateReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquedevice.vo.TechniqueDeviceCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeCreateReqVO;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import com.sn.platform.module.rules.dal.dataobject.techniquedevice.TechniqueDeviceDO;
import com.sn.platform.module.rules.dal.dataobject.techniquevolume.TechniqueVolumeDO;
import com.sn.platform.module.rules.mes.Technique4MesDTO;
import com.sn.platform.module.rules.mes.TechniqueDeviceAttribute4MesDTO;
import com.sn.platform.module.rules.service.ruleconfig.RuleConfigService;
import com.sn.platform.module.rules.service.techniquedevice.TechniqueDeviceService;
import com.sn.platform.module.rules.service.techniquevolume.TechniqueVolumeService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Optional;

/**
 * <h1>MES 系统接口返回参数测试</h1>
 *
 * @author laona
 * @since 2024/3/25
 */
@Slf4j
@SuppressWarnings("Duplicates")
@SpringBootTest
public class MesResponseTest {
    
    @Autowired
    private TechniqueService techniqueService;
    @Autowired
    private TechniqueVolumeService volumeService;
    @Autowired
    private TechniqueDeviceService deviceService;
    @Autowired
    private RuleConfigService ruleConfigService;
    
    private static Boolean canSave = false;
    
    @BeforeAll
    static void contextLoad() {
        // canSave = true;
    }
    
    @Test
    void deleteOldData() {
        // 需要保存前进行删除
        techniqueService.getBaseMapper().delete(
                Wrappers.<TechniqueDO>lambdaQuery()
                        .eq(TechniqueDO::getPlanDetailCode, "xxsgjh-23-0718-001")
        );
        
        volumeService.getBaseMapper().delete(
                Wrappers.<TechniqueVolumeDO>lambdaQuery()
                        .eq(TechniqueVolumeDO::getPlanDetailCode, "xxsgjh-23-0718-001")
        );
        
        deviceService.getBaseMapper().delete(
                Wrappers.<TechniqueDeviceDO>lambdaQuery()
                        .eq(TechniqueDeviceDO::getPlanDetailCode, "xxsgjh-23-0718-001")
        );
    }
    
    @Test
    void testForMES() {
        Technique4MesDTO technique4MesDTO = getTechnique4MesDTO();
        
        TechniqueCreateReqVO createReqVO = new TechniqueCreateReqVO();
        BeanUtils.copyProperties(technique4MesDTO, createReqVO);
        
        // 转换日期
        Optional.ofNullable(technique4MesDTO.getStartTime())
                .map(Long::valueOf)
                .map(LocalDateTimeUtil::of)
                .ifPresent(createReqVO::setStartTime);
        Optional.ofNullable(technique4MesDTO.getEndTime())
                .map(Long::valueOf)
                .map(LocalDateTimeUtil::of)
                .ifPresent(createReqVO::setEndTime);
        Optional.ofNullable(technique4MesDTO.getRespStartTime())
                .map(Long::valueOf)
                .map(LocalDateTimeUtil::of)
                .ifPresent(createReqVO::setRespStartTime);
        Optional.ofNullable(technique4MesDTO.getRespEndTime())
                .map(Long::valueOf)
                .map(LocalDateTimeUtil::of)
                .ifPresent(createReqVO::setRespEndTime);
        
        log.info("生产工艺计划信息: [{}]", JSONUtil.toJsonStr(createReqVO));

        techniqueService.createTechnique(createReqVO);
        
        test_parseVolumeList();
        test_parseDeviceList();
    }
    
    @Test
    void test_parseVolumeList() {
        Technique4MesDTO technique4MesDTO = getTechnique4MesDTO();
        
        TechniqueCreateReqVO createReqVO = new TechniqueCreateReqVO();
        BeanUtils.copyProperties(technique4MesDTO, createReqVO);
        log.info("生产工艺计划信息: [{}]", JSONUtil.toJsonStr(createReqVO));
        
        Assert.notEmpty(technique4MesDTO.getVolumeList(), "物量列表不能为空");
        technique4MesDTO.getVolumeList()
                .parallelStream()
                .map(volume -> {
                    Assert.notNull(volume, () -> "物量信息不能为空");
                    TechniqueVolumeCreateReqVO volumeCreateReqVO = new TechniqueVolumeCreateReqVO();
                    BeanUtils.copyProperties(volume, volumeCreateReqVO);
                    volumeCreateReqVO.setPlanDetailCode(technique4MesDTO.getPlanDetailCode());
                    volumeCreateReqVO.setPlanDetailName(technique4MesDTO.getPlanDetailName());
                    return volumeCreateReqVO;
                })
                .peek(volumeService::createTechniqueVolume)
                .forEach(r -> log.info("设备物料信息: [{}]", JSONUtil.toJsonStr(r)));
        
    }
    
    @Test
    void test_parseDeviceList() {
        Technique4MesDTO technique4MesDTO = getTechnique4MesDTO();
        
        TechniqueCreateReqVO createReqVO = new TechniqueCreateReqVO();
        BeanUtils.copyProperties(technique4MesDTO, createReqVO);
        log.info("生产工艺计划信息: [{}]", JSONUtil.toJsonStr(createReqVO));
        
        Assert.notEmpty(technique4MesDTO.getDeviceList(), "设备列表不能为空");
        technique4MesDTO.getDeviceList()
                .parallelStream()
                .flatMap(device -> {
                    // 属性不能为空
                    Assert.notNull(device, () -> "设备信息不能为空");
                    Assert.notEmpty(device.getAttributeList(), () -> "设备属性不能为空");
                    // assert ObjectUtil.isNotNull(device) && CollUtil.isNotEmpty(device.getAttributeList());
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
                .peek(deviceService::createTechniqueDevice)
                .forEach(r -> log.info("设备信息: [{}]", JSONUtil.toJsonStr(r)));
    }
    
    @Test
    void test_generateRuleConfigs() {
        List<TechniqueDO> allTechniqueList = techniqueService.getAllTechniqueList();
        
        if (CollectionUtils.isEmpty(allTechniqueList)) {
            return;
        }
        allTechniqueList.forEach(te -> {
            List<TechniqueDeviceDO> techniqueDeviceDOS = deviceService.getBaseMapper().selectList(
                    Wrappers.<TechniqueDeviceDO>lambdaQuery()
                            .eq(TechniqueDeviceDO::getPlanDetailCode, te.getPlanDetailCode())
            );
            if (CollectionUtils.isEmpty(techniqueDeviceDOS)) {
                return;
            }
            techniqueDeviceDOS.stream()
                    .map(dev -> {
                        RuleConfigCreateReqVO createReqVO = new RuleConfigCreateReqVO();
                        
                        createReqVO.setCode(te.getCode());
                        createReqVO.setName(te.getName());
                        createReqVO.setConfigCode(IdUtil.fastSimpleUUID());
                        
                        createReqVO.setPlanDetailCode(te.getPlanDetailCode());
                        createReqVO.setPlanDetailName(te.getPlanDetailName());
                        createReqVO.setProjectCategoryCode(te.getProjectCategoryCode());
                        createReqVO.setProjectTechnology(te.getProjectTechnology());
                        
                        createReqVO.setStartTime(te.getStartTime());
                        createReqVO.setEndTime(te.getEndTime());
                        createReqVO.setRespStartTime(te.getRespStartTime());
                        createReqVO.setRespEndTime(te.getRespEndTime());
                        
                        createReqVO.setCorrelationDeviceId(dev.getDeviceId());
                        createReqVO.setCorrelationDeviceName(dev.getCorrelationDeviceName());
                        
                        createReqVO.setEnabled(0);
                        log.info(JSONUtil.toJsonStr(createReqVO));
                        return createReqVO;
                    })
                    .forEach(ruleConfigService::createRuleConfig);
        });
    }
    
    /**
     * 获取 DTO
     *
     * @return {@link Technique4MesDTO} MES 返回的工艺参数 DTO
     */
    private static Technique4MesDTO getTechnique4MesDTO() {
        // String str = canSave
        //         ? ResourceUtil.readUtf8Str("MockData.json")
        //         : ResourceUtil.readUtf8Str("demo.json");
        String str = ResourceUtil.readUtf8Str("MockData.json");
        Technique4MesDTO technique4MesDTO = JSONObject.parseObject(str, Technique4MesDTO.class);
        Assert.notNull(technique4MesDTO, () -> "Mock MES 数据失败");
        log.info("techniqueDO: [{}]", JSONObject.toJSON(technique4MesDTO));
        return technique4MesDTO;
    }
}
