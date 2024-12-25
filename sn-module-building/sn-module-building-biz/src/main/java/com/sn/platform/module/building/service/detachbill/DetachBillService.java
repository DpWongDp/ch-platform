package com.sn.platform.module.building.service.detachbill;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.detachbill.vo.DetachBillPageReqVO;
import com.sn.platform.module.building.controller.admin.detachbill.vo.DetachBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.detachbill.DetachBillDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产安装拆卸管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface DetachBillService {

    /**
     * 创建资产安装拆卸管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDetachBill(@Valid DetachBillSaveReqVO createReqVO);

    /**
     * 更新资产安装拆卸管理
     *
     * @param updateReqVO 更新信息
     */
    void updateDetachBill(@Valid DetachBillSaveReqVO updateReqVO);

    /**
     * 删除资产安装拆卸管理
     *
     * @param id 编号
     */
    void deleteDetachBill(Long id);

    /**
     * 获得资产安装拆卸管理
     *
     * @param id 编号
     * @return 资产安装拆卸管理
     */
    DetachBillDO getDetachBill(Long id);

    /**
     * 获得资产安装拆卸管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产安装拆卸管理分页
     */
    PageResult<DetachBillDO> getDetachBillPage(DetachBillPageReqVO pageReqVO);
    /**
     * 获得资产安装拆卸管理列表
     *
     * @param pageReqVO 分页查询
     * @return 资产安装拆卸管理分页
     */
    List<DetachBillDO> getDetachBillList(DetachBillPageReqVO pageReqVO);
}