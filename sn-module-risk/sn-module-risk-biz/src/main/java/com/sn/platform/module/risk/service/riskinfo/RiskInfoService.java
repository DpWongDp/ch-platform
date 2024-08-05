package com.sn.platform.module.risk.service.riskinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.risk.controller.admin.riskinfo.vo.*;
import com.sn.platform.module.risk.dal.dataobject.riskinfo.RiskInfoDO;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Set;

/**
 * 安全风险管理-风险清单 Service 接口
 *
 * @author 广西文船
 */
public interface RiskInfoService {

    /**
     * 创建安全风险管理-风险清单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInfo(@Valid RiskInfoCreateReqVO createReqVO);

    /**
     * 创建安全风险清单绑定评估(业务员)
     * @param createReqVO
     * @return
     */
    Long createBindAssessTask(@Valid RiskInfoCreateReqVO createReqVO);

    /**
     * 创建安全风险清单绑定评估(安全员)
     * @param createReqVO
     * @return
     */
    Long createBindReportTask(@Valid RiskInfoCreateReqVO createReqVO);


    /**
     * 更新安全风险管理-风险清单
     *
     * @param updateReqVO 更新信息
     */
    void updateInfo(@Valid RiskInfoUpdateReqVO updateReqVO);

    /**
     * 删除安全风险管理-风险清单
     *
     * @param id 编号
     * @param version 版本
     */
    void deleteInfo(Long id, Integer version);

    /**
    * 批量删除安全风险管理-风险清单
    * @param ids ids
    */
    void deleteBatchInfo(Set<Long> ids);

    /**
     * 获得安全风险管理-风险清单
     *
     * @param id 编号
     * @param version 版本号
     * @return 安全风险管理-风险清单
     */
    RiskInfoDO getInfo(Long id, Integer version);

    /**
     * 获得安全风险管理-风险清单分页
     *
     * @param pageReqVO 分页查询
     * @return 安全风险管理-风险清单分页
     */
    PageResult<RiskInfoDO> getInfoPage(RiskInfoPageReqVO pageReqVO);

    /**
     * 获得已发布报告的风险清单分页
     * @param pageReqVO 分页查询
     * @return 安全风险管理-风险清单分页
     */
    PageResult<RiskInfoDO> getReportInfoPage(RiskInfoPageReqVO pageReqVO);

    /**
     * 获得安全风险管理-风险清单列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 安全风险管理-风险清单列表
     */
    List<RiskInfoDO> getInfoList(RiskInfoExportReqVO exportReqVO);

    /**
     * 获得安全风险范围列表
     * @return 范围列表
     */
    List<RiskInfoRespVO> getAllRangeInfo();

    /**
     * 报表-风险统计数
     * @param rangeType 范围类型
     * @return 结果
     */
    RiskInfoCountVO getRiskInfoCount(Integer rangeType);

    /**
     * 报表-风险等级统计数
     * @param rangeType 范围类型
     * @return 结果
     */
    RiskLevelCountVO getRiskLevelCount(Integer rangeType);

    /**
     * 报表-风险范围统计数
     * @param rangeType 范围类型
     * @return 结果
     */
    List<RiskRangeCountVO> getRiskRangeCount(Integer rangeType);

    /**
     * 更新基础数据
     * TODO 生产刷新后需要将该方法删除，后续无效
     */
    void refreshInitData();
}
