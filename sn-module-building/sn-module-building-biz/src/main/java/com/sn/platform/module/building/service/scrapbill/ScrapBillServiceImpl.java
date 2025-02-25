package com.sn.platform.module.building.service.scrapbill;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.ScrapBillPageReqVO;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.ScrapBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.scrapbill.ScrapBillDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.scrapbill.ScrapBillMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.enums.DictTypeConstants;
import com.sn.platform.module.building.enums.PropertyEnum;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.dict.dto.DictDataRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.SCRAP_BILL_NOT_EXISTS;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.TEMPLATE_ORDER_PROCESS_CREATE_FAILURE;

/**
 * 资产报废报丢转移管理 Service 实现类
 *
 * @author 顺德农商行
 */
@Service
@Validated
@Slf4j
public class ScrapBillServiceImpl implements ScrapBillService {

    @Resource
    private ScrapBillMapper scrapBillMapper;
    @Resource
    private StoreResourceMapper storeResourceMapper;
    @Resource
    private AccountMapper accountMapper;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private RfidConfigMapper rfidConfigMapper;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DictDataApi dictDataApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createScrapBill(ScrapBillSaveReqVO createReqVO) {
        ScrapBillDO scrapBill = BeanUtils.toBean(createReqVO, ScrapBillDO.class);
        //1、新增报废/报丢/转移单
        String userNumber;
        if (DictTypeConstants.BF_STATUS.equals(createReqVO.getType())){
            //报废
            userNumber = redisUtil.getCode(PropertyEnum.BF.getAttr());
        }else if (DictTypeConstants.BD_STATUS.equals(createReqVO.getType())){
            userNumber = redisUtil.getCode(PropertyEnum.BD.getAttr());
        }else if (DictTypeConstants.ZY_STATUS.equals(createReqVO.getType())){
            userNumber = redisUtil.getCode(PropertyEnum.ZY.getAttr());
        }else {
            //无效类型
            userNumber = null;
        }
        scrapBill.setUseNumber(userNumber);
        List<AccountDO> accountList = createReqVO.getAccountDOList();
        scrapBill.setNumbers(CollUtil.isEmpty(accountList) ? 0 : accountList.size());
        scrapBillMapper.insert(scrapBill);

        if (CollUtil.isNotEmpty(accountList)){
            accountList.forEach(account -> {
                //2、新增中间表(报废报丢则不展示)
                //3、更新当前资产的状态
                StoreResourceDO storeResource = StoreResourceDO.builder()
                        .useNumber(userNumber)
                        .propertyId(account.getId())
                        .remarks(account.getRemarks()).build();
                if (ObjectUtil.isNotNull(account.getRfidId())){
                    RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(account.getRfidId());
                    if (ObjectUtil.isNotEmpty(rfidConfigDO)) {
                        storeResource.setRfidCode(rfidConfigDO.getRfidCode());
                    }
                }
                if (DictTypeConstants.BF_STATUS.equals(createReqVO.getType())){
                    //报废
                    //资产轨迹不展示，区域位置无变化
                    //资产当前流程更新为【报废（待审批）】
                    storeResource.setType(PropertyEnum.BF.getDescribe());
                    storeResource.setIsDisplay(DictTypeConstants.IS_NO_DISPLAYED);
                    storeResource.setSpaceId(account.getSpaceId());
                    storeResource.setSpaceName(account.getSpaceName());
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_SCRAP_PENDING);
                }else if (DictTypeConstants.BD_STATUS.equals(createReqVO.getType())){
                    //报丢
                    //资产轨迹不展示，区域位置无变化
                    //资产当前流程更新为【报丢（待审批）】
                    storeResource.setType(PropertyEnum.BD.getDescribe());
                    storeResource.setIsDisplay(DictTypeConstants.IS_NO_DISPLAYED);
                    storeResource.setSpaceId(account.getSpaceId());
                    storeResource.setSpaceName(account.getSpaceName());
                    account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_LOSS_PENDING);
                }else if (DictTypeConstants.ZY_STATUS.equals(createReqVO.getType())){
                    //转移
                    //资产轨迹展示
                    //资产位置更新
                    storeResource.setType(PropertyEnum.ZY.getDescribe());
                    storeResource.setSpaceId(account.getNewSpaceId());
                    storeResource.setSpaceName(account.getNewSpaceName());
                    storeResource.setIsDisplay(DictTypeConstants.IS_YES_DISPLAYED);
                    account.setSpaceId(account.getNewSpaceId());
                    account.setSpaceName(account.getNewSpaceName());
                }
                storeResourceMapper.insert(storeResource);
                accountMapper.updateById(account);
            });
        }
        return scrapBill.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCurrencyScrapBill(ScrapBillSaveReqVO createReqVO) {
        //TODO: 待删！
        Long scrapBill = this.createScrapBill(createReqVO);
        if (createReqVO.getType() < 2) {
            //将数据关联到设备
            BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
            // 工作流派单人参数赋值
            Set<Long> longs = new HashSet<>();
            longs.add(1L);
            Map<String, Object> processVariables = new HashMap<>();
            processVariables.put(TaskVariableEnum.ASSIGNS.getKey(), longs);
            processInstanceCreateReqDTO.setBusinessKey(scrapBill.toString());
            processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.PROPERTY_SCRAP_AND_LOST_FLOW.getKey());
            CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(processInstanceCreateReqDTO);
            if (rpcResult.isError()) {
                //log.error("创建工作流失败: [{}]", rpcResult.getMsg());
                throw exception(TEMPLATE_ORDER_PROCESS_CREATE_FAILURE);
            }
            ScrapBillDO scrapBillDO = new ScrapBillDO();
            //修改下工作流的编号
            scrapBillDO.setInstanceId(rpcResult.getData());
            LambdaQueryWrapper<ScrapBillDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, ScrapBillDO::getId, scrapBill);
            scrapBillMapper.update(scrapBillDO, lqw);
        }
        return scrapBill;
    }

    @Override
    public void updateScrapBill(ScrapBillSaveReqVO updateReqVO) {
        // 校验存在
        validateScrapBillExists(updateReqVO.getId());
        // 更新
        ScrapBillDO updateObj = BeanUtils.toBean(updateReqVO, ScrapBillDO.class);
        scrapBillMapper.updateById(updateObj);
    }

    @Override
    public void deleteScrapBill(Long id) {
        // 校验存在
        validateScrapBillExists(id);
        // 删除
        scrapBillMapper.deleteById(id);
    }

    private void validateScrapBillExists(Long id) {
        if (scrapBillMapper.selectById(id) == null) {
            throw exception(SCRAP_BILL_NOT_EXISTS);
        }
    }

    @Override
    public ScrapBillDO getScrapBill(Long id) {
        ScrapBillDO scrapBillDO = scrapBillMapper.selectById(id);
        if (StringUtils.isNotEmpty(scrapBillDO.getUseNumber())) {
            scrapBillDO.setAccountDOList(accountMapper.selectListByStoreId(scrapBillDO.getUseNumber()));
        }
        return scrapBillDO;
    }

    @Override
    public PageResult<ScrapBillDO> getScrapBillPage(ScrapBillPageReqVO pageReqVO) {
        List<Integer> typeList = pageReqVO.getTypeList();
        if (CollUtil.isEmpty(typeList) && ObjectUtil.isNotNull(pageReqVO.getType())) {
            typeList.add(pageReqVO.getType());
        }
        pageReqVO.setTypeList(typeList);
        return scrapBillMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ScrapBillDO> getScrapBillList(ScrapBillPageReqVO pageReqVO) {
        List<Integer> typeList = pageReqVO.getTypeList();
        if (CollUtil.isEmpty(typeList) && ObjectUtil.isNotNull(pageReqVO.getType())) {
            typeList.add(pageReqVO.getType());
        }
        pageReqVO.setTypeList(typeList);
        List<ScrapBillDO> scrapBillDOS = scrapBillMapper.selectListByReqVO(pageReqVO);
        if (ObjectUtil.isNotEmpty(scrapBillDOS) && !scrapBillDOS.isEmpty()) {
            scrapBillDOS.forEach(e -> {
                CommonResult<AdminUserRespDTO> user = adminUserApi.getUser(Long.valueOf(e.getCreator()));
                if (user.isSuccess() && ObjectUtil.isNotEmpty(user.getData())) {
                    e.setCreatorName(user.getData().getNickname());
                }
                CommonResult<DictDataRespDTO> scrapBillOrderStatus = dictDataApi.getDictData("scrap_bill_order_status", e.getStatus().toString());
                if (scrapBillOrderStatus.isSuccess() && ObjectUtil.isNotEmpty(scrapBillOrderStatus)) {
                    e.setStatusName(scrapBillOrderStatus.getData().getLabel());
                }
                if (DictTypeConstants.BF_STATUS.toString().equals(e.getScrapType().toString())) {
                    e.setScrapTypeName("报废");
                } else {
                    e.setScrapTypeName("报丢");
                }
            });
        }
        return scrapBillDOS;
    }

    @Override
    public Boolean handleProcessOrder(ScrapBillSaveReqVO reqVO) {
        //1、更新报废/报丢/转移单-审批信息
        ScrapBillDO scrapBill = BeanUtils.toBean(reqVO, ScrapBillDO.class);
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        String username = SecurityFrameworkUtils.getLoginUserNickname();
        scrapBill.setStatus(reqVO.getStatus());
        scrapBill.setApproverId(userId);
        scrapBill.setApproverName(username);
        scrapBill.setApproveTime(LocalDateTime.now());
        scrapBill.setResults(reqVO.getResults());
        scrapBillMapper.updateById(scrapBill);

        //2、 更新资产信息
        List<AccountDO> accountList = reqVO.getAccountDOList();
        if (CollUtil.isNotEmpty(accountList)) {
            accountList.forEach(account -> {
                //2.1 资产当前流程更新为[-]
                account.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                if (DictTypeConstants.ORDER_APPROVE_STATUS.equals(account.getStatus())) {
                    //2.2 审批通过
                    //2.2.1 更新资产轨迹为展示
                    StoreResourceDO storeResourceDO = storeResourceMapper.selectOne(
                            StoreResourceDO::getUseNumber, reqVO.getUseNumber(),
                            StoreResourceDO::getPropertyId, account.getId()
                    );
                    storeResourceDO.setIsDisplay(DictTypeConstants.IS_YES_DISPLAYED);
                    storeResourceMapper.updateById(storeResourceDO);
                    //2.2.2 根据类型资产状态更新为[已报废]/[已报丢]
                    if (DictTypeConstants.BF_STATUS.equals(reqVO.getType())){
                        //报废
                        account.setStatus(DictTypeConstants.PROPERTY_USE_SCRAPPED_STATUS);
                    } else if (DictTypeConstants.BD_STATUS.equals(reqVO.getType())) {
                        //报丢
                        account.setStatus(DictTypeConstants.PROPERTY_USE_LOST_STATUS);
                    }
                }
                accountMapper.updateById(account);
            });
        }
        return true;
    }
}