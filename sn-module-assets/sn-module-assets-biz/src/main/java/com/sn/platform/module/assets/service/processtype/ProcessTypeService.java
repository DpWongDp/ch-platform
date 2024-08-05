package com.sn.platform.module.assets.service.processtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processtype.vo.*;
import com.sn.platform.module.assets.dal.dataobject.processtype.ProcessTypeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产工艺类型宏观 Service 接口
 *
 * @author ZhangHH
 */
public interface ProcessTypeService {

    /**
     * 创建生产工艺类型宏观
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProcessType(@Valid ProcessTypeCreateReqVO createReqVO);

    /**
     * 更新生产工艺类型宏观
     *
     * @param updateReqVO 更新信息
     */
    void updateProcessType(@Valid ProcessTypeUpdateReqVO updateReqVO);

    /**
     * 删除生产工艺类型宏观
     *
     * @param id 编号
     */
    void deleteProcessType(Long id);

    /**
    * 批量删除生产工艺类型宏观
    * @param ids ids
    */
    void deleteBatchProcessType(Set<Long> ids);

    /**
     * 获得生产工艺类型宏观
     *
     * @param id 编号
     * @return 生产工艺类型宏观
     */
    ProcessTypeDO getProcessType(Long id);

    /**
     * 获得生产工艺类型宏观列表
     *
     * @param ids 编号
     * @return 生产工艺类型宏观列表
     */
    List<ProcessTypeDO> getProcessTypeList(Collection<Long> ids);

    /**
     * 获得生产工艺类型宏观分页
     *
     * @param pageReqVO 分页查询
     * @return 生产工艺类型宏观分页
     */
    PageResult<ProcessTypeDO> getProcessTypePage(ProcessTypePageReqVO pageReqVO);

    /**
     * 获得生产工艺类型宏观列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产工艺类型宏观列表
     */
    List<ProcessTypeDO> getProcessTypeList(ProcessTypeExportReqVO exportReqVO);


    /**
    * 获得所有生产工艺类型宏观列表
    *
    * @return 生产工艺类型宏观列表
    */
    List<ProcessTypeDO> getAllProcessTypeList();

    List<ProcessTypeRespVO> getProcessTypeListAll(ProcessTypeCreateReqVO createReqVO);
}
