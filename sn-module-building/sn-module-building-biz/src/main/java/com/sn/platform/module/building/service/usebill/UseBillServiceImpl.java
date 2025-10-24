package com.sn.platform.module.building.service.usebill;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillApproveReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillPageReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeconfig.StoreConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.dataobject.usebill.UseBillDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeconfig.StoreConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.dal.mysql.usebill.UseBillMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.building.service.account.AccountService;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.USE_BILL_NOT_EXISTS;

/**
 * 资产领用退库管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
@Slf4j
public class UseBillServiceImpl implements UseBillService {

    @Resource
    private UseBillMapper useBillMapper;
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
    @Resource
    private AccountService accountService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createUseBill(UseBillSaveReqVO createReqVO) {
        //生成一张领用/退库单，更改当前资产的状态
        //1、新增领用/退库单
        UseBillDO useBill = BeanUtils.toBean(createReqVO, UseBillDO.class);
        String userNumber;
        String typeDescribe;
        if (DictTypeConstants.LY_STATUS.equals(createReqVO.getType())){
            //领用工单
            userNumber = redisUtil.getCode(PropertyEnum.LY.getAttr());
            typeDescribe = PropertyEnum.LY.getDescribe();
            //工单状态设置为待审核
            useBill.setStatus(DictTypeConstants.ORDER_PENDING_STATUS);
        } else if (DictTypeConstants.TK_STATUS.equals(createReqVO.getType())) {
            //退库工单
            userNumber = redisUtil.getCode(PropertyEnum.TK.getAttr());
            typeDescribe = PropertyEnum.TK.getDescribe();
        } else {
            userNumber = null;
            typeDescribe = null;
        }
        useBill.setUseNumber(userNumber);
        useBill.setNumbers(createReqVO.getAccountDOList().size());
        useBillMapper.insert(useBill);

        //2、新增中间表信息并修改资产信息
        List<AccountDO> accountList = createReqVO.getAccountDOList();
        if (CollUtil.isNotEmpty(accountList)){
            accountList.forEach(account -> {
                //2.1 新增中间表信息(未审核通过的领用轨迹不展示,资产默认未退库)
                StoreResourceDO storeResourceDO = StoreResourceDO.builder()
                        .useNumber(userNumber)
                        .propertyId(account.getId())
                        .type(typeDescribe)
                        .isDisplay(DictTypeConstants.IS_NO_DISPLAYED)
                        .locationId(account.getSpaceId())
                        .locationName(account.getSpaceName())
                        .spaceId(account.getNewSpaceId())
                        .spaceName(account.getNewSpaceName()).build();
                if (ObjectUtil.isNotNull(account.getRfidId())){
                    //查询rfid信息
                    RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(account.getRfidId());
                    if (ObjectUtil.isNotNull(rfidConfigDO)){
                        storeResourceDO.setRfidCode(rfidConfigDO.getRfidCode());
                    }
                }
                if (DictTypeConstants.LY_STATUS.equals(createReqVO.getType())){
                    //领用:中间表设置为未退库
                    storeResourceDO.setReturnType(0);
                }
                storeResourceMapper.insert(storeResourceDO);

                //2.2 更新资产信息
                if (PropertyEnum.LY.getValue().equals(createReqVO.getType())){
                    //2.2.1 领用
                    //2.2.1.1 资产当前流程状态更新为【领用(待审批)】
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_USE_PENDING);
                }else if (PropertyEnum.TK.getValue().equals(createReqVO.getType())){
                    //2.2.2 退库
                    //2.2.2.1 资产使用状态更新为【闲置中】 资产是否入库修改为【是】
                    account.setStatus(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                    account.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_YES_STATUS);

                    //2.2.2.2 资产仓库更新，位置更新为仓库所在位置
                    //获取仓库对象
                    //仓库更新
                    account.setStorehouseId(account.getNewSpaceId());
                    account.setStorehouseName(account.getNewSpaceName());
                    StoreConfigDO storeConfigDO = storeConfigMapper.selectById(account.getNewSpaceId());
                    if (ObjectUtil.isNotEmpty(storeConfigDO)){
                        //位置更新为仓库所在位置
                        account.setSpaceId(storeConfigDO.getLocationId());
                        account.setSpaceName(storeConfigDO.getLocationName());
                        storeResourceDO.setLocationId(storeConfigDO.getLocationId());
                        storeResourceDO.setLocationName(storeConfigDO.getLocationName());
                    }

                    //2.2.2.3 领用轨迹 【是否退库】字段更新为是
                    StoreResourceDO lyResource = storeResourceMapper.selectOne(
                            StoreResourceDO::getUseNumber, createReqVO.getLinkCode(),
                            StoreResourceDO::getPropertyId, account.getId()
                    );
                    lyResource.setReturnType(1);
                    storeResourceMapper.updateById(lyResource);

                    //2.2.2.4 退库轨迹 【是否展示】字段更新为是
                    StoreResourceDO tkResource = storeResourceMapper.selectOne(
                            StoreResourceDO::getUseNumber, userNumber,
                            StoreResourceDO::getPropertyId, account.getId()
                    );
                    tkResource.setIsDisplay(DictTypeConstants.IS_YES_DISPLAYED);
                    storeResourceMapper.updateById(tkResource);
                }
                accountMapper.updateById(account);

                //2.3 若为退库，需在中间表中更新领用-资产的【是否退库】类型字段为是
                if (DictTypeConstants.TK_STATUS.equals(createReqVO.getType())){
                    //退库
                    StoreResourceDO lyResource = storeResourceMapper.selectOne(
                            StoreResourceDO::getUseNumber, createReqVO.getLinkCode(),
                            StoreResourceDO::getPropertyId, account.getId()
                    );
                    lyResource.setReturnType(1);
                    storeResourceMapper.updateById(lyResource);
                }
            });
        }
        // 返回
        return useBill.getId();
    }

    @Override
    public void updateUseBill(UseBillSaveReqVO updateReqVO) {
        // 校验存在
        validateUseBillExists(updateReqVO.getId());
        // 更新
        UseBillDO updateObj = BeanUtils.toBean(updateReqVO, UseBillDO.class);
        useBillMapper.updateById(updateObj);
    }

    @Override
    public void deleteUseBill(Long id) {
        // 校验存在
        validateUseBillExists(id);
        // 删除
        useBillMapper.deleteById(id);
    }

    private void validateUseBillExists(Long id) {
        if (useBillMapper.selectById(id) == null) {
            throw exception(USE_BILL_NOT_EXISTS);
        }
    }

    @Override
    public UseBillDO getUseBill(Long id) {
        UseBillDO useBillDO = useBillMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(useBillDO) && StringUtils.isNotEmpty(useBillDO.getUseNumber())) {
            useBillDO.setAccountDOList(accountMapper.selectListByStoreId(useBillDO.getUseNumber()));
        }
        return useBillDO;
    }

    @Override
    public PageResult<UseBillDO> getUseBillPage(UseBillPageReqVO pageReqVO) {
        PageResult<UseBillDO> useBillDOPageResult = useBillMapper.selectPage(pageReqVO);
        if (ObjectUtil.isNotEmpty(useBillDOPageResult) && ObjectUtil.isNotEmpty(useBillDOPageResult.getList())) {
            if (ObjectUtil.isNotEmpty(pageReqVO.getStatus())
                    && DictTypeConstants.ORDER_APPROVE_STATUS.equals(pageReqVO.getStatus())) {
                useBillDOPageResult.getList().forEach(
                        e -> e.setAccountDOList(accountMapper.selectListByStoreId(e.getUseNumber()))
                );
            } else {
                useBillDOPageResult.getList().forEach(
                        e -> e.setAccountDOList(accountMapper.selectListByTriggerStoreId(e.getUseNumber()))
                );
            }
        }
        return useBillDOPageResult;
    }

    @Override
    public List<UseBillDO> getUseBillList(UseBillPageReqVO pageReqVO) {
        List<UseBillDO> useBillDOS = useBillMapper.selectListByReqVO(pageReqVO);
        if (ObjectUtil.isNotEmpty(useBillDOS) && !useBillDOS.isEmpty()) {
            useBillDOS.forEach(e -> {
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                if (user.isSuccess() && ObjectUtil.isNotEmpty(user.getData())) {
                    e.setCreatorName(user.getData().getNickname());
                }
                if (e.getStatus() != null) {
                    CommonResult<DictDataRespDTO> dictData = dictDataApi.getDictData("use_bill_order_status", e.getStatus().toString());
                    if (dictData.isSuccess() && ObjectUtil.isNotEmpty(dictData)) {
                        e.setStatusName(dictData.getData().getLabel());
                    }
                }
            });
        }
        return useBillDOS;
    }

    @Override
    public Boolean handleProcessOrder(UseBillApproveReqVO useBillSaveReqVO) {
        //如果是同意，则改变资产的轨迹和存入轨迹表。如果不同意，则不改变

        //1、获取领用工单信息(包括对应的资产list)
        UseBillDO useBillDO = this.getUseBill(useBillSaveReqVO.getId());
        if (ObjectUtil.isNull(useBillDO)) {
            //领用工单信息为null
            throw exception(USE_BILL_NOT_EXISTS);
        }

        //2、更新工单信息
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        String userName = SecurityFrameworkUtils.getLoginUserNickname();
        useBillDO.setStatus(useBillSaveReqVO.getStatus());
        useBillDO.setApproverId(userId);
        useBillDO.setApproverName(userName);
        useBillDO.setApproveTime(LocalDateTimeUtil.now());
        useBillDO.setResults(useBillSaveReqVO.getResults());
        useBillMapper.updateById(useBillDO);

        //3、更新资产当前流程状态
        List<AccountDO> accountList = useBillDO.getAccountDOList();
        if (CollUtil.isNotEmpty(accountList)) {
            accountList.forEach(account -> {
                if (DictTypeConstants.ORDER_APPROVE_STATUS.equals(useBillSaveReqVO.getStatus())) {
                    //3.1.1 审批通过-当前流程修改为【领用(领用中)】
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_USE_PROCEEDING);
                    //3.1.2 审批通过更新资产轨迹(领用)-展示
                    StoreResourceDO storeResourceDO = storeResourceMapper.selectOne(
                            StoreResourceDO::getUseNumber, useBillSaveReqVO.getUseNumber(),
                            StoreResourceDO::getPropertyId,account.getId()
                    );
                    storeResourceDO.setIsDisplay(DictTypeConstants.IS_YES_DISPLAYED);
                    storeResourceMapper.updateById(storeResourceDO);
                }else if (DictTypeConstants.ORDER_REJECT_STATUS.equals(useBillSaveReqVO.getStatus())) {
                    //3.2 审批驳回-当前流程修改为【-】
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                }
                accountMapper.updateById(account);
            });
        }
        return true;
    }

    @Override
    public List<AccountDO> getAccountList(String orderCode) {
        List<AccountDO> resultList = new ArrayList<>();
        //查出当前领用工单的未退库资产
        List<StoreResourceDO> storeResourceList = storeResourceMapper.selectList(
                StoreResourceDO::getUseNumber, orderCode,
                StoreResourceDO::getReturnType, 0
        );
        //只有状态为【在用中】且当前流程为空的资产才可以退库
        if (CollUtil.isNotEmpty(storeResourceList)) {
            resultList = storeResourceList.stream()
                    .map(storeResourceDO -> accountService.getAccountById(storeResourceDO.getPropertyId()))
                    .filter(
                            accountDO -> Objects.nonNull(accountDO) && DictTypeConstants.PROPERTY_USE_INSTALL_STATUS.equals(accountDO.getStatus())
                                    && DictTypeConstants.CURRENT_PROCESS_STATUS_NULL.equals(accountDO.getExecuteStatus())
                    )
                    .toList();
        }
        return resultList;
    }
}