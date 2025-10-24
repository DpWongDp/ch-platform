package com.sn.platform.module.building.service.storebill;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.building.controller.admin.storebill.vo.StoreBillPageReqVO;
import com.sn.platform.module.building.controller.admin.storebill.vo.StoreBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.accountlend.AccountLendDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storebill.StoreBillDO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.dataobject.usebill.UseBillDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.accountlend.AccountLendMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.storebill.StoreBillMapper;
import com.sn.platform.module.building.dal.mysql.storeconfig.StoreConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.dal.mysql.usebill.UseBillMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.enums.storebill.DeliveryTypeEnums;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.STORE_BILL_NOT_EXISTS;

/**
 * 资产入库出库管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Slf4j
@Service
@Validated
public class StoreBillServiceImpl implements StoreBillService {

    @Resource
    private StoreBillMapper storeBillMapper;
    @Resource
    private StoreResourceMapper storeResourceMapper;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private RfidConfigMapper rfidConfigMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private UseBillMapper useBillMapper;
    @Resource
    private AccountLendMapper accountLendMapper;
    @Resource
    private StoreConfigMapper storeConfigMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStoreBill(StoreBillSaveReqVO createReqVO) {
        //1、新增入库/出库单
        //1.1 工单编号生成
        StoreBillDO storeBill = BeanUtils.toBean(createReqVO, StoreBillDO.class);
        String code;
        if (DictTypeConstants.RK_STATUS.equals(storeBill.getType())){
            code = redisUtil.getCode(PropertyEnum.RK.getAttr());
        }else if (DictTypeConstants.CK_STATUS.equals(storeBill.getType())){
            code = redisUtil.getCode(PropertyEnum.CK.getAttr());
        } else {
            code = null;
        }
        storeBill.setStoreNumber(code);
        //工单处理
        //1.2 获取关联工单code
        //1.3 更新关联工单状态
        if (ObjectUtil.isNotNull(createReqVO.getUseBillId())){
            if (DeliveryTypeEnums.COLLECTION_OUTBOUND.getCode().equals(createReqVO.getStorageType())){
                //领用出库
                UseBillDO useBillDO = useBillMapper.selectById(createReqVO.getUseBillId());
                if (ObjectUtil.isNotEmpty(useBillDO)){
                    //领用：领用单状态->[已领用]
                    useBillDO.setStatus(DictTypeConstants.ORDER_FINISHED_STATUS);
                    useBillMapper.updateById(useBillDO);
                    //设置关联工单code
                    storeBill.setUseBillCode(useBillDO.getUseNumber());
                }
            }else if (DeliveryTypeEnums.LEND_OUTBOUND.getCode().equals(createReqVO.getStorageType())){
                //借调出库
                AccountLendDO accountLendDO = accountLendMapper.selectById(createReqVO.getUseBillId());
                if (ObjectUtil.isNotNull(accountLendDO)){
                    //借调：借调单状态->[已借调]
                    accountLendDO.setStatus(DictTypeConstants.ORDER_FINISHED_STATUS);
                    accountLendMapper.updateById(accountLendDO);
                    //设置关联工单code
                    storeBill.setUseBillCode(accountLendDO.getCode());
                }
            }
        }
        storeBillMapper.insert(storeBill);

        //2、资产处理
        List<AccountDO> accountList = createReqVO.getAccountDOList();
        //查询当前入库的仓库信息
        StoreConfigDO storeConfigDO = Optional.ofNullable(createReqVO.getStorageStoreId())
                .map(id -> {
                    StoreConfigDO configDO = storeConfigMapper.selectById(id);
                    return Optional.ofNullable(configDO)
                            .orElseThrow(() -> {
                                log.warn("[createStoreBill]-当前所选仓库不存在！入库信息为:[{}]", JSONUtil.toJsonStr(createReqVO));
                                return exception("当前所选仓库不存在，请重新选择！");
                            });
                })
                .orElse(null);
        if (CollUtil.isNotEmpty(accountList)){
            accountList.forEach(account -> {
                if (DictTypeConstants.RK_STATUS.equals(storeBill.getType())){
                    //2.1 入库-登记入库
                    //2.1.1 中间表新增(入库)-展示
                    StoreResourceDO storeResourceDO = StoreResourceDO.builder()
                            .useNumber(code)
                            .propertyId(account.getId())
                            .type(PropertyEnum.RK.getDescribe())
                            .spaceId(createReqVO.getStorageStoreId())
                            .spaceName(createReqVO.getStorageStoreName())
                            .isDisplay(DictTypeConstants.IS_YES_DISPLAYED).build();
                    if (ObjectUtil.isNotNull(account.getRfidId())){
                        RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(account.getRfidId());
                        if (ObjectUtil.isNotEmpty(rfidConfigDO)){
                            storeResourceDO.setRfidCode(rfidConfigDO.getRfidCode());
                        }
                    }
                    if (ObjectUtil.isNotNull(storeConfigDO)) {
                        //位置信息更新为仓库位置
                        storeResourceDO.setLocationId(storeConfigDO.getLocationId());
                        storeResourceDO.setLocationName(storeConfigDO.getLocationName());
                    }
                    storeResourceMapper.insert(storeResourceDO);
                    //2.1.2 资产更新：位置更新、是否入库->[是]、使用状态->[闲置中]
                    //仓库信息,资产入库时，需要更新仓库字段并把仓库所在位置更新为资产的位置信息
                    account.setStorehouseId(createReqVO.getStorageStoreId());
                    account.setStorehouseName(createReqVO.getStorageStoreName());
                    Optional.ofNullable(storeConfigDO)
                            .ifPresent(storeConfig -> {
                                account.setSpaceId(storeConfig.getLocationId());
                                account.setSpaceName(storeConfig.getLocationName());
                            });
                    account.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_YES_STATUS);
                    account.setStatus(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                    accountMapper.updateById(account);
                }else if (DictTypeConstants.CK_STATUS.equals(storeBill.getType())){
                    //2.2 出库-领用出库和借调出库
                    //2.2.1 中间表新增(出库)-展示
                    StoreResourceDO storeResourceDO = StoreResourceDO.builder()
                            .useNumber(code)
                            .propertyId(account.getId())
                            .type(PropertyEnum.CK.getDescribe())
                            .locationId(account.getSpaceId())
                            .locationName(account.getSpaceName())
                            .spaceId(account.getNewSpaceId())
                            .spaceName(account.getNewSpaceName())
                            .isDisplay(DictTypeConstants.IS_YES_DISPLAYED).build();
                    if (ObjectUtil.isNotNull(account.getRfidId())){
                        RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(account.getRfidId());
                        if (ObjectUtil.isNotEmpty(rfidConfigDO)){
                            storeResourceDO.setRfidCode(rfidConfigDO.getRfidCode());
                        }
                    }
                    storeResourceMapper.insert(storeResourceDO);
                    //2.2.2 资产更新：仓库信息置空、位置更新、是否入库->[否]、使用状态->[在用中]、当前流程->[-]
                    account.setStorehouseId(null);
                    account.setStorehouseName(null);
                    //account.setSpaceId(account.getNewSpaceId());
                    //account.setSpaceName(account.getNewSpaceName());
                    account.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_NO_STATUS);
                    account.setStatus(DictTypeConstants.PROPERTY_USE_INSTALL_STATUS);
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                    accountMapper.updateById(account);
                }
            });
        }
        // 返回
        return storeBill.getId();
    }

    @Override
    public void updateStoreBill(StoreBillSaveReqVO updateReqVO) {
        // 校验存在
        validateStoreBillExists(updateReqVO.getId());
        // 更新
        StoreBillDO updateObj = BeanUtils.toBean(updateReqVO, StoreBillDO.class);
        storeBillMapper.updateById(updateObj);
    }

    @Override
    public void deleteStoreBill(Long id) {
        // 校验存在
        validateStoreBillExists(id);
        // 删除
        storeBillMapper.deleteById(id);
    }

    private void validateStoreBillExists(Long id) {
        if (storeBillMapper.selectById(id) == null) {
            throw exception(STORE_BILL_NOT_EXISTS);
        }
    }

    @Override
    public StoreBillDO getStoreBill(Long id) {
        StoreBillDO storeBillDO = storeBillMapper.selectById(id);
        //查出工单所涉及到的资产信息
        if (StringUtils.isNotEmpty(storeBillDO.getStoreNumber())){
            storeBillDO.setAccountDOList( accountMapper.selectListByStoreId(storeBillDO.getStoreNumber()));
        }
        return storeBillDO;
    }

    @Override
    public PageResult<StoreBillDO> getStoreBillPage(StoreBillPageReqVO pageReqVO) {
        return storeBillMapper.selectPage(pageReqVO);
    }
    @Override
    public List<StoreBillDO> getStoreBillList(StoreBillPageReqVO pageReqVO) {
        List<StoreBillDO> storeBillDOS = storeBillMapper.selectListByReqVO(pageReqVO);
        if (ObjectUtil.isNotEmpty(storeBillDOS)&& !storeBillDOS.isEmpty()){
            //转换
            storeBillDOS.forEach(e->{
                if (pageReqVO.getType()==1){
                    CommonResult<DictDataRespDTO> propertyStoreBillType = dictDataApi.getDictData(DictTypeConstants.PROPERTY_STORE_BILL_TYPE, e.getStorageType().toString());
                    if (propertyStoreBillType.isSuccess()&&ObjectUtil.isNotEmpty(propertyStoreBillType.getData())){
                        e.setStorageTypeName(propertyStoreBillType.getData().getLabel());
                    }
                }else{
                    CommonResult<DictDataRespDTO> propertyStoreBillType = dictDataApi.getDictData(DictTypeConstants.PROPERTY_OUTBOUND_BILL_TYPE, e.getStorageType().toString());
                    if (propertyStoreBillType.isSuccess()&&ObjectUtil.isNotEmpty(propertyStoreBillType.getData())){
                        e.setStorageTypeName(propertyStoreBillType.getData().getLabel());
                    }
                }
                if (StringUtils.isNotEmpty(e.getCreator())){
                    CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                    if (user.isSuccess()){
                        e.setCreatorName(user.getData().getNickname());
                    }
                }
            });
        }
        return storeBillDOS;
    }
}