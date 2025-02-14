package com.sn.platform.module.building.service.usebill;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.api.space.SpaceApi;
import com.sn.platform.module.assets.api.space.dto.SpaceRespDTO;
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillHandleReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillPageReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillSaveReqVO;
import com.sn.platform.module.building.dal.dataobject.account.AccountDO;
import com.sn.platform.module.building.dal.dataobject.rfidconfig.RfidConfigDO;
import com.sn.platform.module.building.dal.dataobject.storeresource.StoreResourceDO;
import com.sn.platform.module.building.dal.dataobject.usebill.UseBillDO;
import com.sn.platform.module.building.dal.mysql.account.AccountMapper;
import com.sn.platform.module.building.dal.mysql.rfidconfig.RfidConfigMapper;
import com.sn.platform.module.building.dal.mysql.storeresource.StoreResourceMapper;
import com.sn.platform.module.building.dal.mysql.usebill.UseBillMapper;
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

import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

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
    private DictDataApi dictDataApi;
    @Resource
    private BpmInstanceBizApi bpmInstanceBizApi;
    @Resource
    private BpmTaskApi bpmTaskApi;
    @Resource
    private SpaceApi spaceApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createUseBill(UseBillSaveReqVO createReqVO) {
        // 插入
        UseBillDO useBill = BeanUtils.toBean(createReqVO, UseBillDO.class);
        //生成一张领用/退库单，更改当前资产的状态
        if (DictTypeConstants.LY_STATUS == useBill.getType().intValue()) {
            String attr = PropertyEnum.LY.getAttr();
            useBill.setStatus(0L);
            useBill.setUseNumber(redisUtil.getCode(attr));
        } else {
            String attr = PropertyEnum.TK.getAttr();
            useBill.setUseNumber(redisUtil.getCode(attr));
        }
        useBill.setNumbers(createReqVO.getAccountDOList().size());
        useBillMapper.insert(useBill);
        //领用工单--创建工作流

        //将工单编号和资产列表信息存入到中间表
        List<StoreResourceDO> accountDOList = createReqVO.getAccountDOList();
        if (ObjectUtil.isNotEmpty(accountDOList) && !accountDOList.isEmpty()) {
            //插入数据

            //更改资产状态
            accountDOList.forEach(e -> {
                e.setUseNumber(useBill.getUseNumber());
                e.setPropertyId(e.getId());
                e.setId(null);
                if (e.getRfidId() != null) {
                    RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(e.getRfidId());
                    if (ObjectUtil.isNotEmpty(rfidConfigDO)) {
                        e.setRfidCode(rfidConfigDO.getRfidCode());
                    }
                }

                if (PropertyEnum.LY.getValue().equals(useBill.getType().toString())) {
                    AccountDO accountDO = new AccountDO();
                    accountDO.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_USE_PENDING);
                    e.setType(PropertyEnum.LY.getDescribe());
                    e.setSpaceId(e.getNewSpaceId());
                    CommonResult<SpaceRespDTO> spaceById = spaceApi.getSpaceById(String.valueOf(e.getNewSpaceId()));
                    if (spaceById.isSuccess() && ObjectUtil.isNotEmpty(spaceById.getData())) {
                        e.setSpaceName(spaceById.getData().getSpaceName());
                    }
                    LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, AccountDO::getId, e.getPropertyId());
                    accountMapper.update(accountDO, lqw);
                } else {
                    e.setType(PropertyEnum.TK.getDescribe());
                    e.setSpaceId(e.getNewSpaceId());
                    e.setSpaceName(e.getNewSpaceName());
                    AccountDO accountDO = new AccountDO();
                    accountDO.setStatus(DictTypeConstants.PROPERTY_USE_IN_STATUS);
                    accountDO.setStoreStatus(DictTypeConstants.IS_WAREHOUSE_YES_STATUS);
                    LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
                    lqw.eq(true, AccountDO::getId, e.getPropertyId());
                    accountMapper.update(accountDO, lqw);
                }
                storeResourceMapper.insert(e);
            });
        }
        // 返回
        return useBill.getId();
    }

    @Override
    public Long createCurrencyUseBill(UseBillSaveReqVO createReqVO) {
        Long scrapBill = this.createUseBill(createReqVO);

        if (DictTypeConstants.LY_STATUS.toString().equals(createReqVO.getType().toString())) {
            //将数据关联到设备
            BpmProcessInstanceCreateReqDTO processInstanceCreateReqDTO = new BpmProcessInstanceCreateReqDTO();
            // 工作流派单人参数赋值
            //TODO：去掉bpm
            Set<Long> longs = new HashSet<>();
            longs.add(1L);
            Map<String, Object> processVariables = new HashMap<>();
            processVariables.put(TaskVariableEnum.ASSIGNS.getKey(), longs);
            processInstanceCreateReqDTO.setBusinessKey(scrapBill.toString());
            processInstanceCreateReqDTO.setProcessDefinitionKey(ProcessKeyEnum.PROPERTY_USE_BILL_FLOW.getKey());
            CommonResult<String> rpcResult = bpmInstanceBizApi.createProcessInstance(processInstanceCreateReqDTO);
            if (rpcResult.isError()) {
                //log.error("创建工作流失败: [{}]", rpcResult.getMsg());
                throw exception(TEMPLATE_ORDER_PROCESS_CREATE_FAILURE);
            }
            UseBillDO useBillDO = new UseBillDO();
            //修改下工作流的编号
            useBillDO.setInstanceId(rpcResult.getData());
            LambdaQueryWrapper<UseBillDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, UseBillDO::getId, scrapBill);
            useBillMapper.update(useBillDO, lqw);
        }
        return scrapBill;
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

            if (ObjectUtil.isNotEmpty(pageReqVO.getStatus()) && pageReqVO.getStatus() == 2) {
                useBillDOPageResult.getList().forEach(e -> {
                    e.setAccountDOList(accountMapper.selectListByStoreId(e.getUseNumber()));
                });
            } else {
                useBillDOPageResult.getList().forEach(e -> {
                    e.setAccountDOList(accountMapper.selectListByTriggerStoreId(e.getUseNumber()));
                });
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
    public Boolean handleProcessOrder(UseBillHandleReqVO pageReqVO) {
        //如果是同意，则改变资产的轨迹和存入轨迹表。如果不同意，则不改变
        UseBillDO useBillDO = this.getUseBill(pageReqVO.getId());
        UseBillDO useBillDO1 = new UseBillDO();
        if (pageReqVO.getStatus() == 1) {

            useBillDO.setStatus(DictTypeConstants.SCRAP_BILL_ORDER_STATUS_1.longValue());
            //查询关联的资产设备
        } else {
            useBillDO.setStatus(DictTypeConstants.SCRAP_BILL_ORDER_STATUS_2.longValue());
        }
        useBillDO.setResults(pageReqVO.getResult());
        //修改
        useBillMapper.updateById(useBillDO);
        LambdaQueryWrapper<StoreResourceDO> lqw = Wrappers.lambdaQuery();
        lqw.eq(true, StoreResourceDO::getUseNumber, useBillDO.getUseNumber());
        List<StoreResourceDO> list = storeResourceMapper.selectList(lqw);
        if (ObjectUtil.isNotEmpty(list) && list.size() > 0) {
            list.stream().forEach(e -> {
                AccountDO accountDO = new AccountDO();
                if (DictTypeConstants.PROCESS_STATUS_1.equals(pageReqVO.getStatus())) {
                    accountDO.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                } else {
                    accountDO.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_USE_PROCEEDING);
                }
                LambdaQueryWrapper<AccountDO> lqws = Wrappers.lambdaQuery();
                lqws.eq(true, AccountDO::getId, e.getPropertyId());
                accountMapper.update(accountDO, lqws);
            });
        }
        //工作流
        BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
        reqDTO.setResult(1);
        reqDTO.setReason(pageReqVO.getResult());
        reqDTO.setBusinessId(pageReqVO.getId().toString());
        reqDTO.setId(pageReqVO.getProcTaskId());
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
        if (commonResult.isError()) {
            log.error("盘点工单事件: [{}] 派单异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("盘点工单事件: [{}] 派单结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        }
        return true;
    }

}