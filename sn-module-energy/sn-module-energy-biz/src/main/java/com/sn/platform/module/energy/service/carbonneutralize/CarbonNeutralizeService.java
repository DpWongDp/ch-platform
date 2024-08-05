package com.sn.platform.module.energy.service.carbonneutralize;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.energy.controller.admin.carbonletout.vo.*;
import com.sn.platform.module.energy.controller.admin.carbonneutralize.vo.*;
import com.sn.platform.module.energy.controller.admin.carbonneutralizeelectricity.vo.CarbonReduceQuantityCountVO;
import com.sn.platform.module.energy.dal.dataobject.carbonneutralize.CarbonNeutralizeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 碳中和 Service 接口
 *
 * @author 超级管理员
 */
public interface CarbonNeutralizeService {

    /**
     * 创建碳中和
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCarbonNeutralize(@Valid CarbonNeutralizeCreateReqVO createReqVO);

    /**
     * 更新碳中和
     *
     * @param updateReqVO 更新信息
     */
    void updateCarbonNeutralize(@Valid CarbonNeutralizeUpdateReqVO updateReqVO);

    /**
     * 删除碳中和
     *
     * @param id 编号
     */
    void deleteCarbonNeutralize(Long id);

    /**
    * 批量删除碳中和
    * @param ids ids
    */
    void deleteBatchCarbonNeutralize(Set<Long> ids);

    /**
     * 获得碳中和
     *
     * @param id 编号
     * @return 碳中和
     */
    CarbonNeutralizeDO getCarbonNeutralize(Long id);

    /**
     * 获得碳中和列表
     *
     * @param ids 编号
     * @return 碳中和列表
     */
    List<CarbonNeutralizeDO> getCarbonNeutralizeList(Collection<Long> ids);

    /**
     * 获得碳中和分页
     *
     * @param pageReqVO 分页查询
     * @return 碳中和分页
     */
    PageResult<CarbonNeutralizeDO> getCarbonNeutralizePage(CarbonNeutralizePageReqVO pageReqVO);

    /**
     * 获得碳中和列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 碳中和列表
     */
    List<CarbonNeutralizeDO> getCarbonNeutralizeList(CarbonNeutralizeExportReqVO exportReqVO);


    /**
    * 获得所有碳中和列表
    *
    * @return 碳中和列表
    */
    List<CarbonNeutralizeDO> getAllCarbonNeutralizeList();

    /**
     * 报表-碳中和实现路径
     * 时间维度 本年
     * @return 结果
     */
    List<CountDeviceTypeCompareVO> countCarbonPath();

    /**
     * 报表-碳账户
     * 时间维度 本年
     * @return 结果
     */
    CarbonAccountVO countCarbonAccount();

    /**
     * 报表-碳资产
     * 时间维度 本年
     * @return 结果
     */
    CarbonAssetsVO countCarbonAssets();

    /**
     * 报表-碳交易趋势
     * @param buyType 买卖类型(1购入 2售出)
     * @return 结果
     */
    CarbonTendencyCountVO countCarbonTendency(Integer buyType);

    /**
     * 报表-碳管理
     * 时间维度 本年
     * @return 结果
     */
    CarbonManageCountVO countCarbonManage();

    /**
     * 报表-本月碳折标煤、等效树统计
     * 时间维度 本月
     * @return 结果
     */
    CarbonMonthOutReduceVO countCarbonMonthOutReduce();

    /**
     * 报表-碳排放量
     * 时间维度 本月
     * @return 结果
     */
    CarbonLetOutQuantityCountVO countCarbonLetOutQuantity();

    /**
     * 报表-碳减排量
     * 时间维度 本月
     * @return 结果
     */
    CarbonReduceQuantityCountVO countReduceQuantity();

    /**
     * 报表-碳减排分布
     * @param vo 时间维度 本月 本年
     * @return 结果
     */
    CarbonLetOutDistributeVO countReduceDistribute(CarbonLetOutCountVO vo);

    /**
     * 报表-碳减排趋势
     * @param reqVo 时间维度 本月 本年
     * @return 结果
     */
    CarbonReduceTendencyCountVO countReduceTendency(CarbonReduceTendencyReqVO reqVo);

    /**
     * 报表-碳排放趋势
     * @param vo 时间维度 本月 本年
     * @return 结果
     */
    CarbonReduceTendencyCountVO countLetOutTendency(CarbonLetOutCountVO vo);
}
