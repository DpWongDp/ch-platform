package com.sn.platform.module.building.service.depreciationdetail;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.building.controller.admin.depreciationdetail.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationdetail.DepreciationDetailDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 资产折旧明细记录 Service 接口
 *
 * @author 超级管理员
 */
public interface DepreciationDetailService extends IService<DepreciationDetailDO> {

    /**
     * 创建资产折旧明细记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createDepreciationDetail(@Valid DepreciationDetailSaveReqVO createReqVO);

    /**
     * 更新资产折旧明细记录
     *
     * @param updateReqVO 更新信息
     */
    void updateDepreciationDetail(@Valid DepreciationDetailSaveReqVO updateReqVO);

    /**
     * 删除资产折旧明细记录
     *
     * @param id 编号
     */
    void deleteDepreciationDetail(String id);

    /**
     * 获得资产折旧明细记录
     *
     * @param id 编号
     * @return 资产折旧明细记录
     */
    DepreciationDetailDO getDepreciationDetail(String id);

    /**
    * 获得所有资产折旧明细记录列表
    *
    * @param pageReqVO 查询参数
    * @return 所有资产折旧明细记录列表
    */
    List<DepreciationDetailDO> getAllDepreciationDetailList(DepreciationDetailPageReqVO pageReqVO);

    /**
     * 获得资产折旧明细记录分页
     *
     * @param pageReqVO 分页查询
     * @return 资产折旧明细记录分页
     */
    PageResult<DepreciationDetailDO> getDepreciationDetailPage(DepreciationDetailPageReqVO pageReqVO);

}