package com.sn.platform.module.building.service.depreciationrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordPageReqVO;
import com.sn.platform.module.building.controller.admin.depreciationrecord.vo.DepreciationRecordSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.depreciationrecord.DepreciationRecordDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 资产折旧处置记录 Service 接口
 *
 * @author 超级管理员
 */
public interface DepreciationRecordService {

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

    /**
     * 审核资产折旧处置记录
     */
    Boolean approveDepreciationRecord(@Valid DepreciationRecordSaveReqVO createReqVO);

    /**
     * 通过资产处置记录编码获取资产列表
     * @param code 资产处置记录编码
     * @return 资产列表
     */
    List<AccountRespVO> getAccountsByRecordCode(String code);

    /**
     * 获得资产列表
     *
     * @param accounts 资产编号
     * @return 资产列表
     */
    List<AccountRespVO> getAccountList(String accounts);
}