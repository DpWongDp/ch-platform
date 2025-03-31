package com.sn.platform.module.security.service.alarmdevicerelation;

import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationReqVO;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationRespVO;

import java.util.List;

/**
 * 设备与摄像头绑定 Service 接口
 */
public interface SecurityDeviceVideoRelationService {

    /**
     * 创建设备与摄像头绑定记录
     *
     * @param relationVO 绑定信息的请求 VO，包含设备区域ID和设备第三方标识
     * @return 如果记录插入成功，则返回 true；否则返回 false
     */
    boolean createRelation(SecurityDeviceVideoRelationReqVO relationVO);

    /**
     * 更新设备与摄像头绑定记录
     *
     * @param relationVO 绑定信息的请求 VO，必须包含主键 id 以及待更新字段信息
     * @return 如果记录更新成功，则返回 true；否则返回 false
     */
    boolean updateRelation(SecurityDeviceVideoRelationReqVO relationVO);

    /**
     * 根据主键 id 删除设备与摄像头绑定记录
     *
     * @param id 记录的主键 id
     * @return 如果记录删除成功，则返回 true；否则返回 false
     */
    boolean deleteRelation(Long id);

    /**
     * 根据主键 id 查询设备与摄像头绑定记录，并转换为响应 VO 返回
     *
     * @param id 记录的主键 id
     * @return 返回对应的响应 VO 对象，如果未查询到则返回 null
     */
    SecurityDeviceVideoRelationRespVO getRelationById(Long id);

    /**
     * 查询所有设备与摄像头绑定记录，并转换为响应 VO 列表返回
     *
     * @return 返回所有绑定信息的响应 VO 列表
     */
    List<SecurityDeviceVideoRelationRespVO> listRelations();
}
