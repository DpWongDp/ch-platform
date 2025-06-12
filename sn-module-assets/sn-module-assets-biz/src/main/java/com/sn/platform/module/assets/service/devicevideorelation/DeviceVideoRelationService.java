package com.sn.platform.module.assets.service.devicevideorelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationPageVO;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationReqVO;
import com.sn.platform.module.assets.controller.admin.devicevideorelation.vo.DeviceVideoRelationRespVO;

import java.util.List;

/**
 * 设备与摄像头绑定 Service 接口
 */
public interface DeviceVideoRelationService {

    /**
     * 创建设备与摄像头绑定记录
     *
     * @param relationVO 绑定信息的请求 VO，包含设备区域ID和设备第三方标识
     * @return 如果记录插入成功，则返回 true；否则返回 false
     */
    Boolean createRelation(DeviceVideoRelationReqVO relationVO);

    /**
     * 更新设备与摄像头绑定记录
     *
     * @param relationVO 绑定信息的请求 VO，必须包含主键 id 以及待更新字段信息
     * @return 如果记录更新成功，则返回 true；否则返回 false
     */
    Boolean updateRelation(DeviceVideoRelationReqVO relationVO);

    /**
     * 绑定设备与摄像头
     * @param relationVO 绑定信息
     * @return 结果
     */
    Boolean bindRelation(DeviceVideoRelationReqVO relationVO);

    /**
     * 根据主键 id 删除设备与摄像头绑定记录
     *
     * @param id 记录的主键 id
     * @return 如果记录删除成功，则返回 true；否则返回 false
     */
    Boolean deleteRelation(Long id);

    /**
     * 根据主键 id 查询设备与摄像头绑定记录，并转换为响应 VO 返回
     *
     * @param deviceId 设备 id
     * @return 返回对应的响应 VO 对象，如果未查询到则返回 null
     */
    DeviceVideoRelationRespVO getRelationById(String deviceId);

    /**
     * 分页查询设备与摄像头绑定记录，并转换为响应 VO 列表返回
     *
     * @param pageVO 分页查询参数
     * @return 返回封装分页数据的 PageResult 对象，包含响应 VO 列表、总记录数、当前页码、每页条数等信息
     */
    PageResult<DeviceVideoRelationRespVO> getRelationPage(DeviceVideoRelationPageVO pageVO);

    /**
     * 根据设备id查找关联的摄像头通道信息，如果不存在绑定关系，则拿空间id去拿该空间下的所有摄像头信息，并转换为响应 VO 返回
     *
     * @param deviceId 设备 id
     * @param spaceId 空间id
     * @return 返回对应的响应 VO 对象，如果未查询到则返回 null
     */
    List<DeviceVideoRelationRespVO> getVideoListByRelation(String deviceId, String spaceId);

}
