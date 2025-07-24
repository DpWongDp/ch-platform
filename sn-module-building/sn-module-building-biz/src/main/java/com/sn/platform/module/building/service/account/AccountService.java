package com.sn.platform.module.building.service.account;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountExcelRespVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountPageReqVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountRespVO;
import com.sn.platform.module.building.controller.admin.account.vo.AccountSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;

/**
 * 资产台账管理 Service 接口
 *
 * @author 顺德农商行
 */
public interface AccountService {

    /**
     * 创建资产台账管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAccount(@Valid AccountSaveReqVO createReqVO);
    /**
     * 创建资产台账管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAccountData(AccountSaveReqVO createReqVO);

    /**
     * 更新资产台账管理
     *
     * @param updateReqVO 更新信息
     */
    void updateAccount(@Valid AccountSaveReqVO updateReqVO);

    /**
     * 删除资产台账管理
     *
     * @param id 编号
     */
    void deleteAccount(Long id);
    /**
     * 批量删除设备历史数据关联
     * @param ids ids
     */
    void deleteBatchAccount(Set<Long> ids);
    /**
     * 获得资产台账管理
     *
     * @param id 编号
     * @return 资产台账管理
     */
    AccountDO getAccount(Long id);

    /**
     * 获得资产台账管理分页
     *
     * @param pageReqVO 分页查询
     * @return 资产台账管理分页
     */
    PageResult<AccountDO> getAccountPage(AccountPageReqVO pageReqVO);
    /**
     * 获得资产台账轨迹详情
     *
     * @param id 资产台账id
     * @return 获得资产台账轨迹详情
     */
    List<StoreResourceDO> getAccountInfo(@RequestParam("id") Long id);
    /**
     * 获得资产台账管理列表
     *
     * @param pageReqVO 分页查询
     * @return 资产台账管理列表
     */
    List<AccountExcelRespVO> getAccountList(AccountPageReqVO pageReqVO);
    /**
     * 获得资产台账管理列表-摄像头列表
     * @return 资产台账管理列表
     */
    List<DeviceRespDTO> getDeviceInfo(@RequestParam("id") Long id);

    /**
     * 根据id获取信息
     * @param id
     * @return
     */
    AccountDO getAccountById(Long id);

    /**
     * 生成标签图片
     * @param id
     */
    void createQRCodeById(Long id,Integer type);
    /**
     * 批量新增
     * */
    Boolean insertBatch(List<AccountSaveReqVO> devices);

    /**
     * 获取所有资产列表
     * @param pageReqVO 请求参数
     * @return 资产列表
     */
    List<AccountRespVO> getAllAccounts(@Valid AccountPageReqVO pageReqVO);

    /**
     * 获取 baseMapper
     */
    BaseMapperX<AccountDO> getBaseMapperX();

    /**
     * 获得资产台账管理
     *
     * @param id 编号
     * @return 资产台账管理
     */
    AccountRespVO getAccountRespVO(Long id);

    /**
     * 获得资产台账管理
     *
     * @param propertyCode 资产编号
     * @return 资产详情
     */
    AccountDO getAccountByPropertyCode(String propertyCode);
}