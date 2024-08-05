package com.sn.platform.module.energy.service.warningconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigCreateReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigExportReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigPageReqVO;
import com.sn.platform.module.energy.controller.admin.warningconfig.vo.WarningConfigUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.warningconfig.WarningConfigDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 用能预警配置 Service 接口
 *
 * @author 广西文船
 */
public interface WarningConfigService {

    /**
     * 创建用能预警配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWarningConfig(@Valid WarningConfigCreateReqVO createReqVO);

    /**
     * 更新用能预警配置
     *
     * @param updateReqVO 更新信息
     */
    void updateWarningConfig(@Valid WarningConfigUpdateReqVO updateReqVO);

    /**
     * 更新用能预警配置状态
     *
     * @param updateReqVO 更新信息
     */
    void updateWarningConfigByStatus(@Valid WarningConfigUpdateReqVO updateReqVO);
    /**
     * 删除用能预警配置
     *
     * @param id 编号
     */
    void deleteWarningConfig(Long id);

    /**
    * 批量删除用能预警配置
    * @param ids ids
    */
    void deleteBatchWarningConfig(Set<Long> ids);

    /**
     * 获得用能预警配置
     *
     * @param id 编号
     * @return 用能预警配置
     */
    WarningConfigDO getWarningConfig(Long id);

    /**
     * 获得用能预警配置列表
     *
     * @param ids 编号
     * @return 用能预警配置列表
     */
    List<WarningConfigDO> getWarningConfigList(Collection<Long> ids);

    /**
     * 获得用能预警配置分页
     *
     * @param pageReqVO 分页查询
     * @return 用能预警配置分页
     */
    PageResult<WarningConfigDO> getWarningConfigPage(WarningConfigPageReqVO pageReqVO);

    /**
     * 获得用能预警配置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 用能预警配置列表
     */
    List<WarningConfigDO> getWarningConfigList(WarningConfigExportReqVO exportReqVO);


    /**
    * 获得所有用能预警配置列表
    *
    * @return 用能预警配置列表
    */
    List<WarningConfigDO> getAllWarningConfigList();

}
