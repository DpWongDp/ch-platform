package com.sn.platform.module.energy.service.subitemlevel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelCreateReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelExportReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelPageReqVO;
import com.sn.platform.module.energy.controller.admin.subitemlevel.vo.SubitemLevelUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.subitemlevel.SubitemLevelDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 分项层级配置 Service 接口
 *
 * @author 超级管理员
 */
public interface SubitemLevelService {

    /**
     * 创建分项层级配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSubitemLevel(@Valid SubitemLevelCreateReqVO createReqVO);

    /**
     * 更新分项层级配置
     *
     * @param updateReqVO 更新信息
     */
    void updateSubitemLevel(@Valid SubitemLevelUpdateReqVO updateReqVO);

    /**
     * 删除分项层级配置
     *
     * @param id 编号
     */
    void deleteSubitemLevel(Long id);

    /**
    * 批量删除分项层级配置
    * @param ids ids
    */
    void deleteBatchSubitemLevel(Set<Long> ids);

    /**
     * 获得分项层级配置
     *
     * @param id 编号
     * @return 分项层级配置
     */
    SubitemLevelDO getSubitemLevel(Long id);

    /**
     * 获得分项层级配置列表
     *
     * @param ids 编号
     * @return 分项层级配置列表
     */
    List<SubitemLevelDO> getSubitemLevelList(Collection<Long> ids);

    /**
     * 获得分项层级配置分页
     *
     * @param pageReqVO 分页查询
     * @return 分项层级配置分页
     */
    PageResult<SubitemLevelDO> getSubitemLevelPage(SubitemLevelPageReqVO pageReqVO);

    /**
     * 获得分项层级配置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 分项层级配置列表
     */
    List<SubitemLevelDO> getSubitemLevelList(SubitemLevelExportReqVO exportReqVO);


    /**
    * 获得所有分项层级配置列表
    *
    * @return 分项层级配置列表
    */
    List<SubitemLevelDO> getAllSubitemLevelList();
    
    
    /**
     * baseMapper
     */
    BaseMapperX<SubitemLevelDO> getBaseMapper();
    
    /**
     * 获取旗下所有分享层级配置列表
     * @param parentId 父级分享配置 ID
     * @return 分项层级配置列表
     */
    List<SubitemLevelDO> getSubitemLevelListByParentId(Long parentId);

    /**
     * 获取第一级分项列表
     * @return 第一级分项列表
     */
    List<SubitemLevelDO> getDirectChildren();

}
