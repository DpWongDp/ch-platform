package com.sn.platform.module.building.service.depreciationrecord;

import java.util.*;
import jakarta.validation.*;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.*;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.pojo.PageParam;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 资产折旧处置记录 Service 接口
 *
 * @author 超级管理员
 */
public interface DepreciationRecordService extends IService<DepreciationRecordDO> {

    /**
     * 创建资产折旧处置记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    String createDepreciationRecord(@Valid DepreciationRecordSaveReqVO createReqVO);

    /**
     * 更新资产折旧处置记录
     *
     * @param updateReqVO 更新信息
     */
    void updateDepreciationRecord(@Valid DepreciationRecordSaveReqVO updateReqVO);

    /**
     * 删除资产折旧处置记录
     *
     * @param id 编号
     */
    void deleteDepreciationRecord(String id);

    /**
     * 获得资产折旧处置记录
     *
     * @param id 编号
     * @return 资产折旧处置记录
     */
    DepreciationRecordDO getDepreciationRecord(String id);

    /**
    * 获得所有资产折旧处置记录列表
    *
    * @param pageReqVO 查询参数
    * @return 所有资产折旧处置记录列表
    */
    List<DepreciationRecordDO> getAllDepreciationRecordList(DepreciationRecordPageReqVO pageReqVO);

    /**
     * 获得资产折旧处置记录分页
     *
     * @param pageReqVO 分页查询
     * @return 资产折旧处置记录分页
     */
    PageResult<DepreciationRecordDO> getDepreciationRecordPage(DepreciationRecordPageReqVO pageReqVO);

}