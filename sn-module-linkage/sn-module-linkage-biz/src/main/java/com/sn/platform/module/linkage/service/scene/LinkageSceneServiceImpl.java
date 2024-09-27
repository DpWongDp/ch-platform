package com.sn.platform.module.linkage.service.scene;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.linkage.controller.admin.rulesaction.vo.LinkageRulesActionSaveReqVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageScenePageReqVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneRespVO;
import com.sn.platform.module.linkage.controller.admin.scene.vo.LinkageSceneSaveReqVO;
import com.sn.platform.module.linkage.dal.dataobject.rules.LinkageRulesDO;
import com.sn.platform.module.linkage.dal.dataobject.rulesaction.LinkageRulesActionDO;
import com.sn.platform.module.linkage.dal.dataobject.scene.LinkageSceneDO;
import com.sn.platform.module.linkage.dal.mysql.rules.LinkageRulesMapper;
import com.sn.platform.module.linkage.dal.mysql.rulesaction.LinkageRulesActionMapper;
import com.sn.platform.module.linkage.dal.mysql.scene.LinkageSceneMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.linkage.enums.ErrorCodeConstants.LINKAGE_SCENE_NOT_EXISTS;
import static com.sn.platform.module.linkage.enums.ErrorCodeConstants.SCENE_BIND_IS;

/**
 * 场景 Service 实现类
 *
 * @author ZHH
 */
@Slf4j
@Service
@Validated
public class LinkageSceneServiceImpl implements LinkageSceneService {

    @Resource
    private LinkageSceneMapper linkageSceneMapper;

    @Resource
    private LinkageRulesActionMapper linkageRulesActionMapper;

    @Resource
    private LinkageRulesMapper linkageRulesMapper;

    @Resource
    private DeviceApi deviceApi;

    @Override
    public Long createLinkageScene(LinkageSceneSaveReqVO createReqVO) {
        // 插入
        LinkageSceneDO linkageScene = BeanUtils.toBean(createReqVO, LinkageSceneDO.class);
        List<LinkageRulesActionSaveReqVO> actionList = new ArrayList<>();
        List<DeviceRespDTO> deviceRespDTOS = createReqVO.getDevice();

        List<LinkageRulesActionDO> insertAction = new ArrayList<>();
        Long id = null;
        if (createReqVO.getId() != null) {
            linkageRulesActionMapper.delete(LinkageRulesActionDO::getRefId, createReqVO.getId());
            linkageSceneMapper.updateById(linkageScene);
        } else {
            linkageScene.setId(IdGenerator.getSnowflakeId());
            linkageSceneMapper.insert(linkageScene);
            id = linkageScene.getId();
        }
        if (deviceRespDTOS != null && deviceRespDTOS.size() > 0) {
            // 解析前端传入设备信息为动作执行
            for (DeviceRespDTO deviceRespDTO : deviceRespDTOS) {
                LinkageRulesActionSaveReqVO temp = new LinkageRulesActionSaveReqVO();
                temp.setDeviceCategory(deviceRespDTO.getProductName());
                temp.setDeviceId(String.valueOf(deviceRespDTO.getId()));
                temp.setDeviceIdentification(deviceRespDTO.getThirdId());
                temp.setDeviceLocation(deviceRespDTO.getDevicePlace());
                temp.setSubSystemName(createReqVO.getCategoryCode());
                if (createReqVO.getId() != null) {
                    temp.setRefId(String.valueOf(createReqVO.getId()));
                }else {
                    temp.setRefId(String.valueOf(id));
                }
                actionList.add(temp);
            }
            insertAction = BeanUtils.toBean(actionList, LinkageRulesActionDO.class);
            linkageRulesActionMapper.insertBatch(insertAction);
        }
        // 返回
        return 0L;
    }

    @Override
    public void updateLinkageScene(LinkageSceneSaveReqVO updateReqVO) {
        LinkageSceneDO linkageSceneDO = linkageSceneMapper.selectById(updateReqVO.getId());
        // 校验存在
        validateLinkageSceneExists(linkageSceneDO);
        // 更新
        LinkageSceneDO updateObj = BeanUtils.toBean(updateReqVO, LinkageSceneDO.class);
        linkageSceneMapper.updateById(updateObj);
    }

    @Override
    public void deleteLinkageScene(Long id) {
        LinkageSceneDO linkageSceneDO = linkageSceneMapper.selectById(id);
        // 校验存在
        validateLinkageSceneExists(linkageSceneDO);
        LinkageRulesDO linkageRulesDO = linkageRulesMapper.selectOne(Wrappers.<LinkageRulesDO>lambdaQuery().like(LinkageRulesDO::getSceneActionIds, id));
        LinkageSceneDO linkageSceneDO1 = linkageSceneMapper.selectOne(Wrappers.<LinkageSceneDO>lambdaQuery().like(LinkageSceneDO::getSceneIds, id));
        if (linkageRulesDO != null || linkageSceneDO1 != null) {
            throw exception(SCENE_BIND_IS);
        }
        // 删除
        linkageSceneMapper.deleteById(id);
    }

    private void validateLinkageSceneExists(LinkageSceneDO data) {
        if (data == null) {
            throw exception(LINKAGE_SCENE_NOT_EXISTS);
        }
    }

    @Override
    public LinkageSceneRespVO getLinkageScene(Long id) {
        List<LinkageSceneRespVO> sceneRespVOS = new ArrayList<>();
        List<DeviceRespDTO> deviceRespDTOS = new ArrayList<>();
        LinkageSceneDO linkageSceneDO = linkageSceneMapper.selectById(id);
        LinkageSceneRespVO linkageSceneRespVO = BeanUtils.toBean(linkageSceneDO, LinkageSceneRespVO.class);
        List<LinkageRulesActionDO> linkageRulesActionDOS = new ArrayList<>();
        if (StringUtils.isNotBlank(linkageSceneRespVO.getSceneIds())) {
            linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, Arrays.asList(linkageSceneRespVO.getSceneIds().split(",")));
            List<LinkageSceneDO> sceneDOS = linkageSceneMapper.selectList(LinkageSceneDO::getId, Arrays.asList(linkageSceneRespVO.getSceneIds().split(",")));
            sceneRespVOS = BeanUtils.toBean(sceneDOS, LinkageSceneRespVO.class);
        } else {
            linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, id);
        }
        List<LinkageRulesActionSaveReqVO> actionSaveReqVOS = BeanUtils.toBean(linkageRulesActionDOS, LinkageRulesActionSaveReqVO.class);
        linkageSceneRespVO.setActionList(actionSaveReqVOS);
        // 反解析动作执行为设备信息
        if (actionSaveReqVOS.size() > 0) {
            for (LinkageRulesActionSaveReqVO actionList : actionSaveReqVOS) {
                DeviceRespDTO temp = deviceApi.getDevice(Long.valueOf(actionList.getDeviceId())).getCheckedData();
                deviceRespDTOS.add(temp);
            }
        }
        linkageSceneRespVO.setDevice(deviceRespDTOS);
        linkageSceneRespVO.setSceneList(sceneRespVOS);
        linkageSceneRespVO.setDeviceNum(deviceRespDTOS.size());
        linkageSceneRespVO.setSceneNum(sceneRespVOS.size());
        if (sceneRespVOS.size() > 0) {
            obtainMixSceneDetail(sceneRespVOS, id);
        }
        return linkageSceneRespVO;
    }

    private void obtainMixSceneDetail(List<LinkageSceneRespVO> sceneRespVOS, Long id) {
        for (LinkageSceneRespVO sceneRespVO : sceneRespVOS) {
            List<DeviceRespDTO> deviceRespDTOSTemp = new ArrayList<>();
            List<LinkageRulesActionDO> temp = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, id);
            if (temp.size() > 0) {
                for (LinkageRulesActionDO actionList : temp) {
                    DeviceRespDTO deviceRespDTOTemp = deviceApi.getDevice(Long.valueOf(actionList.getDeviceId())).getCheckedData();
                    deviceRespDTOSTemp.add(deviceRespDTOTemp);
                }
            }
            sceneRespVO.setDevice(deviceRespDTOSTemp);
            sceneRespVO.setDeviceNum(deviceRespDTOSTemp.size());
        }
    }

    @Override
    public PageResult<LinkageSceneRespVO> getLinkageScenePage(LinkageScenePageReqVO pageReqVO) {
        PageResult<LinkageSceneRespVO> result = new PageResult<>();
        List<LinkageSceneRespVO> sceneRespVOS = new ArrayList<>();
        PageResult<LinkageSceneDO> linkageSceneDOPageResult = linkageSceneMapper.selectPage(pageReqVO);
        result = BeanUtils.toBean(linkageSceneDOPageResult, LinkageSceneRespVO.class);
        List<LinkageRulesActionDO> linkageRulesActionDOS = new ArrayList<>();
        List<LinkageRulesActionSaveReqVO> linkageRulesActionSaveReqVOS = new ArrayList<>();
        for (LinkageSceneRespVO linkageSceneRespVO : result.getList()) {
            List<DeviceRespDTO> deviceRespDTOS = new ArrayList<>();
            if (StringUtils.isNotBlank(linkageSceneRespVO.getSceneIds())) {
                linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, Arrays.asList(linkageSceneRespVO.getSceneIds().split(",")));
                List<LinkageSceneDO> sceneDOS = linkageSceneMapper.selectList(LinkageSceneDO::getId, Arrays.asList(linkageSceneRespVO.getSceneIds().split(",")));
                sceneRespVOS = BeanUtils.toBean(sceneDOS, LinkageSceneRespVO.class);
            } else {
                linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, linkageSceneRespVO.getId());
            }
            List<LinkageRulesActionSaveReqVO> temp = BeanUtils.toBean(linkageRulesActionDOS, LinkageRulesActionSaveReqVO.class);
            linkageRulesActionSaveReqVOS.addAll(temp);
            linkageSceneRespVO.setActionList(linkageRulesActionSaveReqVOS);
            if (linkageRulesActionSaveReqVOS.size() > 0) {
                for (LinkageRulesActionSaveReqVO actionList : linkageRulesActionSaveReqVOS) {
                    DeviceRespDTO deviceRespDTO = deviceApi.getDevice(Long.valueOf(actionList.getDeviceId())).getCheckedData();
                    deviceRespDTOS.add(deviceRespDTO);
                }
            }
            linkageSceneRespVO.setDevice(deviceRespDTOS);
            linkageSceneRespVO.setDeviceNum(deviceRespDTOS.size());
            linkageSceneRespVO.setSceneNum(sceneRespVOS.size());
            if (sceneRespVOS.size() > 0) {
                obtainMixSceneDetail(sceneRespVOS, linkageSceneRespVO.getId());
            }
        }
        return result;
    }

    @Override
    public void actionForRules(Long id, Boolean action) {
        LinkageSceneDO linkageSceneDO = linkageSceneMapper.selectById(id);
        // todo 一键反控接口
        List<LinkageRulesActionDO> linkageRulesActionDOS = new ArrayList<>();
        //查找对应规则根据规则匹配所有物理模型->对应执行条件是否成立
        if (StringUtils.isNotBlank(linkageSceneDO.getSceneIds())) {
            Collection<String> sceneIdList = new ArrayList<>();
            List<LinkageSceneDO> linkageSceneDOS = linkageSceneMapper.selectList(LinkageSceneDO::getId, Arrays.asList(linkageSceneDO.getSceneIds().split(",")));
            for (LinkageSceneDO linkageSceneDO1 : linkageSceneDOS) {
                sceneIdList.add(String.valueOf(linkageSceneDO1.getId()));
            }
            linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, sceneIdList);
        } else {
            linkageRulesActionDOS = linkageRulesActionMapper.selectList(LinkageRulesActionDO::getRefId, id);
        }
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