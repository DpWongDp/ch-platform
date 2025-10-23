package com.sn.platform.module.building.service.rcategoryconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigRealTimeRespVO;
import com.sn.platform.module.building.controller.admin.rcategoryconfig.vo.RcategoryConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Set;

/**
 * 资产品类管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface RcategoryConfigService {

    /**
     * 创建资产品类管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRcategoryConfig(@Valid RcategoryConfigSaveReqVO createReqVO);

    /**
     * 更新资产品类管理
     *
     * @param updateReqVO 更新信息
     */
    void updateRcategoryConfig(@Valid RcategoryConfigSaveReqVO updateReqVO);
    /**
     * 更新资产品类管理启停状态
     *
     * @param updateReqVO 更新信息
     */
    void updateRcategoryConfigStatus(@Valid RcategoryConfigSaveReqVO updateReqVO);

    /**
     * 删除资产品类管理
     *
     * @param id 编号
     */
    void deleteRcategoryConfig(Long id);

    /**
     * 获得资产品类管理
     *
     * @param id 编号
     * @return 资产品类管理
     */
    RcategoryConfigDO getRcategoryConfig(Long id);


    /**
     * 获得资产品类管理
     *
     * @param idList 编号无序集合
     * @return 资产品类管理
     */
    List<RcategoryConfigDO> getRcategoryConfigBatch(List<Long> idList);

    /**
     * 获得实时库存详情管理
     *
     * @param id 编号
     * @return 资产品类管理
     */
    RcategoryConfigRealTimeRespVO getRcategoryReadTimeConfig(Long id);
    /**
     * 获得所有资产品类管理列表
     *
     * @param pageReqVO 查询参数
     * @return 所有资产品类管理列表
     */
    List<RcategoryConfigDO> getAllRcategoryConfigList(RcategoryConfigPageReqVO pageReqVO);
    /**
     * 获得资产品类管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产品类管理分页
     */
    PageResult<RcategoryConfigDO> getRcategoryConfigPage(RcategoryConfigPageReqVO pageReqVO);

    /**
     * 获得实时库存管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产品类管理分页
     */
    PageResult<RcategoryConfigRealTimeRespVO> getRcategoryRealTimeConfigPage(RcategoryConfigPageReqVO pageReqVO);
    /**
     * 获得实时库存管理列表
     *
     * @param pageReqVO 分页查询
     * @return 资产品类管理列表
     */
    List<RcategoryConfigRealTimeRespVO> getRcategoryRealTimeConfigList(RcategoryConfigPageReqVO pageReqVO);
    /**
     * 获得资产品类管理列表
     *
     * @param pageReqVO 分页查询
     * @return 资产品类管理列表
     */
    List<RcategoryConfigDO> getRcategoryConfigList(RcategoryConfigPageReqVO pageReqVO);

    /**
     * 批量新增
     * */
    Boolean insertBatch(List<RcategoryConfigDO> devices);

    /**
     * 获得实时库存管理列表(没有折旧方案已经使用的资产品类)
     */
    List<RcategoryConfigDO> getAllRcategoryConfigWithDepreciationList(@Valid RcategoryConfigPageReqVO pageReqVO);

    List<RcategoryConfigDO> getAllRcategoryConfigNoRelatedList(RcategoryConfigPageReqVO pageReqVO);
}