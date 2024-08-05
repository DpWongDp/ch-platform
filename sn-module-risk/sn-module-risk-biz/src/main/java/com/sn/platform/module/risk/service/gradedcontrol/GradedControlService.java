package com.sn.platform.module.risk.service.gradedcontrol;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlCreateReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlExportReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlPageReqVO;
import com.sn.platform.module.risk.controller.admin.gradedcontrol.vo.GradedControlUpdateReqVO;
import com.sn.platform.module.risk.controller.admin.reportrisk.vo.ReportRiskPageReqVO;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.RiskInfoRespVO;
import com.sn.platform.module.risk.dal.dataobject.gradedcontrol.GradedControlDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 风险分级管控 Service 接口
 *
 * @author 广西文船
 */
public interface GradedControlService {

    /**
     * 创建风险分级管控
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGradedControl(@Valid GradedControlCreateReqVO createReqVO);

    /**
     * 更新风险分级管控
     *
     * @param updateReqVO 更新信息
     */
    void updateGradedControl(@Valid GradedControlUpdateReqVO updateReqVO);

    /**
     * 删除风险分级管控
     *
     * @param id 编号
     */
    void deleteGradedControl(Long id);

    /**
    * 批量删除风险分级管控
    * @param ids ids
    */
    void deleteBatchGradedControl(Set<Long> ids);

    /**
     * 获得风险分级管控
     *
     * @param id 编号
     * @return 风险分级管控
     */
    GradedControlDO getGradedControl(Long id);

    /**
     * 获得风险分级管控列表
     *
     * @param ids 编号
     * @return 风险分级管控列表
     */
    List<GradedControlDO> getGradedControlList(Collection<Long> ids);

    /**
     * 获得风险分级管控分页
     *
     * @param pageReqVO 分页查询
     * @return 风险分级管控分页
     */
    PageResult<GradedControlDO> getGradedControlPage(GradedControlPageReqVO pageReqVO);

    /**
     * 获得风险分级管控列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 风险分级管控列表
     */
    List<GradedControlDO> getGradedControlList(GradedControlExportReqVO exportReqVO);


    /**
    * 获得所有风险分级管控列表
    *
    * @return 风险分级管控列表
    */
    List<GradedControlDO> getAllGradedControlList();

    /**
     * 根据报告id获取风险清单列表(不分页)
     * @param pageVO 查询条件
     * @return 风险清单列表
     */
    List<RiskInfoRespVO> getInfoByExportId(ReportRiskPageReqVO pageVO);
}
