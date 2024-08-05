package com.sn.platform.module.assets.service.scenedevice;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceCreateReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceExportReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDevicePageReqVO;
import com.sn.platform.module.assets.controller.admin.scenedevice.vo.SceneDeviceUpdateReqVO;
import com.sn.platform.module.assets.convert.scenedevice.SceneDeviceConvert;
import com.sn.platform.module.assets.dal.dataobject.scenedevice.SceneDeviceDO;
import com.sn.platform.module.assets.dal.mysql.scenedevice.SceneDeviceMapper;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.assets.enums.ErrorCodeConstants.SCENE_DEVICE_NOT_EXISTS;

/**
 * 生产设备场景关联设备管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class SceneDeviceServiceImpl implements SceneDeviceService {

    @Resource
    private SceneDeviceMapper sceneDeviceMapper;

    @Override
    public Long createSceneDevice(SceneDeviceCreateReqVO createReqVO) {
        // 插入
        SceneDeviceDO sceneDevice = SceneDeviceConvert.INSTANCE.convert(createReqVO);
        sceneDeviceMapper.insert(sceneDevice);
        // 返回
        return sceneDevice.getId();
    }

    @Override
    public void updateSceneDevice(SceneDeviceUpdateReqVO updateReqVO) {
        // 校验存在
        validateSceneDeviceExists(updateReqVO.getId());
        // 更新
        SceneDeviceDO updateObj = SceneDeviceConvert.INSTANCE.convert(updateReqVO);
        sceneDeviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteSceneDevice(Long id) {
        // 校验存在
        validateSceneDeviceExists(id);
        // 删除
        sceneDeviceMapper.deleteById(id);
    }

    @SuppressWarnings("ALL")
    private SceneDeviceDO validateSceneDeviceExists(Long id) {
        SceneDeviceDO result = sceneDeviceMapper.selectById(id);
        if (result == null) {
            throw exception(SCENE_DEVICE_NOT_EXISTS);
        }
        return result;
    }

    @Override
    public void deleteBatchSceneDevice(Set<Long> ids) {
        // 校验存在
        validateSceneDeviceExists(ids);
        // 删除
        sceneDeviceMapper.deleteBatchIds(ids);
    }

    @SuppressWarnings("ALL")
    private List<SceneDeviceDO> validateSceneDeviceExists(Set<Long> ids) {
        List<SceneDeviceDO> resultList = sceneDeviceMapper
            .selectList(SceneDeviceDO::getId, ids);
        Set<Long> idResult = resultList
            .stream()
            .map(SceneDeviceDO::getId)
            .collect(Collectors.toSet());
        if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            SCENE_DEVICE_NOT_EXISTS.getCode(),
            SCENE_DEVICE_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
        }
        return resultList;
    }

    @Override
    public SceneDeviceDO getSceneDevice(Long id) {
        return sceneDeviceMapper.selectById(id);
    }

    @Override
    public List<SceneDeviceDO> getSceneDeviceList(Collection<Long> ids) {
        return sceneDeviceMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<SceneDeviceDO> getSceneDevicePage(SceneDevicePageReqVO pageReqVO) {
        return sceneDeviceMapper.selectPage(pageReqVO);
    }

    @Override
    public List<SceneDeviceDO> getSceneDeviceList(SceneDeviceExportReqVO exportReqVO) {
        return sceneDeviceMapper.selectList(exportReqVO);
    }

    @Override
    public List<SceneDeviceDO> getAllSceneDeviceList() {
        return sceneDeviceMapper.selectList(new SceneDeviceExportReqVO());
    }

}
