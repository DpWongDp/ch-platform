package com.sn.platform.module.building.service.detachbill;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.building.controller.admin.detachbill.vo.DetachBillPageReqVO;
import com.sn.platform.module.building.controller.admin.detachbill.vo.DetachBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.detachbill.DetachBillDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.detachbill.DetachBillMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeconfig.StoreConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.DETACH_BILL_NOT_EXISTS;

/**
 * 资产安装拆卸管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
public class DetachBillServiceImpl implements DetachBillService {

    @Resource
    private DetachBillMapper detachBillMapper;
    @Resource
    private StoreResourceMapper storeResourceMapper;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private RfidConfigMapper rfidConfigMapper;
    @Resource
    private StoreConfigMapper storeConfigMapper;
    @Resource
    private DictDataApi dictDataApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDetachBill(DetachBillSaveReqVO createReqVO) {
        //1、新增安装/拆卸单
        DetachBillDO detachBill = BeanUtils.toBean(createReqVO, DetachBillDO.class);
        if (DictTypeConstants.AZ_STATUS.equals(detachBill.getType())) {
            String attr = PropertyEnum.AZ.getAttr();
            detachBill.setInstallNumber(redisUtil.getCode(attr));
        } else if (DictTypeConstants.CX_STATUS.equals(detachBill.getType())) {
            String attr = PropertyEnum.CX.getAttr();
            detachBill.setInstallNumber(redisUtil.getCode(attr));
        }
        detachBill.setNumbers(createReqVO.getAccountDOList().size());
        detachBillMapper.insert(detachBill);

        List<AccountDO> accountList = createReqVO.getAccountDOList();
        if (CollUtil.isNotEmpty(accountList)) {
            accountList.forEach(accountDO -> {
                //2、新增中间表信息 资产轨迹展示
                //3、更新资产信息 位置更新 资产状态更新 是否在仓库中更新
                StoreResourceDO storeResourceDO = StoreResourceDO.builder()
                        .useNumber(detachBill.getInstallNumber())
                        .propertyId(accountDO.getId())
                        .locationId(accountDO.getSpaceId())
                        .locationName(accountDO.getSpaceName())
                        .spaceId(accountDO.getNewSpaceId())
                        .spaceName(accountDO.getNewSpaceName())
                        .isDisplay(DictTypeConstants.IS_YES_DISPLAYED)
                        .remarks(accountDO.getRemarks()).build();
                if (ObjectUtil.isNotNull(accountDO.getRfidId())){
                    RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(accountDO.getRfidId());
                    if (ObjectUtil.isNotEmpty(rfidConfigDO)) {
                        storeResourceDO.setRfidCode(rfidConfigDO.getRfidCode());
                    }
                }
                if (PropertyEnum.AZ.getValue().equals(createReqVO.getType())){
                    //安装
                    storeResourceDO.setType(PropertyEnum.AZ.getDescribe());
                    //位置更新
                    accountDO.setNewSpaceId(accountDO.getNewSpaceId());
                    accountDO.setNewSpaceName(accountDO.getNewSpaceName());
                    //仓库信息置空
                    accountDO.setStorehouseId(null);
                    accountDO.setStorehouseName(null);
                    //资产状态更新为[在用中] 是否入库更新为[否]
                    accountDO.setStatus(DictTypeConstants.PROPERTY_USE_INSTALL_STATUS);
                    accountDO.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_NO_STATUS);
                }else if (PropertyEnum.CX.getValue().equals(createReqVO.getType())){
                    //拆卸
                    storeResourceDO.setType(PropertyEnum.CX.getDescribe());
                    //获取仓库对象
                    //仓库信息更新
                    accountDO.setStorehouseId(accountDO.getNewSpaceId());
                    accountDO.setStorehouseName(accountDO.getNewSpaceName());
                    StoreConfigDO storeConfigDO = storeConfigMapper.selectById(accountDO.getNewSpaceId());
                    if (ObjectUtil.isNotEmpty(storeConfigDO)) {
                        //位置信息更新为仓库位置
                        accountDO.setSpaceId(storeConfigDO.getLocationId());
                        accountDO.setSpaceName(storeConfigDO.getLocationName());
                        storeResourceDO.setLocationId(storeConfigDO.getLocationId());
                        storeResourceDO.setLocationName(storeConfigDO.getLocationName());
                    }
                    //资产状态更新为[闲置中] 是否入库更新为[是]
                    accountDO.setStatus(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                    accountDO.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_YES_STATUS);
                }
                storeResourceMapper.insert(storeResourceDO);
                accountMapper.updateById(accountDO);
            });
        }
        // 返回
        return detachBill.getId();
    }

    @Override
    public void updateDetachBill(DetachBillSaveReqVO updateReqVO) {
        // 校验存在
        validateDetachBillExists(updateReqVO.getId());
        // 更新
        DetachBillDO updateObj = BeanUtils.toBean(updateReqVO, DetachBillDO.class);
        detachBillMapper.updateById(updateObj);
    }

    @Override
    public void deleteDetachBill(Long id) {
        // 校验存在
        validateDetachBillExists(id);
        // 删除
        detachBillMapper.deleteById(id);
    }

    private void validateDetachBillExists(Long id) {
        if (detachBillMapper.selectById(id) == null) {
            throw exception(DETACH_BILL_NOT_EXISTS);
        }
    }

    @Override
    public DetachBillDO getDetachBill(Long id) {
        DetachBillDO detachBillDO = detachBillMapper.selectById(id);
        if (StringUtils.isNotEmpty(detachBillDO.getInstallNumber())) {
            detachBillDO.setAccountDOList(accountMapper.selectListByStoreId(detachBillDO.getInstallNumber()));
        }
        return detachBillDO;
    }

    @Override
    public PageResult<DetachBillDO> getDetachBillPage(DetachBillPageReqVO pageReqVO) {
        return detachBillMapper.selectPage(pageReqVO);
    }

    @Override
    public List<DetachBillDO> getDetachBillList(DetachBillPageReqVO pageReqVO) {
        List<DetachBillDO> detachBillDOS = detachBillMapper.selectListByReqVO(pageReqVO);
        if (CollUtil.isNotEmpty(detachBillDOS)) {
            //转换
            detachBillDOS.forEach(e -> {
                if (DictTypeConstants.AZ_STATUS.equals(pageReqVO.getType())) {
                    CommonResult<DictDataRespDTO> propertyStoreBillType = dictDataApi
                            .getDictData(DictTypeConstants.PROPERTY_INSTALL_BILL_TYPE, e.getInstallType().toString());
                    if (propertyStoreBillType.isSuccess()) {
                        e.setInstallTypeName(propertyStoreBillType.getData().getLabel());
                    }
                } else {
                    CommonResult<DictDataRespDTO> propertyStoreBillType = dictDataApi
                            .getDictData(DictTypeConstants.PROPERTY_DISASSEMBLE_BILL_TYPE, e.getInstallType().toString());
                    if (propertyStoreBillType.isSuccess()) {
                        e.setInstallTypeName(propertyStoreBillType.getData().getLabel());
                    }
                }
                if (StringUtils.isNotEmpty(e.getCreator())) {
                    CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                    if (user.isSuccess() && ObjectUtil.isNotEmpty(user.getData())) {
                        e.setCreatorName(user.getData().getNickname());
                    }
                }
            });
        }
        return detachBillDOS;
    }

}