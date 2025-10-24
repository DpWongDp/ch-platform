package com.sn.platform.module.building.service.purchase;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchasePageReqVO;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchaseRespVO;
import com.sn.platform.module.building.controller.admin.purchase.vo.PurchaseSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.purchase.PurchaseDO;
import com.sn.platform.module.building.dal.dataobject.rcategoryconfig.RcategoryConfigDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.purchase.PurchaseMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.building.service.rcategoryconfig.RcategoryConfigService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

/**
 * 采购 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class PurchaseServiceImpl extends ServiceImpl<PurchaseMapper, PurchaseDO> implements PurchaseService {

    @Resource
    private AccountService accountService;

    @Resource
    private AccountMapper accountMapper;

    @Resource
    private PurchaseMapper purchaseMapper;

    @Resource
    private RfidConfigMapper rfidConfigMapper;

    @Resource
    private StoreResourceMapper storeResourceMapper;

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private RcategoryConfigService rcategoryConfigService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPurchase(PurchaseSaveReqVO createReqVO) {
        //1、根据规则生成采购单编号
        PurchaseDO purchaseDO = BeanUtils.toBean(createReqVO, PurchaseDO.class);
        String attr = PropertyEnum.CG.getAttr();
        String purchaseName = redisUtil.getCode(attr);
        purchaseDO.setPurchaseNumber(purchaseName);
        //2、新增采购单
        purchaseMapper.insert(purchaseDO);
        //3、资产处理
        List<AccountDO> accountList = createReqVO.getAccountList();
        if (CollUtil.isNotEmpty(accountList)) {
            accountList.forEach(account -> {
                //3.1 资产当前状态更新为【采购(待审批)】
                account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_PURCHASE_PENDING);
                accountMapper.updateById(account);
                //3.2 新增采购单-资产关系到中间表
                StoreResourceDO storeResourceDO = StoreResourceDO.builder()
                        .useNumber(purchaseName)
                        .propertyId(account.getId())
                        .type(PropertyEnum.CG.getDescribe())
                        .isDisplay(DictTypeConstants.IS_NO_DISPLAYED)
                        .spaceId(account.getSpaceId())
                        .spaceName(account.getSpaceName()).build();
                storeResourceDO.setCreateTime(purchaseDO.getApplyTime());
                //判断是否需要查询rfidCode
                if (ObjectUtil.isNotNull(account.getRfidId())){
                    RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(account.getRfidId());
                    storeResourceDO.setRfidCode(rfidConfigDO.getRfidCode());
                }
                //新增采购单-资产关系到中间表
                storeResourceMapper.insert(storeResourceDO);
            });
        }
        // 返回
        return purchaseDO.getId();
    }

    @Override
    public void updatePurchase(PurchaseSaveReqVO updateReqVO) {
        // 校验存在
        validatePurchaseExists(updateReqVO.getId());
        // 更新
        PurchaseDO updateObj = BeanUtils.toBean(updateReqVO, PurchaseDO.class);
        purchaseMapper.updateById(updateObj);
    }

    @Override
    public void deletePurchase(Long id) {
        // 校验存在
        validatePurchaseExists(id);
        // 删除
        purchaseMapper.deleteById(id);
    }

    private PurchaseDO validatePurchaseExists(Long id) {
        var entity = purchaseMapper.selectById(id);
        if (entity == null) {
            throw exception(PURCHASE_NOT_EXISTS);
        }
        return entity;
    }

    @Override
    public PurchaseRespVO getPurchase(Long id) {
        //查询采购单
        PurchaseDO purchaseDO = purchaseMapper.selectById(id);
        PurchaseRespVO respVO = BeanUtils.toBean(purchaseDO, PurchaseRespVO.class);
        List<AccountDO> accountList = accountMapper.selectListByStoreId(purchaseDO.getPurchaseNumber());
        respVO.setAccountList(accountList);
        return respVO;
    }

    @Override
    public PageResult<PurchaseDO> getPurchasePage(PurchasePageReqVO pageReqVO) {
        return purchaseMapper.selectPage(pageReqVO);
    }

    @Override
    public List<PurchaseRespVO> getAllPurchaseList(PurchasePageReqVO pageReqVO) {
        List<PurchaseRespVO> resultList = new ArrayList<>();
        List<PurchaseDO> purchaseList = purchaseMapper.selectAllList(pageReqVO);
        if (CollUtil.isNotEmpty(purchaseList)) {
            purchaseList.forEach(purchase -> {
                //采购单对象转换
                PurchaseRespVO respVO = BeanUtils.toBean(purchase, PurchaseRespVO.class);
                //查询资产列表信息
                List<AccountDO> accountList = accountMapper.selectListByStoreId(purchase.getPurchaseNumber());
                respVO.setAccountList(accountList);
            });
        }
        return resultList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approve(PurchaseSaveReqVO reqVO) {
        //校验审批人
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (ObjectUtil.isNull(userId) || !userId.equals(reqVO.getApproverId())){
            //非当前审核人
            throw exception(TASK__NOT_NULL);
        }
        //1、处理审核
        PurchaseDO purchaseDO = BeanUtils.toBean(reqVO, PurchaseDO.class);
        purchaseMapper.updateById(purchaseDO);
        //2、资产信息更新
        List<AccountDO> accountList = reqVO.getAccountList();
        if (CollUtil.isNotEmpty(accountList)) {
            accountList.forEach(account -> {
                if (DictTypeConstants.ORDER_APPROVE_STATUS.equals(reqVO.getStatus())){
                    //审批通过
                    //资产状态更新为【已登记】
                    account.setStatus(DictTypeConstants.PROPERTY_USE_LEAVE_STATUS);
                    //3、采购中间表(轨迹)更新-展示
                    StoreResourceDO storeResourceDO = StoreResourceDO.builder().isDisplay(DictTypeConstants.IS_YES_DISPLAYED).build();
                    storeResourceMapper.update(storeResourceDO, new LambdaUpdateWrapper<StoreResourceDO>()
                            .eq(StoreResourceDO::getPropertyId, account.getId())
                            .eq(StoreResourceDO::getUseNumber, purchaseDO.getPurchaseNumber()));
                }
                //当前流程状态更新为【无状态】
                account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                accountMapper.updateById(account);
            });
        }
    }

    @Override
    public List<AccountDO> getAccountListByPurchase(PurchaseDO purchaseDO) {
        List<AccountDO> resultList = new ArrayList<>();
        //查询中间表信息
        List<StoreResourceDO> storeResourceDOList = storeResourceMapper
                .selectList(StoreResourceDO::getUseNumber, purchaseDO.getPurchaseNumber());
        if (CollUtil.isNotEmpty(storeResourceDOList)) {
            //查询资产信息
            storeResourceDOList.forEach(storeResourceDO -> {
                AccountDO account = accountService.getAccountById(storeResourceDO.getPropertyId());
                if (ObjectUtil.isNull(account)){
                    //资产已经被删除了
                    account = accountMapper.selectAccountDODeleted(storeResourceDO.getPropertyId());
                    if (ObjectUtil.isNotNull(account) && ObjectUtil.isNotNull(account.getPropertyTypeId())) {
                        RcategoryConfigDO rcategoryConfig = rcategoryConfigService.getRcategoryConfig(account.getPropertyTypeId());
                        account.setRcategoryConfigDO(rcategoryConfig);
                    }
                }
                resultList.add(account);
            });
        }
        return resultList;
    }
}