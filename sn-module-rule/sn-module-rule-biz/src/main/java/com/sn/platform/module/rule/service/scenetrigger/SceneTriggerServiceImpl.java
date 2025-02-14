package com.sn.platform.module.rule.service.scenetrigger;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerPageReqVO;
import com.sn.platform.module.rule.controller.admin.scenetrigger.vo.SceneTriggerSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.scenetrigger.SceneTriggerDO;
import com.sn.platform.module.rule.dal.mysql.scenetrigger.SceneTriggerMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.SCENE_TRIGGER_NOT_EXISTS;

/**
 * 场景触发器 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class SceneTriggerServiceImpl extends ServiceImpl<SceneTriggerMapper, SceneTriggerDO> implements SceneTriggerService {

    @Resource
    private SceneTriggerMapper sceneTriggerMapper;

    @Override
    public String createSceneTrigger(SceneTriggerSaveReqVO createReqVO) {
        // 插入
        SceneTriggerDO sceneTrigger = BeanUtils.toBean(createReqVO, SceneTriggerDO.class);
        sceneTriggerMapper.insert(sceneTrigger);
        // 返回
        return sceneTrigger.getId();
    }

    @Override
    public void updateSceneTrigger(SceneTriggerSaveReqVO updateReqVO) {
        // 校验存在
        validateSceneTriggerExists(updateReqVO.getId());
        // 更新
        SceneTriggerDO updateObj = BeanUtils.toBean(updateReqVO, SceneTriggerDO.class);
        sceneTriggerMapper.updateById(updateObj);
    }

    @Override
    public void deleteSceneTrigger(String id) {
        // 校验存在
        validateSceneTriggerExists(id);
        // 删除
        sceneTriggerMapper.deleteById(id);
    }

    @SuppressWarnings("all")
    private SceneTriggerDO validateSceneTriggerExists(String id) {
        var entity = sceneTriggerMapper.selectById(id);
        if (entity == null) {
            throw exception(SCENE_TRIGGER_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public SceneTriggerDO getSceneTrigger(String id) {
        return sceneTriggerMapper.selectById(id);
    }

    @Override
    public PageResult<SceneTriggerDO> getSceneTriggerPage(SceneTriggerPageReqVO pageReqVO) {
        return sceneTriggerMapper.selectPage(pageReqVO);
    }

    @Override
    public SceneTriggerDO getSceneTriggerBySceneId(String sceneId) {
        return sceneTriggerMapper.selectOne(SceneTriggerDO::getSceneId, sceneId);
    }

    @Override
    public void deleteSceneTriggerBySceneId(String sceneId) {
        sceneTriggerMapper.delete(SceneTriggerDO::getSceneId, sceneId);
    }

    @Override
    public List<SceneTriggerDO> getAllSceneTriggerList(SceneTriggerPageReqVO pageReqVO) {
        return sceneTriggerMapper.selectAllList(pageReqVO);
    }

}