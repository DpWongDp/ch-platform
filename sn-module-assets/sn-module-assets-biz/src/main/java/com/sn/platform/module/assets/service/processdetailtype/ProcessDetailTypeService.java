package com.sn.platform.module.assets.service.processdetailtype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypePageReqVO;
import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.processdetailtype.ProcessDetailTypeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 生产工艺详细工艺 Service 接口
 *
 * @author ZhangHH
 */
public interface ProcessDetailTypeService {

    /**
     * 创建生产工艺详细工艺
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createProcessDetailType(@Valid ProcessDetailTypeCreateReqVO createReqVO);

    /**
     * 更新生产工艺详细工艺
     *
     * @param updateReqVO 更新信息
     */
    void updateProcessDetailType(@Valid ProcessDetailTypeUpdateReqVO updateReqVO);

    /**
     * 删除生产工艺详细工艺
     *
     * @param id 编号
     */
    void deleteProcessDetailType(Long id);

    /**
    * 批量删除生产工艺详细工艺
    * @param ids ids
    */
    void deleteBatchProcessDetailType(Set<Long> ids);

    /**
     * 获得生产工艺详细工艺
     *
     * @param id 编号
     * @return 生产工艺详细工艺
     */
    ProcessDetailTypeDO getProcessDetailType(Long id);

    /**
     * 获得生产工艺详细工艺列表
     *
     * @param ids 编号
     * @return 生产工艺详细工艺列表
     */
    List<ProcessDetailTypeDO> getProcessDetailTypeList(Collection<Long> ids);

    /**
     * 获得生产工艺详细工艺分页
     *
     * @param pageReqVO 分页查询
     * @return 生产工艺详细工艺分页
     */
    PageResult<ProcessDetailTypeDO> getProcessDetailTypePage(ProcessDetailTypePageReqVO pageReqVO);

    /**
     * 获得生产工艺详细工艺列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 生产工艺详细工艺列表
     */
    List<ProcessDetailTypeDO> getProcessDetailTypeList(ProcessDetailTypeExportReqVO exportReqVO);


    /**
    * 获得所有生产工艺详细工艺列表
    *
    * @return 生产工艺详细工艺列表
    */
    List<ProcessDetailTypeDO> getAllProcessDetailTypeList();

}
