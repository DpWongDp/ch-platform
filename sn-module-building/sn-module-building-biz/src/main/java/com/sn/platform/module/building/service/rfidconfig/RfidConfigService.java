package com.sn.platform.module.building.service.rfidconfig;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigPageReqVO;
import com.sn.platform.module.building.controller.admin.rfidconfig.vo.RfidConfigSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * RFID信息管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface RfidConfigService {

    /**
     * 创建RFID信息管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createRfidConfig(@Valid RfidConfigSaveReqVO createReqVO);

    /**
     * 更新RFID信息管理
     *
     * @param updateReqVO 更新信息
     */
    void updateRfidConfig(@Valid RfidConfigSaveReqVO updateReqVO);

    /**
     * 删除RFID信息管理
     *
     * @param id 编号
     */
    void deleteRfidConfig(Long id);

    /**
     * 获得RFID信息管理
     *
     * @param id 编号
     * @return RFID信息管理
     */
    RfidConfigDO getRfidConfig(Long id);

    /**
     * 获得RFID信息管理分页
     *
     * @param pageReqVO 分页查询
     * @return RFID信息管理分页
     */
    PageResult<RfidConfigDO> getRfidConfigPage(RfidConfigPageReqVO pageReqVO);

    /**
     * 批量新增
     * @param list
     * @return
     */
    Boolean insertBatch(List<RfidConfigDO> list);
    /**
     * 获得RFID信息管理列表
     *
     * @param rfidConfigDO 数据
     * @return RFID信息管理
     */
    List<RfidConfigDO> getRfidConfigList(RfidConfigDO rfidConfigDO);
}