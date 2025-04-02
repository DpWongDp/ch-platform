package com.sn.platform.module.security.service.alarmdevicerelation;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationPageVO;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationReqVO;
import com.sn.platform.module.security.controller.admin.alarmdevicerelation.vo.SecurityDeviceVideoRelationRespVO;
import com.sn.platform.module.security.dal.dataobject.alarmdevicerelation.SecurityDeviceVideoRelationDO;
import com.sn.platform.module.security.dal.mysql.alarmdevicerelation.SecurityDeviceVideoRelationMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 设备与摄像头绑定 Service 实现类
 */
@Service
@Slf4j
public class SecurityDeviceVideoRelationServiceImpl implements SecurityDeviceVideoRelationService {

    @Autowired
    private SecurityDeviceVideoRelationMapper relationMapper;

    /**
     * 创建设备与摄像头绑定记录，将 VO 转换为 DO 后入库。
     *
     * @param relationVO 绑定信息的请求 VO，包含设备区域ID和设备第三方标识
     * @return 如果记录插入成功，则返回 true；否则返回 false
     */
    @Override
    public Boolean createRelation(SecurityDeviceVideoRelationReqVO relationVO) {
        log.info("创建设备与摄像头绑定信息请求: {}", relationVO);
        SecurityDeviceVideoRelationDO relationDO = new SecurityDeviceVideoRelationDO();
        if (relationVO.getId() != null && !relationVO.getId().isEmpty()) {
            try {
                relationDO.setId(Long.parseLong(relationVO.getId()));
            } catch (NumberFormatException e) {
                log.error("转换 id 失败: {}", relationVO.getId(), e);
                return false;
            }
        }
        relationDO.setCameraId(relationVO.getCameraId());
        relationDO.setDeviceCode(relationVO.getDeviceCode());
        relationDO.setCreateTime(LocalDateTime.now());
        relationDO.setUpdateTime(LocalDateTime.now());
        int result = relationMapper.insert(relationDO);
        return result > 0;
    }

    /**
     * 更新设备与摄像头绑定记录，将 VO 转换为 DO 后更新数据库记录。
     *
     * @param relationVO 绑定信息的请求 VO，必须包含主键 id 以及待更新字段信息
     * @return 如果记录更新成功，则返回 true；否则返回 false
     */
    @Override
    public Boolean updateRelation(SecurityDeviceVideoRelationReqVO relationVO) {
        log.info("更新设备与摄像头绑定信息请求: {}", relationVO);
        SecurityDeviceVideoRelationDO relationDO = new SecurityDeviceVideoRelationDO();
        if (relationVO.getId() == null || relationVO.getId().isEmpty()) {
            log.error("更新失败: id 为空");
            return false;
        }
        try {
            relationDO.setId(Long.parseLong(relationVO.getId()));
        } catch (NumberFormatException e) {
            log.error("转换 id 失败: {}", relationVO.getId(), e);
            return false;
        }
        relationDO.setCameraId(relationVO.getCameraId());
        relationDO.setDeviceCode(relationVO.getDeviceCode());
        relationDO.setUpdateTime(LocalDateTime.now());
        int result = relationMapper.updateById(relationDO);
        return result > 0;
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
        int result = relationMapper.deleteById(id);
        return result > 0;
    }

    /**
     * 根据主键 id 查询设备与摄像头绑定记录，并将 DO 转换为响应 VO 返回。
     *
     * @param id 记录的主键 id
     * @return 返回对应的响应 VO 对象，如果未查询到则返回 null
     */
    @Override
    public SecurityDeviceVideoRelationRespVO getRelationById(Long id) {
        log.info("查询设备与摄像头绑定记录, id: {}", id);
        SecurityDeviceVideoRelationDO relationDO = relationMapper.selectById(id);
        if (relationDO == null) {
            return null;
        }
        // 将 DO 转换为 RespVO
        return BeanUtils.toBean(relationDO, SecurityDeviceVideoRelationRespVO.class);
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
    public PageResult<SecurityDeviceVideoRelationRespVO> getRelationPage(SecurityDeviceVideoRelationPageVO reqVO) {
        // 构造分页对象
        Page<SecurityDeviceVideoRelationDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        // 调用 Mapper 层分页查询方法
        IPage<SecurityDeviceVideoRelationDO> iPage = relationMapper.queryPage(page, reqVO);
        // DO 转换为 RespVO
        List<SecurityDeviceVideoRelationRespVO> listVO = iPage.getRecords().stream()
                .map(doObj -> BeanUtils.toBean(doObj, SecurityDeviceVideoRelationRespVO.class))
                .collect(Collectors.toList());
        // 封装并返回分页结果
        PageResult<SecurityDeviceVideoRelationRespVO> pageResult = new PageResult<>();
        pageResult.setList(listVO);
        pageResult.setTotal(iPage.getTotal());
        return pageResult;
    }

    @Override
    public Map<String, String> getDeviceRelationMap() {
        List<SecurityDeviceVideoRelationDO> relationDOList = relationMapper.selectList();
        return relationDOList.stream()
                .collect(Collectors.toMap(
                        SecurityDeviceVideoRelationDO::getDeviceCode,
                        SecurityDeviceVideoRelationDO::getCameraId,
                        (existingValue, newValue) -> existingValue  // 当key重复时保留已有的值
                ));
    }
}
