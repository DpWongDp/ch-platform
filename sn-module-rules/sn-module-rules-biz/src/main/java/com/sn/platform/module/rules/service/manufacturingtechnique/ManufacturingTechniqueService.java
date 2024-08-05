package com.sn.platform.module.rules.service.manufacturingtechnique;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueCreateReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueExportReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniquePageReqVO;
import com.sn.platform.module.rules.controller.admin.manufacturingtechnique.vo.ManufacturingTechniqueUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.manufacturingtechnique.ManufacturingTechniqueDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * MES生产工艺 Service 接口
 *
 * @author 超级管理员
 */
public interface ManufacturingTechniqueService {

    /**
     * 创建MES生产工艺
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createManufacturingTechnique(@Valid ManufacturingTechniqueCreateReqVO createReqVO);

    /**
     * 更新MES生产工艺
     *
     * @param updateReqVO 更新信息
     */
    void updateManufacturingTechnique(@Valid ManufacturingTechniqueUpdateReqVO updateReqVO);

    /**
     * 删除MES生产工艺
     *
     * @param id 编号
     */
    void deleteManufacturingTechnique(String id);

    /**
    * 批量删除MES生产工艺
    * @param ids ids
    */
    void deleteBatchManufacturingTechnique(Set<String> ids);

    /**
     * 获得MES生产工艺
     *
     * @param id 编号
     * @return MES生产工艺
     */
    ManufacturingTechniqueDO getManufacturingTechnique(String id);

    /**
     * 获得MES生产工艺列表
     *
     * @param ids 编号
     * @return MES生产工艺列表
     */
    List<ManufacturingTechniqueDO> getManufacturingTechniqueList(Collection<String> ids);

    /**
     * 获得MES生产工艺分页
     *
     * @param pageReqVO 分页查询
     * @return MES生产工艺分页
     */
    PageResult<ManufacturingTechniqueDO> getManufacturingTechniquePage(ManufacturingTechniquePageReqVO pageReqVO);

    /**
     * 获得MES生产工艺列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return MES生产工艺列表
     */
    List<ManufacturingTechniqueDO> getManufacturingTechniqueList(ManufacturingTechniqueExportReqVO exportReqVO);


    /**
    * 获得所有MES生产工艺列表
    *
    * @return MES生产工艺列表
    */
    List<ManufacturingTechniqueDO> getAllManufacturingTechniqueList();

}
