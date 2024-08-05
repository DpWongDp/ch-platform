package com.sn.platform.module.rules.service.techniquevolume;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumePageReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquevolume.TechniqueVolumeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产工艺物量 Service 接口
 *
 * @author 超级管理员
 */
public interface TechniqueVolumeService {

    /**
     * 创建生产工艺物量
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createTechniqueVolume(@Valid TechniqueVolumeCreateReqVO createReqVO);

    /**
     * 更新生产工艺物量
     *
     * @param updateReqVO 更新信息
     */
    void updateTechniqueVolume(@Valid TechniqueVolumeUpdateReqVO updateReqVO);

    /**
     * 删除生产工艺物量
     *
     * @param id 编号
     */
    void deleteTechniqueVolume(String id);

    /**
    * 批量删除生产工艺物量
    * @param ids ids
    */
    void deleteBatchTechniqueVolume(Set<String> ids);

    /**
     * 获得生产工艺物量
     *
     * @param id 编号
     * @return 生产工艺物量
     */
    TechniqueVolumeDO getTechniqueVolume(String id);

    /**
     * 获得生产工艺物量列表
     *
     * @param ids 编号
     * @return 生产工艺物量列表
     */
    List<TechniqueVolumeDO> getTechniqueVolumeList(Collection<String> ids);

    /**
     * 获得生产工艺物量分页
     *
     * @param pageReqVO 分页查询
     * @return 生产工艺物量分页
     */
    PageResult<TechniqueVolumeDO> getTechniqueVolumePage(TechniqueVolumePageReqVO pageReqVO);

    /**
     * 获得生产工艺物量列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产工艺物量列表
     */
    List<TechniqueVolumeDO> getTechniqueVolumeList(TechniqueVolumeExportReqVO exportReqVO);


    /**
    * 获得所有生产工艺物量列表
    *
    * @return 生产工艺物量列表
    */
    List<TechniqueVolumeDO> getAllTechniqueVolumeList();
    
    /**
     * 获取 mapper
     * @return BaseMapperX
     */
    BaseMapperX<TechniqueVolumeDO> getBaseMapper();
    
    /**
     * 通过计划编号删除工艺物量信息
     * @param planDetailCode 工艺计划编号
     */
    void deleteByCode(String planDetailCode);
    
}
