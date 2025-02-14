package com.sn.platform.module.rule.service.sceneaction;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionPageReqVO;
import com.sn.platform.module.rule.controller.admin.sceneaction.vo.SceneActionSaveReqVO;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.dal.mysql.sceneaction.SceneActionMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.rule.enums.ErrorCodeConstants.SCENE_ACTION_NOT_EXISTS;

/**
 * 场景执行器 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class SceneActionServiceImpl extends ServiceImpl<SceneActionMapper, SceneActionDO> implements SceneActionService {

    @Resource
    private SceneActionMapper sceneActionMapper;

    @Override
    public String createSceneAction(SceneActionSaveReqVO createReqVO) {
        // 插入
        SceneActionDO sceneAction = BeanUtils.toBean(createReqVO, SceneActionDO.class);
        sceneActionMapper.insert(sceneAction);
        // 返回
        return sceneAction.getId();
    }

    @Override
    public void updateSceneAction(SceneActionSaveReqVO updateReqVO) {
        // 校验存在
        validateSceneActionExists(updateReqVO.getId());
        // 更新
        SceneActionDO updateObj = BeanUtils.toBean(updateReqVO, SceneActionDO.class);
        sceneActionMapper.updateById(updateObj);
    }

    @Override
    public void deleteSceneAction(String id) {
        // 校验存在
        validateSceneActionExists(id);
        // 删除
        sceneActionMapper.deleteById(id);
    }

    @SuppressWarnings("all")
    private SceneActionDO validateSceneActionExists(String id) {
        var entity = sceneActionMapper.selectById(id);
        if (entity == null) {
            throw exception(SCENE_ACTION_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public SceneActionDO getSceneAction(String id) {
        return sceneActionMapper.selectById(id);
    }

    @Override
    public PageResult<SceneActionDO> getSceneActionPage(SceneActionPageReqVO pageReqVO) {
        return sceneActionMapper.selectPage(pageReqVO);
    }

    @Override
    public SceneActionDO getSceneActionBySceneId(String sceneId) {
        return sceneActionMapper.selectOne(SceneActionDO::getSceneId, sceneId);
    }

    @Override
    public SceneActionDO getSceneActionByTriggerId(String triggerId) {
        return sceneActionMapper.selectOne(SceneActionDO::getTriggerId, triggerId);
    }

    @Override
    public void deleteSceneActionBySceneId(String sceneId) {
        sceneActionMapper.delete(SceneActionDO::getSceneId, sceneId);
    }

    @Override
    public List<SceneActionDO> getAllSceneActionList(SceneActionPageReqVO pageReqVO) {
        return sceneActionMapper.selectAllList(pageReqVO);
    }

}