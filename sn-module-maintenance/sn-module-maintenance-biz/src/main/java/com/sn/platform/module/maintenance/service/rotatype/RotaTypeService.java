package com.sn.platform.module.maintenance.service.rotatype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypePageReqVO;
import com.sn.platform.module.maintenance.controller.admin.rotatype.vo.RotaTypeUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.rotatype.RotaTypeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 班次类型管理 Service 接口
 *
 * @author 广西文船
 */
public interface RotaTypeService {

    /**
     * 创建班次类型管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRotaType(@Valid RotaTypeCreateReqVO createReqVO);

    /**
     * 更新班次类型管理
     *
     * @param updateReqVO 更新信息
     */
    void updateRotaType(@Valid RotaTypeUpdateReqVO updateReqVO);

    /**
     * 删除班次类型管理
     *
     * @param id 编号
     */
    void deleteRotaType(Long id);

    /**
    * 批量删除班次类型管理
    * @param ids ids
    */
    void deleteBatchRotaType(Set<Long> ids);

    /**
     * 获得班次类型管理
     *
     * @param id 编号
     * @return 班次类型管理
     */
    RotaTypeDO getRotaType(Long id);

    /**
     * 获得班次类型管理列表
     *
     * @param ids 编号
     * @return 班次类型管理列表
     */
    List<RotaTypeDO> getRotaTypeList(Collection<Long> ids);

    /**
     * 获得班次类型管理分页
     *
     * @param pageReqVO 分页查询
     * @return 班次类型管理分页
     */
    PageResult<RotaTypeDO> getRotaTypePage(RotaTypePageReqVO pageReqVO);

    /**
     * 获得班次类型管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 班次类型管理列表
     */
    List<RotaTypeDO> getRotaTypeList(RotaTypeExportReqVO exportReqVO);


    /**
    * 获得所有班次类型管理列表
    *
    * @return 班次类型管理列表
    */
    List<RotaTypeDO> getAllRotaTypeList();

}
