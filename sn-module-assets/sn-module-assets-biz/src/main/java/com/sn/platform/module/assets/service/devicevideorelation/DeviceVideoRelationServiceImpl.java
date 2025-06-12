package com.sn.platform.module.assets.service.devicevideorelation;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationPageVO;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationReqVO;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.dataobject.devicevideorelation.DeviceVideoRelationDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.dal.mysql.devicevideorelation.DeviceVideoRelationMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 设备与摄像头绑定 Service 实现类
 */
@Service
@Slf4j
public class DeviceVideoRelationServiceImpl implements DeviceVideoRelationService {

    private final DeviceVideoRelationMapper deviceVideoRelationMapper;
    private final DeviceMapper deviceMapper;

    public DeviceVideoRelationServiceImpl(DeviceVideoRelationMapper deviceVideoRelationMapper, DeviceMapper deviceMapper) {
        this.deviceVideoRelationMapper = deviceVideoRelationMapper;
        this.deviceMapper = deviceMapper;
    }

    /**
     * 创建设备与摄像头绑定记录，将 VO 转换为 DO 后入库。
     *
     * @param relationVO 绑定信息的请求 VO，包含设备区域ID和设备第三方标识
     * @return 如果记录插入成功，则返回 true；否则返回 false
     */
    @Override
    public Boolean createRelation(DeviceVideoRelationReqVO relationVO) {
        log.info("创建设备与摄像头绑定信息请求: {}", relationVO);
        DeviceVideoRelationDO relationDO = new DeviceVideoRelationDO();
        if (relationVO.getId() != null && !relationVO.getId().isEmpty()) {
            try {
                relationDO.setId(relationVO.getId());
            } catch (NumberFormatException e) {
                log.error("转换 id 失败: {}", relationVO.getId(), e);
                return false;
            }
        }
        relationDO.setCameraId(relationVO.getCameraId());
        relationDO.setCreateTime(LocalDateTime.now());
        relationDO.setUpdateTime(LocalDateTime.now());
        int result = deviceVideoRelationMapper.insert(relationDO);
        return result > 0;
    }

    /**
     * 更新设备与摄像头绑定记录，将 VO 转换为 DO 后更新数据库记录。
     *
     * @param relationVO 绑定信息的请求 VO，必须包含主键 id 以及待更新字段信息
     * @return 如果记录更新成功，则返回 true；否则返回 false
     */
    @Override
    public Boolean updateRelation(DeviceVideoRelationReqVO relationVO) {
        log.info("更新设备与摄像头绑定信息请求: {}", relationVO);
        DeviceVideoRelationDO relationDO = new DeviceVideoRelationDO();
        if (relationVO.getId() == null || relationVO.getId().isEmpty()) {
            log.error("更新失败: id 为空");
            return false;
        }
        try {
            relationDO.setId(relationVO.getId());
        } catch (NumberFormatException e) {
            log.error("转换 id 失败: {}", relationVO.getId(), e);
            return false;
        }
        relationDO.setCameraId(relationVO.getCameraId());
        relationDO.setUpdateTime(LocalDateTime.now());
        int result = deviceVideoRelationMapper.updateById(relationDO);
        return result > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean bindRelation(DeviceVideoRelationReqVO relationVO) {
        String[] deviceIds = relationVO.getDeviceIds().split(",");
        for (String deviceId : deviceIds) {
            List<DeviceVideoRelationDO> deviceVideoRelationList = deviceVideoRelationMapper.selectList(Wrappers.<DeviceVideoRelationDO>lambdaQuery()
                    .eq(DeviceVideoRelationDO::getDeviceId, deviceId));
            if(CollectionUtil.isNotEmpty(deviceVideoRelationList)){
                deviceVideoRelationMapper.deleteByIds(deviceVideoRelationList.stream()
                        .map(DeviceVideoRelationDO::getId).collect(Collectors.toList()));
            }
            DeviceVideoRelationDO deviceVideoRelationDO = new DeviceVideoRelationDO();
            deviceVideoRelationDO.setDeviceId(deviceId);
            DeviceDO cameraDevice = deviceMapper.selectById(relationVO.getCameraId());
            if(ObjectUtil.isNull(cameraDevice) || StrUtil.isBlank(cameraDevice.getThirdId())){
                throw exception("摄像头设备信息不存在或者无第三方标识");
            }
            deviceVideoRelationDO.setCameraId(cameraDevice.getId());
            deviceVideoRelationDO.setCameraName(cameraDevice.getDeviceName());
            deviceVideoRelationDO.setCameraThirdId(cameraDevice.getThirdId());
            deviceVideoRelationMapper.insert(deviceVideoRelationDO);
        }
        return true;
    }

    /**
     * 根据主键 id 删除设备与摄像头绑定记录。
     *
     * @param id 记录的主键 id
     * @return 如果记录删除成功，则返回 true；否则返回 false
     */
    @Override
    public Boolean deleteRelation(Long id) {
        log.info("删除设备与摄像头绑定记录, id: {}", id);
        int result = deviceVideoRelationMapper.deleteById(id);
        return result > 0;
    }

    /**
     * 根据主键 id 查询设备与摄像头绑定记录，并将 DO 转换为响应 VO 返回。
     *
     * @param deviceId 设备id
     * @return 返回对应的响应 VO 对象，如果未查询到则返回 null
     */
    @Override
    public DeviceVideoRelationRespVO getRelationById(String deviceId) {
        DeviceVideoRelationDO relationDO = deviceVideoRelationMapper.selectOne(Wrappers.<DeviceVideoRelationDO>lambdaQuery()
                .eq(DeviceVideoRelationDO::getDeviceId, deviceId));
        if (ObjectUtil.isNull(relationDO)) {
            DeviceVideoRelationRespVO relationVO = new DeviceVideoRelationRespVO();
            relationVO.setDeviceId(deviceId);
            return relationVO;
        }
        // 将 DO 转换为 RespVO
        return BeanUtils.toBean(relationDO, DeviceVideoRelationRespVO.class);
    }

    /**
     * 分页查询设备与摄像头绑定记录：
     * <ul>
     *   <li>构造 MyBatis‑Plus 的 Page 对象</li>
     *   <li>调用 Mapper 层查询方法 queryPage()</li>
     *   <li>将查询到的 DO 列表转换为响应 VO 列表</li>
     *   <li>封装为 PageResult 返回</li>
     * </ul>
     *
     * @param reqVO 分页查询请求 VO
     * @return 返回封装分页数据的 PageResult 对象
     */
    @Override
    public PageResult<DeviceVideoRelationRespVO> getRelationPage(DeviceVideoRelationPageVO reqVO) {
        // 构造分页对象
        Page<DeviceVideoRelationDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        IPage<DeviceVideoRelationRespVO> iPage = deviceMapper.selectNotVideoPage(page, reqVO);
        // 封装并返回分页结果
        PageResult<DeviceVideoRelationRespVO> pageResult = new PageResult<>();
        pageResult.setList(iPage.getRecords());
        pageResult.setTotal(iPage.getTotal());
        return pageResult;
    }

    @Override
    public List<DeviceVideoRelationRespVO> getVideoListByRelation(String deviceId, String spaceId) {
        List<DeviceVideoRelationRespVO> resultList = new ArrayList<>();
        DeviceVideoRelationDO relationDO = deviceVideoRelationMapper.selectOne(Wrappers.<DeviceVideoRelationDO>lambdaQuery()
                .eq(DeviceVideoRelationDO::getDeviceId, deviceId));
        // 如果不存在绑定关系，则通过空间id查找
        if (ObjectUtil.isNull(relationDO)) {
            List<DeviceDO> videoDOList = deviceMapper.getVideoListBySpaceId(spaceId);
            videoDOList.forEach(deviceDO -> {
                DeviceVideoRelationRespVO respVO = new DeviceVideoRelationRespVO();
                respVO.setDeviceId(deviceDO.getId());
                respVO.setDeviceName(deviceDO.getDeviceName());
                respVO.setProductId(deviceDO.getProductId());
                respVO.setSpaceId(deviceDO.getSpaceId());
                respVO.setSpaceName(deviceDO.getSpaceName());
                respVO.setCameraId(deviceDO.getThirdId());
                resultList.add(respVO);
            });
            return resultList;
        }
        // 将 DO 转换为 RespVO
        DeviceVideoRelationRespVO respVO = BeanUtils.toBean(relationDO, DeviceVideoRelationRespVO.class);
        resultList.add(respVO);
        return resultList;
    }
}
