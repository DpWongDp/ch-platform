package com.sn.platform.module.energy.service.unitprice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceCreateReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceExportReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPricePageReqVO;
import com.sn.platform.module.energy.controller.admin.unitprice.vo.UnitPriceUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.unitprice.UnitPriceDO;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 能源单价配置 Service 接口
 *
 * @author 广西文船
 */
public interface UnitPriceService {

    /**
     * 创建能源单价配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createUnitPrice(@Valid UnitPriceCreateReqVO createReqVO);

    /**
     * 更新能源单价配置
     *
     * @param updateReqVO 更新信息
     */
    void updateUnitPrice(@Valid UnitPriceUpdateReqVO updateReqVO);

    /**
     * 删除能源单价配置
     *
     * @param id 编号
     */
    void deleteUnitPrice(Long id);

    /**
    * 批量删除能源单价配置
    * @param ids ids
    */
    void deleteBatchUnitPrice(Set<Long> ids);

    /**
     * 获得能源单价配置
     *
     * @param id 编号
     * @return 能源单价配置
     */
    UnitPriceDO getUnitPrice(Long id);

    /**
     * 获得能源单价配置列表
     *
     * @param ids 编号
     * @return 能源单价配置列表
     */
    List<UnitPriceDO> getUnitPriceList(Collection<Long> ids);

    /**
     * 获得能源单价配置分页
     *
     * @param pageReqVO 分页查询
     * @return 能源单价配置分页
     */
    PageResult<UnitPriceDO> getUnitPricePage(UnitPricePageReqVO pageReqVO);

    /**
     * 获得能源单价配置列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 能源单价配置列表
     */
    List<UnitPriceDO> getUnitPriceList(UnitPriceExportReqVO exportReqVO);


    /**
    * 获得所有能源单价配置列表
    *
    * @return 能源单价配置列表
    */
    List<UnitPriceDO> getAllUnitPriceList();
    
    /**
     * 获取 baseMapper
     */
    BaseMapperX<UnitPriceDO> getBaseMapper();
    
    /**
     * 获取当前生效的单价信息
     * @param localDateTime 时间
     * @param energyType 能源类型 1:电,2:水,3:气
     * @return 生效的数据
     */
    UnitPriceDO getEffectUnitPrice(LocalDateTime localDateTime, Integer energyType);
    
    /**
     * 获取当前所有生效的单价信息
     * @param energyType 能源类型 1:电,2:水,3:气
     * @return 生效的数据
     */
    List<UnitPriceDO> getEffectUnitPriceByType(Integer energyType);
    
    
    /**
     * 获取所有生效的峰谷平电单价信息
     * @return 生效的数据
     */
    List<UnitPriceDO> getElectricEffectUnitPrice();
    
    /**
     * 获取所有生效的峰电单价信息
     * @return 生效的数据
     */
    List<UnitPriceDO> getElectricPeakEffectUnitPrice();
    
    /**
     * 获取所有生效的谷电单价信息
     * @return 生效的数据
     */
    List<UnitPriceDO> getElectricValleyEffectUnitPrice();
    
        /**
     * 获取所有生效的平电单价信息
     * @return 生效的数据
     */
    List<UnitPriceDO> getElectricFlatEffectUnitPrice();

}
