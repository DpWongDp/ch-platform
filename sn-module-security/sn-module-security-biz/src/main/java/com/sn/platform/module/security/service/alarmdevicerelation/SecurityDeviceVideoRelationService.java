package com.sn.platform.module.security.service.alarmdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationPageVO;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationReqVO;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationRespVO;

import java.util.Map;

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
    Boolean createRelation(SecurityDeviceVideoRelationReqVO relationVO);

    /**
     * 更新设备与摄像头绑定记录
     *
     * @param relationVO 绑定信息的请求 VO，必须包含主键 id 以及待更新字段信息
     * @return 如果记录更新成功，则返回 true；否则返回 false
     */
    Boolean updateRelation(SecurityDeviceVideoRelationReqVO relationVO);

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
     * @param id 记录的主键 id
     * @return 返回对应的响应 VO 对象，如果未查询到则返回 null
     */
    SecurityDeviceVideoRelationRespVO getRelationById(Long id);

    /**
     * 分页查询设备与摄像头绑定记录，并转换为响应 VO 列表返回
     *
     * @param pageVO 分页查询参数
     * @return 返回封装分页数据的 PageResult 对象，包含响应 VO 列表、总记录数、当前页码、每页条数等信息
     */
    PageResult<SecurityDeviceVideoRelationRespVO> getRelationPage(SecurityDeviceVideoRelationPageVO pageVO);


    /**
     * 获取设备与摄像头绑定关系
     *
     * @return 返回一个map，key为设备编号，value为关联的摄像头
     */
    Map<String, String> getDeviceRelationMap();

}
