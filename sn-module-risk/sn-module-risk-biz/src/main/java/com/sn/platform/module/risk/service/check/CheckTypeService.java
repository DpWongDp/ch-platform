package com.sn.platform.module.risk.service.check;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypePageReqVO;
import com.sn.platform.module.risk.controller.admin.check.vo.CheckTypeUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.check.CheckTypeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险-检查类型 Service 接口
 *
 * @author 广西文船
 */
public interface CheckTypeService {

    /**
     * 创建风险-检查类型
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCheckType(@Valid CheckTypeCreateReqVO createReqVO);

    /**
     * 更新风险-检查类型
     *
     * @param updateReqVO 更新信息
     */
    void updateCheckType(@Valid CheckTypeUpdateReqVO updateReqVO);

    /**
     * 删除风险-检查类型
     *
     * @param id 编号
     */
    void deleteCheckType(Long id);

    /**
     * 批量删除风险-检查类型
     *
     * @param ids 编号列表
     */
    void deleteBatchCheckType(Set<Long> ids);

    /**
     * 获得风险-检查类型
     *
     * @param id 编号
     * @return 风险-检查类型
     */
    CheckTypeDO getCheckType(Long id);

    /**
     * 获得风险-检查类型列表
     *
     * @param ids 编号
     * @return 风险-检查类型列表
     */
    List<CheckTypeDO> getCheckTypeList(Collection<Long> ids);

    /**
     * 获得风险-检查类型分页
     *
     * @param pageReqVO 分页查询
     * @return 风险-检查类型分页
     */
    PageResult<CheckTypeDO> getCheckTypePage(CheckTypePageReqVO pageReqVO);

    /**
     * 获得风险-检查类型列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险-检查类型列表
     */
    List<CheckTypeDO> getCheckTypeList(CheckTypeExportReqVO exportReqVO);

}
