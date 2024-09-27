package com.sn.platform.module.linkage.service.rules;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespActionDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesPageReqVO;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesRespVO;
import com.sn.platform.module.linkage.controller.admin.rules.vo.LinkageRulesSaveReqVO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneRespVO;
import com.sn.platform.module.linkage.dal.dataobject.rules.LinkageRulesDO;
import com.sn.platform.module.linkage.dal.dataobject.rulesaction.LinkageRulesActionDO;
import com.sn.platform.module.linkage.dal.dataobject.scene.LinkageSceneDO;
import com.sn.platform.module.linkage.dal.mysql.rules.LinkageRulesMapper;
import com.sn.platform.module.linkage.dal.mysql.rulesaction.LinkageRulesActionMapper;
import com.sn.platform.module.linkage.dal.mysql.scene.LinkageSceneMapper;
import com.sn.platform.module.linkage.job.CustomQuartzJob;
import com.sn.platform.module.linkage.service.QuartzService;
import com.sn.platform.module.linkage.service.scene.LinkageSceneService;
import com.sn.platform.module.linkage.utils.CronUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.linkage.enums.ErrorCodeConstants.CRON_EXPRESSION_IS_ILLEGAL;
import static com.sn.platform.module.linkage.enums.ErrorCodeConstants.LINKAGE_RULES_NOT_EXISTS;

/**
 * 规则 Service 实现类
 *
 * @author ZHH
 */
@Slf4j
@Service
@Validated
public class LinkageRulesServiceImpl implements LinkageRulesService {

    @Resource
    private LinkageRulesMapper linkageRulesMapper;
    @Resource
    private LinkageRulesActionMapper linkageRulesActionMapper;
    @Resource
    private LinkageSceneMapper linkageSceneMapper;
    @Autowired
    private QuartzService quartzService;
    @Autowired
    private DeviceApi deviceApi;

    @Override
    public Long createLinkageRules(LinkageRulesSaveReqVO createReqVO) {
        // 1. 校验
        boolean isValid = CronUtil.validExpression(createReqVO.getCronTrigger());
        if (!isValid) {
            throw exception(CRON_EXPRESSION_IS_ILLEGAL);
        }
        // 插入
        LinkageRulesDO linkageRules = BeanUtils.toBean(createReqVO, LinkageRulesDO.class);
        List<LinkageRulesActionSaveReqVO> actionList = new ArrayList<>();
        List<DeviceRespActionDTO> deviceRespDTOS = createReqVO.getDevice();
        List<LinkageRulesActionDO> insertAction = new ArrayList<>();
        Long id = null;
        //删除联动动作和新增
        if (createReqVO.getId() != null) {
            linkageRulesActionMapper.delete(LinkageRulesActionDO::getRefId, createReqVO.getId());
            linkageRulesMapper.updateById(linkageRules);
        } else {
            linkageRules.setId(IdGenerator.getSnowflakeId());
            linkageRulesMapper.insert(linkageRules);
            id = linkageRules.getId();
        }
        if (deviceRespDTOS != null && deviceRespDTOS.size() > 0) {
            // 解析前端传入设备信息为动作执行
            for (DeviceRespActionDTO deviceRespDTO : deviceRespDTOS) {
                LinkageRulesActionSaveReqVO temp = new LinkageRulesActionSaveReqVO();
                temp.setDeviceCategory(deviceRespDTO.getProductName());
                temp.setDeviceId(String.valueOf(deviceRespDTO.getId()));
                temp.setDeviceIdentification(deviceRespDTO.getThirdId());
                temp.setDeviceLocation(deviceRespDTO.getDevicePlace());
                temp.setSubSystemName(createReqVO.getCategoryCode());
                temp.setServiceActionValue(String.valueOf(deviceRespDTO.getChoice()));
                if (createReqVO.getId() != null) {
                    temp.setRefId(String.valueOf(createReqVO.getId()));
                } else {
                    temp.setRefId(String.valueOf(id));
                }
                actionList.add(temp);
            }
            insertAction = BeanUtils.toBean(actionList, LinkageRulesActionDO.class);
            linkageRulesActionMapper.insertBatch(insertAction);
        }
        if (createReqVO.getRuleStatus() == 1) {
            quartzService.pauseJob(String.valueOf(linkageRules.getId()), linkageRules.getId().toString());
            quartzService.deleteJob(String.valueOf(linkageRules.getId()), linkageRules.getId().toString());
            quartzService.addJob(CustomQuartzJob.class, String.valueOf(linkageRules.getId()), linkageRules.getId().toString(), linkageRules.getCronTrigger());
        } else {
            quartzService.pauseJob(String.valueOf(linkageRules.getId()), linkageRules.getId().toString());
            quartzService.deleteJob(String.valueOf(linkageRules.getId()), linkageRules.getId().toString());
        }
        // 返回
        return 0L;
    }

    @Override
    public void updateLinkageRules(LinkageRulesSaveReqVO updateReqVO) {
        // 校验存在
        validateLinkageRulesExists(updateReqVO.getId());
        // 更新
        LinkageRulesDO updateObj = BeanUtils.toBean(updateReqVO, LinkageRulesDO.class);
        linkageRulesMapper.updateById(updateObj);
    }

    @Override
    public void deleteLinkageRules(Long id) {
        // 校验存在
        validateLinkageRulesExists(id);
        // 删除
        linkageRulesMapper.deleteById(id);
        quartzService.deleteJob(String.valueOf(id), String.valueOf(id));
    }

    private void validateLinkageRulesExists(Long id) {
        if (linkageRulesMapper.selectById(id) == null) {
            throw exception(LINKAGE_RULES_NOT_EXISTS);
        }
    }

    @Override
    public LinkageRulesRespVO getLinkageRules(Long id) {
        List<DeviceRespActionDTO> deviceRespDTOS = new ArrayList<>();
        List<LinkageSceneRespVO> linkageSceneRespVOS = new ArrayList<>();
        LinkageRulesDO linkageRulesDO = linkageRulesMapper.selectById(id);
        LinkageRulesRespVO linkageRulesRespVO = BeanUtils.toBean(linkageRulesDO, LinkageRulesRespVO.class);
        List<LinkageRulesActionDO> linkageRulesActionDOS = new ArrayList<>();
        if (linkageRulesRespVO.getRuleType() == 0) {
            linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, id);
        }
        if (linkageRulesRespVO.getRuleType() == 1) {
            linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, linkageRulesDO.getSceneActionIds());
        }
        List<LinkageRulesActionSaveReqVO> actionSaveReqVOS = BeanUtils.toBean(linkageRulesActionDOS, LinkageRulesActionSaveReqVO.class);
        linkageRulesRespVO.setActionList(actionSaveReqVOS);
        // 反解析动作执行为设备信息
        if (actionSaveReqVOS.size() > 0) {
            for (LinkageRulesActionSaveReqVO actionList : actionSaveReqVOS) {
                DeviceRespDTO temp = deviceApi.getDevice(Long.valueOf(actionList.getDeviceId())).getCheckedData();
                DeviceRespActionDTO deviceTemp = BeanUtils.toBean(temp, DeviceRespActionDTO.class);
                if (StringUtils.isNotBlank(actionList.getServiceActionValue())) {
                    deviceTemp.setChoice(Integer.parseInt(actionList.getServiceActionValue()));
                }
                deviceRespDTOS.add(deviceTemp);
            }
        }
        if (StringUtils.isNotBlank(linkageRulesRespVO.getSceneActionIds())) {
            List<LinkageSceneDO> sceneDOS = linkageSceneMapper.selectList(LinkageSceneDO::getId, Arrays.asList(linkageRulesRespVO.getSceneActionIds().split(",")));
            linkageSceneRespVOS = BeanUtils.toBean(sceneDOS, LinkageSceneRespVO.class);
            linkageRulesRespVO.setSceneList(linkageSceneRespVOS);
            linkageRulesRespVO.setSceneNum(linkageSceneRespVOS.size());
        }
        linkageRulesRespVO.setDevice(deviceRespDTOS);
        linkageRulesRespVO.setDeviceNum(deviceRespDTOS.size());
        return linkageRulesRespVO;
    }

    @Override
    public PageResult<LinkageRulesRespVO> getLinkageRulesPage(LinkageRulesPageReqVO pageReqVO) {
        PageResult<LinkageRulesRespVO> result = new PageResult<>();
        PageResult<LinkageRulesDO> linkageSceneDOPageResult = linkageRulesMapper.selectPage(pageReqVO);
        result = BeanUtils.toBean(linkageSceneDOPageResult, LinkageRulesRespVO.class);
        List<LinkageRulesActionDO> linkageRulesActionDOS = new ArrayList<>();
        List<LinkageRulesActionSaveReqVO> linkageRulesActionSaveReqVOS = new ArrayList<>();
        for (LinkageRulesRespVO linkageRulesRespVO : result.getList()) {
            List<DeviceRespActionDTO> deviceRespDTOS = new ArrayList<>();
            List<LinkageSceneRespVO> linkageSceneRespVOS = new ArrayList<>();
            if (linkageRulesRespVO.getRuleType() == 0) {
                linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, linkageRulesRespVO.getId());
            }
            if (linkageRulesRespVO.getRuleType() == 1) {
                linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, linkageRulesRespVO.getSceneActionIds());
            }
            List<LinkageRulesActionSaveReqVO> temp = BeanUtils.toBean(linkageRulesActionDOS, LinkageRulesActionSaveReqVO.class);
            linkageRulesActionSaveReqVOS.addAll(temp);
            linkageRulesRespVO.setActionList(linkageRulesActionSaveReqVOS);
            // 反解析动作执行为设备信息
            if (linkageRulesActionSaveReqVOS.size() > 0) {
                for (LinkageRulesActionSaveReqVO actionList : linkageRulesActionSaveReqVOS) {
                    DeviceRespDTO deviceRespDTO = deviceApi.getDevice(Long.valueOf(actionList.getDeviceId())).getCheckedData();
                    DeviceRespActionDTO deviceTemp = BeanUtils.toBean(deviceRespDTO, DeviceRespActionDTO.class);
                    if (StringUtils.isNotBlank(actionList.getServiceActionValue())) {
                        deviceTemp.setChoice(Integer.parseInt(actionList.getServiceActionValue()));
                    }
                    deviceRespDTOS.add(deviceTemp);
                }
            }
            if (StringUtils.isNotBlank(linkageRulesRespVO.getSceneActionIds())) {
                List<LinkageSceneDO> sceneDOS = linkageSceneMapper.selectList(LinkageSceneDO::getId, Arrays.asList(linkageRulesRespVO.getSceneActionIds().split(",")));
                linkageSceneRespVOS = BeanUtils.toBean(sceneDOS, LinkageSceneRespVO.class);
                linkageRulesRespVO.setSceneList(linkageSceneRespVOS);
                linkageRulesRespVO.setSceneNum(linkageSceneRespVOS.size());
            }
            linkageRulesRespVO.setDevice(deviceRespDTOS);
            linkageRulesRespVO.setDeviceNum(deviceRespDTOS.size());
        }
        return result;
    }

    @Override
    public void actionForRules(Long id, Boolean action) {
        List<LinkageRulesActionDO> linkageRulesActionDOS = new ArrayList<>();
        linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, id);
        linkageRulesActionDOS.forEach(
                elRulesEntity -> {
                    // todo 发送命令
                    if (StringUtils.isNotBlank(elRulesEntity.getServiceCode())) {
                        log.error("反控指令发送,服务code：{}，指令值：{}", elRulesEntity.getServiceCode(), elRulesEntity.getServiceActionValue());
                    }
                    if (StringUtils.isNotBlank(elRulesEntity.getAttributeCode())) {
                        log.error("反控指令发送,属性code：{}，指令值：{}", elRulesEntity.getServiceCode(), elRulesEntity.getServiceActionValue());
                    }
                }
        );
    }
}