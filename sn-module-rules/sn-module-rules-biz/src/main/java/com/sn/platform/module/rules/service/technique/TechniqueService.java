package com.sn.platform.module.rules.service.technique;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniquePageReqVO;
import com.sn.platform.module.rules.controller.admin.technique.vo.TechniqueUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.technique.TechniqueDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产工艺 Service 接口
 *
 * @author 超级管理员
 */
public interface TechniqueService {

    /**
     * 创建生产工艺
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createTechnique(@Valid TechniqueCreateReqVO createReqVO);

    /**
     * 更新生产工艺
     *
     * @param updateReqVO 更新信息
     */
    void updateTechnique(@Valid TechniqueUpdateReqVO updateReqVO);

    /**
     * 删除生产工艺
     *
     * @param id 编号
     */
    void deleteTechnique(String id);

    /**
    * 批量删除生产工艺
    * @param ids ids
    */
    void deleteBatchTechnique(Set<String> ids);

    /**
     * 获得生产工艺
     *
     * @param id 编号
     * @return 生产工艺
     */
    TechniqueDO getTechnique(String id);

    /**
     * 获得生产工艺列表
     *
     * @param ids 编号
     * @return 生产工艺列表
     */
    List<TechniqueDO> getTechniqueList(Collection<String> ids);

    /**
     * 获得生产工艺分页
     *
     * @param pageReqVO 分页查询
     * @return 生产工艺分页
     */
    PageResult<TechniqueDO> getTechniquePage(TechniquePageReqVO pageReqVO);

    /**
     * 获得生产工艺列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产工艺列表
     */
    List<TechniqueDO> getTechniqueList(TechniqueExportReqVO exportReqVO);


    /**
    * 获得所有生产工艺列表
    *
    * @return 生产工艺列表
    */
    List<TechniqueDO> getAllTechniqueList();
    
    /**
     * 获取 mapper
     * @return BaseMapperX
     */
    BaseMapperX<TechniqueDO> getBaseMapper();

}
