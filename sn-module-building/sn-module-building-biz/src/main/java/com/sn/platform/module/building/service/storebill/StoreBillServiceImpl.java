package com.sn.platform.module.building.service.storebill;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.building.controller.admin.storebill.vo.StoreBillPageReqVO;
import com.sn.platform.module.building.controller.admin.storebill.vo.StoreBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storebill.StoreBillDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.dataobject.usebill.UseBillDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.storebill.StoreBillMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.dal.mysql.usebill.UseBillMapper;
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
import static com.sn.platform.module.building.enums.ErrorCodeConstants.STORE_BILL_NOT_EXISTS;

/**
 * 资产入库出库管理 Service 实现类
 *
 * @author 顺德农商行
 */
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStoreBill(StoreBillSaveReqVO createReqVO) {
        //工单编号生成
        // 插入
        StoreBillDO storeBill = BeanUtils.toBean(createReqVO, StoreBillDO.class);
        //生成一张入库单，更改当前资产的状态
        if (DictTypeConstants.RK_STATUS==storeBill.getType().intValue()){
            String attr = PropertyEnum.RK.getAttr();
            storeBill.setStoreNumber(redisUtil.getCode(attr));
        }else{
            String attr = PropertyEnum.CK.getAttr();
            storeBill.setStoreNumber(redisUtil.getCode(attr));
        }
        if (ObjectUtil.isNotEmpty(createReqVO.getUseBillId())){
            UseBillDO useBillDO = useBillMapper.selectById(createReqVO.getUseBillId());
            if (ObjectUtil.isNotEmpty(useBillDO)){
                storeBill.setUseBillCode(useBillDO.getUseNumber());
            }
        }
        storeBillMapper.insert(storeBill);
        //将工单编号和资产列表信息存入到中间表
        if (DictTypeConstants.RK_STATUS==storeBill.getType().intValue()){
            List<StoreResourceDO> accountDOList = createReqVO.getAccountDOList();
            if (ObjectUtil.isNotEmpty(accountDOList)&& !accountDOList.isEmpty()){
                //更改资产状态
                accountDOList.forEach(e->{
                    e.setUseNumber(storeBill.getStoreNumber());
                    e.setPropertyId(e.getId());
                    if (e.getRfidId()!=null){
                        RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(e.getRfidId());
                        if (ObjectUtil.isNotEmpty(rfidConfigDO)){
                            e.setRfidCode(rfidConfigDO.getRfidCode());
                        }
                    }
                    e.setId(null);
                    AccountDO accountDO = new AccountDO();
                    if (PropertyEnum.RK.getValue().equals(storeBill.getType().toString())){
                        accountDO.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_YES_STATUS);
                        accountDO.setStatus(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                        accountDO.setSpaceId(storeBill.getStorageStoreId());
                        accountDO.setSpaceName(storeBill.getStorageStoreName());
                        e.setType(PropertyEnum.RK.getDescribe());
                        e.setSpaceName(storeBill.getStorageStoreName());
                    }
                    //插入数据
                    storeResourceMapper.insert(e);
                    LambdaQueryWrapper<AccountDO> lqw= Wrappers.lambdaQuery();
                    lqw.eq(true,AccountDO::getId,e.getPropertyId());
                    accountMapper.update(accountDO,lqw);

                });
            }
        }else{
            //TODO:出库逻辑待补充
            if (ObjectUtil.isNotEmpty(createReqVO.getUseBillId())){
                UseBillDO useBillDO = useBillMapper.selectById(createReqVO.getUseBillId());
                if (ObjectUtil.isNotEmpty(useBillDO)){
                    //根据领用编号查中间表
                    LambdaQueryWrapper<StoreResourceDO> lqw=Wrappers.lambdaQuery();
                    lqw.eq(true,StoreResourceDO::getUseNumber,useBillDO.getUseNumber());
                    List<StoreResourceDO> list=storeResourceMapper.selectList(lqw);
                    //更新领用单状态为已领用
                    useBillDO.setStatus(3);
                    useBillMapper.updateById(useBillDO);
                    //存在中间表信息（新增领用单时插入的）
                    if (ObjectUtil.isNotEmpty(list)&&list.size()>0){
                        list.stream().forEach(e->{
                            e.setIsDisplay(1L);
                            storeResourceMapper.updateById(e);
                            //更新资产信息
                            AccountDO accountDO=new AccountDO();
                            accountDO.setSpaceId(e.getSpaceId());
                            accountDO.setSpaceName(e.getSpaceName());
                            //入库-否
                            accountDO.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_NO_STATUS);
                            //在用中
                            accountDO.setStatus(DictTypeConstants.PROPERTY_USE_INSTALL_STATUS);
                            //不在流程中
                            accountDO.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                            LambdaQueryWrapper<AccountDO> wrapper=Wrappers.lambdaQuery();
                            wrapper.eq(true,AccountDO::getId,e.getPropertyId());
                            accountMapper.update(accountDO,wrapper);
                            //插入数据
                            //新增中间表信息(出库)
                            StoreResourceDO resourceDO1 = BeanUtils.toBean(e, StoreResourceDO.class);
                            resourceDO1.setId(null);
                            resourceDO1.setType(PropertyEnum.CK.getValue().toString());
                            resourceDO1.setUseNumber(storeBill.getStoreNumber());
                            resourceDO1.setIsDisplay(0L);
                            storeResourceMapper.insert(resourceDO1);
                        });
                    }
                }
            }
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
        if (ObjectUtil.isNotEmpty(storeBillDOS)&&storeBillDOS.size()>0){
            //转换
            storeBillDOS.stream().forEach(e->{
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