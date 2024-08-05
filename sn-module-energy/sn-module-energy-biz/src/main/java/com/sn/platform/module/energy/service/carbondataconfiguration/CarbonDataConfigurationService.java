package com.sn.platform.module.energy.service.carbondataconfiguration;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationCreateReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationExportReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationPageReqVO;
import com.sn.platform.module.energy.controller.admin.carbondataconfiguration.vo.CarbonDataConfigurationUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.carbondataconfiguration.CarbonDataConfigurationDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳数据配置关联 Service 接口
 *
 * @author 广西文船
 */
public interface CarbonDataConfigurationService {

    /**
     * 创建碳数据配置关联
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonDataConfiguration(@Valid CarbonDataConfigurationCreateReqVO createReqVO);

    /**
     * 更新碳数据配置关联
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonDataConfiguration(@Valid CarbonDataConfigurationUpdateReqVO updateReqVO);

    /**
     * 删除碳数据配置关联
     *
     * @param id 编号
     */
    void deleteCarbonDataConfiguration(Long id);

    /**
    * 批量删除碳数据配置关联
    * @param ids ids
    */
    void deleteBatchCarbonDataConfiguration(Set<Long> ids);

    /**
     * 获得碳数据配置关联
     *
     * @param id 编号
     * @return 碳数据配置关联
     */
    CarbonDataConfigurationDO getCarbonDataConfiguration(Long id);

    /**
     * 获得碳数据配置关联列表
     *
     * @param ids 编号
     * @return 碳数据配置关联列表
     */
    List<CarbonDataConfigurationDO> getCarbonDataConfigurationList(Collection<Long> ids);

    /**
     * 获得碳数据配置关联分页
     *
     * @param pageReqVO 分页查询
     * @return 碳数据配置关联分页
     */
    PageResult<CarbonDataConfigurationDO> getCarbonDataConfigurationPage(CarbonDataConfigurationPageReqVO pageReqVO);

    /**
     * 获得碳数据配置关联列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳数据配置关联列表
     */
    List<CarbonDataConfigurationDO> getCarbonDataConfigurationList(CarbonDataConfigurationExportReqVO exportReqVO);


    /**
    * 获得所有碳数据配置关联列表
    *
    * @return 碳数据配置关联列表
    */
    List<CarbonDataConfigurationDO> getAllCarbonDataConfigurationList();

}
