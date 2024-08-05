package com.sn.platform.module.assets.service.quantitytype;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeCreateReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeExportReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypePageReqVO;
import com.sn.platform.module.assets.controller.admin.quantitytype.vo.QuantityTypeUpdateReqVO;
import com.sn.platform.module.assets.dal.dataobject.quantitytype.QuantityTypeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 物量类型宏观 Service 接口
 *
 * @author ZhangHH
 */
public interface QuantityTypeService {

    /**
     * 创建物量类型宏观
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createQuantityType(@Valid QuantityTypeCreateReqVO createReqVO);

    /**
     * 更新物量类型宏观
     *
     * @param updateReqVO 更新信息
     */
    void updateQuantityType(@Valid QuantityTypeUpdateReqVO updateReqVO);

    /**
     * 删除物量类型宏观
     *
     * @param id 编号
     */
    void deleteQuantityType(Long id);

    /**
    * 批量删除物量类型宏观
    * @param ids ids
    */
    void deleteBatchQuantityType(Set<Long> ids);

    /**
     * 获得物量类型宏观
     *
     * @param id 编号
     * @return 物量类型宏观
     */
    QuantityTypeDO getQuantityType(Long id);

    /**
     * 获得物量类型宏观列表
     *
     * @param ids 编号
     * @return 物量类型宏观列表
     */
    List<QuantityTypeDO> getQuantityTypeList(Collection<Long> ids);

    /**
     * 获得物量类型宏观分页
     *
     * @param pageReqVO 分页查询
     * @return 物量类型宏观分页
     */
    PageResult<QuantityTypeDO> getQuantityTypePage(QuantityTypePageReqVO pageReqVO);

    /**
     * 获得物量类型宏观列表, 用于 Excel 导出
     *
     * @param exportReqVO 查询条件
     * @return 物量类型宏观列表
     */
    List<QuantityTypeDO> getQuantityTypeList(QuantityTypeExportReqVO exportReqVO);


    /**
    * 获得所有物量类型宏观列表
    *
    * @return 物量类型宏观列表
    */
    List<QuantityTypeDO> getAllQuantityTypeList();

}
