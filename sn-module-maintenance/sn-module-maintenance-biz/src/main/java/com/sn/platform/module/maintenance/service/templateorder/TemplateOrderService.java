package com.sn.platform.module.maintenance.service.templateorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.*;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorder.TemplateOrderDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 工单记录管理 Service 接口
 *
 * @author 广西文船
 */
public interface TemplateOrderService {

    /**
     * 创建工单记录管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplateOrder(@Valid TemplateOrderCreateReqVO createReqVO);

    /**
     * 创建工单记录管理(流程专用)
     *
     * @param createReqVO 创建信息
     * @param dispatchStatus 是否自动派单（0：否，1：是）
     * @return 编号
     */
    TemplateOrderDO createTemplateOrder(@Valid TemplateOrderCreateReqVO createReqVO, Integer dispatchStatus,  Long planUserId);

    /**
     * 更新工单记录管理
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplateOrder(@Valid TemplateOrderUpdateReqVO updateReqVO);

    /**
     * 删除工单记录管理
     *
     * @param id 编号
     */
    void deleteTemplateOrder(Long id);

    /**
    * 批量删除工单记录管理
    * @param ids ids
    */
    void deleteBatchTemplateOrder(Set<Long> ids);

    /**
     * 获得工单记录管理
     *
     * @param id 编号
     * @return 工单记录管理
     */
    TemplateOrderRespVO getTemplateOrder(Long id);

    /**
     * 获得工单记录管理列表
     *
     * @param ids 编号
     * @return 工单记录管理列表
     */
    List<TemplateOrderDO> getTemplateOrderList(Collection<Long> ids);

    /**
     * 获得工单记录管理分页
     *
     * @param pageReqVO 分页查询
     * @return 工单记录管理分页
     */
    PageResult<TemplateOrderDO> getTemplateOrderPage(TemplateOrderPageReqVO pageReqVO);

    /**
     * 获得工单记录管理列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 工单记录管理列表
     */
    List<TemplateOrderDO> getTemplateOrderList(TemplateOrderExportReqVO exportReqVO);
    /**
     * 维保设备统计(树状图)
     *
     * @param type 查询条件 统计维度(week,month,year)
     * @return 工单记录管理列表
     */
    List<MaintenanceDeviceRespVO>  countDevice(String type);
    /**
     * 维保工单统计(根据工单状态)
     *
     * @return 工单记录管理列表
     */
    List<TemplateAnalysisRespVO> countFinishRate(String type);
    /**
     * 设备的处理情况(饼状图)
     *
     * @return 工单记录管理列表
     */
    List<TemplateAnalysisRespVO> countDeviceStatus(String type);
    /**
     * 创建工单记录管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createOrder(@Valid TemplateOrderCreateReqVO createReqVO);
    /**
     * 审核工单通过管理
     *
     * @param templateOrderHandlingReqVo 创建信息
     * @return 编号
     */
    Boolean approveMaintenance(TemplateOrderHandlingReqVo templateOrderHandlingReqVo);
    /**
     * 审核工单通过管理
     *
     * @param templateOrderHandlingReqVo 创建信息
     * @return 编号
     */
    Boolean rejectMaintenance(TemplateOrderHandlingReqVo templateOrderHandlingReqVo);
    /**
     * 处理工单通过管理
     *
     * @param handleReqVO 创建信息
     */
    void handlerMaintenance(TemplateOrderHandleReqVO handleReqVO);
    /**
     * 创建工单通过管理
     *
     * @param createReqVO 创建信息
     */
    void createMaintenance(TemplateOrderCreateReqVO createReqVO);
    /**
     * 转派工单管理
     *
     * @param id 工单id
     */
    void distributionMaintenance(Long id,Long userId,String procTaskId);

    Boolean createTemplateOrderByJob();
    /**
     *根据设备id获取到工单
     *
     */
    PageResult<TemplateOrderRespVO> findDeviceMaintenanceList(TemplateOrderDevicePageReqVO pageReqVO);

    /**
     * 导出数据
     */
    List<TemplateOrderDO> exportTemplateOrderExcel(@Valid TemplateOrderExportReqVO exportReqVO);

    List<TemplateOrderDO> getOrderListNeedRemind();
}
