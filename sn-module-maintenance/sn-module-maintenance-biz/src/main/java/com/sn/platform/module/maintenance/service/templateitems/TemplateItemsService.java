package com.sn.platform.module.maintenance.service.templateitems;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsPageReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateitems.vo.TemplateItemsUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateitems.TemplateItemsDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 保养标准关联工具 Service 接口
 *
 * @author 广西文船
 */
public interface TemplateItemsService {

    /**
     * 创建保养标准关联工具
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplateItems(@Valid TemplateItemsCreateReqVO createReqVO);

    /**
     * 更新保养标准关联工具
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplateItems(@Valid TemplateItemsUpdateReqVO updateReqVO);

    /**
     * 删除保养标准关联工具
     *
     * @param id 编号
     */
    void deleteTemplateItems(Long id);

    /**
    * 批量删除保养标准关联工具
    * @param ids ids
    */
    void deleteBatchTemplateItems(Set<Long> ids);

    /**
     * 获得保养标准关联工具
     *
     * @param id 编号
     * @return 保养标准关联工具
     */
    TemplateItemsDO getTemplateItems(Long id);

    /**
     * 获得保养标准关联工具列表
     *
     * @param ids 编号
     * @return 保养标准关联工具列表
     */
    List<TemplateItemsDO> getTemplateItemsList(Collection<Long> ids);

    /**
     * 获得保养标准关联工具分页
     *
     * @param pageReqVO 分页查询
     * @return 保养标准关联工具分页
     */
    PageResult<TemplateItemsDO> getTemplateItemsPage(TemplateItemsPageReqVO pageReqVO);

    /**
     * 获得保养标准关联工具列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 保养标准关联工具列表
     */
    List<TemplateItemsDO> getTemplateItemsList(TemplateItemsExportReqVO exportReqVO);

}
