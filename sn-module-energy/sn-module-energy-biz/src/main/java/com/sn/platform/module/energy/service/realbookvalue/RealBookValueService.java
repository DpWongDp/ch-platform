package com.sn.platform.module.energy.service.realbookvalue;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueCreateReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueExportReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValuePageReqVO;
import com.sn.platform.module.energy.controller.admin.realbookvalue.vo.RealBookValueUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.realbookvalue.RealBookValueDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 实际产值 Service 接口
 *
 * @author 超级管理员
 */
public interface RealBookValueService {

    /**
     * 创建实际产值
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRealBookValue(@Valid RealBookValueCreateReqVO createReqVO);

    /**
     * 更新实际产值
     *
     * @param updateReqVO 更新信息
     */
    void updateRealBookValue(@Valid RealBookValueUpdateReqVO updateReqVO);

    /**
     * 删除实际产值
     *
     * @param id 编号
     */
    void deleteRealBookValue(Long id);

    /**
    * 批量删除实际产值
    * @param ids ids
    */
    void deleteBatchRealBookValue(Set<Long> ids);

    /**
     * 获得实际产值
     *
     * @param id 编号
     * @return 实际产值
     */
    RealBookValueDO getRealBookValue(Long id);

    /**
     * 获得实际产值列表
     *
     * @param ids 编号
     * @return 实际产值列表
     */
    List<RealBookValueDO> getRealBookValueList(Collection<Long> ids);

    /**
     * 获得实际产值分页
     *
     * @param pageReqVO 分页查询
     * @return 实际产值分页
     */
    PageResult<RealBookValueDO> getRealBookValuePage(RealBookValuePageReqVO pageReqVO);

    /**
     * 获得实际产值列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 实际产值列表
     */
    List<RealBookValueDO> getRealBookValueList(RealBookValueExportReqVO exportReqVO);


    /**
    * 获得所有实际产值列表
    *
    * @return 实际产值列表
    */
    List<RealBookValueDO> getAllRealBookValueList();

}
