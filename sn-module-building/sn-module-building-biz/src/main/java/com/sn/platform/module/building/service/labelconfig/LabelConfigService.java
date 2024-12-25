package com.sn.platform.module.building.service.labelconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.labelconfig.vo.LabelConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.labelconfig.LabelConfigDO;
import jakarta.validation.Valid;

/**
 * 资产标签管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface LabelConfigService {

    /**
     * 创建资产标签管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createLabelConfig(@Valid LabelConfigSaveReqVO createReqVO);

    /**
     * 更新资产标签管理
     *
     * @param updateReqVO 更新信息
     */
    void updateLabelConfig(@Valid LabelConfigSaveReqVO updateReqVO);

    /**
     * 删除资产标签管理
     *
     * @param id 编号
     */
    void deleteLabelConfig(Long id);

    /**
     * 获得资产标签管理
     *
     * @param id 编号
     * @return 资产标签管理
     */
    LabelConfigDO getLabelConfig(Long id);

    /**
     * 获得资产标签管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产标签管理分页
     */
    PageResult<LabelConfigDO> getLabelConfigPage(LabelConfigPageReqVO pageReqVO);

}