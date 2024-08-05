package com.sn.platform.module.assets.service.scene;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.scene.vo.*;
import com.sn.platform.module.assets.convert.scene.SceneConvert;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.scene.SceneDO;
import com.sn.platform.module.assets.dal.dataobject.scenedevice.SceneDeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.scene.SceneMapper;
import com.sn.platform.module.assets.dal.mysql.scenedevice.SceneDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SCENE_NOT_EXISTS;

/**
 * 生产设备场景管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class SceneServiceImpl implements SceneService {

    @Resource
    private SceneMapper sceneMapper;
    @Resource
    private SceneDeviceMapper sceneDeviceMapper;
    @Resource
    private DeviceMapper deviceMapper;
    @Override
    public Long createScene(SceneCreateReqVO createReqVO) {
        // 插入
        SceneDO scene = SceneConvert.INSTANCE.convert(createReqVO);
        sceneMapper.insert(scene);
        // 返回
        return scene.getId();
    }

    @Override
    public void updateScene(SceneUpdateReqVO updateReqVO) {
        // 校验存在
        validateSceneExists(updateReqVO.getId());
        // 更新
        SceneDO updateObj = SceneConvert.INSTANCE.convert(updateReqVO);
        sceneMapper.updateById(updateObj);
    }

    @Override
    public void deleteScene(Long id) {
        // 校验存在
        validateSceneExists(id);
        // 删除
        sceneMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private SceneDO validateSceneExists(Long id) {
        SceneDO result = sceneMapper.selectById(id);
        if (result == null) {
            throw exception(SCENE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchScene(Set<Long> ids) {
        // 校验存在
        validateSceneExists(ids);
        // 删除
        sceneMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<SceneDO> validateSceneExists(Set<Long> ids) {
        List<SceneDO> resultList = sceneMapper
            .selectList(SceneDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(SceneDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            SCENE_NOT_EXISTS.getCode(),
            SCENE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public SceneDO getScene(Long id) {
        return sceneMapper.selectById(id);
    }

    @Override
    public List<SceneDO> getSceneList(Collection<Long> ids) {
        return sceneMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<SceneDO> getScenePage(ScenePageReqVO pageReqVO) {
        return sceneMapper.selectPage(pageReqVO);
    }

    @Override
    public List<SceneDO> getSceneList(SceneExportReqVO exportReqVO) {
        return sceneMapper.selectList(exportReqVO);
    }

    @Override
    public List<SceneDO> getAllSceneList() {
        return sceneMapper.selectList(new SceneExportReqVO());
    }

    @Override
    public List<DeviceDO> getSceneDeviceList(Long id) {
        List<DeviceDO> deviceDOList=new ArrayList<>();
        LambdaQueryWrapper<SceneDeviceDO> lqw= Wrappers.lambdaQuery();
        lqw.eq(true,SceneDeviceDO::getAssetsSceneId,id);
        List<SceneDeviceDO> list=sceneDeviceMapper.selectList(lqw);
        for (SceneDeviceDO s: list) {
            deviceDOList.add(deviceMapper.selectById(s.getDeviceId()));
        }
        return deviceDOList;
    }

    @Override
    public Boolean createSceneDevice(CreateSceneDeviceReqVO createReqVO) {
        LambdaQueryWrapper<SceneDeviceDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,SceneDeviceDO::getAssetsSceneId,createReqVO.getSceneId());
        sceneDeviceMapper.delete(lqw);
        if (createReqVO.getList().size()>0){
            for (SceneDeviceDO s:createReqVO.getList()) {
                s.setAssetsSceneId(createReqVO.getSceneId());
                sceneDeviceMapper.insert(s);
            }
        }
        return true;
    }

}
