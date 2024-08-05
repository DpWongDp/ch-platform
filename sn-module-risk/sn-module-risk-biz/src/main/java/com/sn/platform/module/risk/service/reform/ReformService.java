package com.sn.platform.module.risk.service.reform;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformCreateReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformExportReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformPageReqVO;
import com.sn.platform.module.risk.controller.admin.reform.vo.ReformUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.reform.ReformDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险-隐患整改 Service 接口
 *
 * @author 广西文船
 */
public interface ReformService {

    /**
     * 创建风险-隐患整改
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createReform(@Valid ReformCreateReqVO createReqVO);

    /**
     * 更新风险-隐患整改
     *
     * @param updateReqVO 更新信息
     */
    void updateReform(@Valid ReformUpdateReqVO updateReqVO);

    /**
     * 删除风险-隐患整改
     *
     * @param id 编号
     */
    void deleteReform(Long id);

    /**
     * 批量删除风险-隐患整改
     *
     * @param ids 编号
     */
    void deleteBatchReform(Set<Long> ids);

    /**
     * 获得风险-隐患整改
     *
     * @param id 编号
     * @return 风险-隐患整改
     */
    ReformDO getReform(Long id);

    /**
     * 获得风险-隐患整改列表
     *
     * @param ids 编号
     * @return 风险-隐患整改列表
     */
    List<ReformDO> getReformList(Collection<Long> ids);

    /**
     * 获得风险-隐患整改分页
     *
     * @param pageReqVO 分页查询
     * @return 风险-隐患整改分页
     */
    PageResult<ReformDO> getReformPage(ReformPageReqVO pageReqVO);

    /**
     * 获得风险-隐患整改列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险-隐患整改列表
     */
    List<ReformDO> getReformList(ReformExportReqVO exportReqVO);

}
