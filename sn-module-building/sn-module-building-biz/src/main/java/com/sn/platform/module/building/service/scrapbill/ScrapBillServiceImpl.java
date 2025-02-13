package com.sn.platform.module.building.service.scrapbill;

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
import com.sn.platform.module.bpm.api.task.BpmInstanceBizApi;
import com.sn.platform.module.bpm.api.task.BpmTaskApi;
import com.sn.platform.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import com.sn.platform.module.bpm.api.task.dto.BpmTaskHandleReqDTO;
import com.sn.platform.module.bpm.api.task.dto.TaskRespResultDTO;
import com.sn.platform.module.bpm.enums.ProcessKeyEnum;
import com.sn.platform.module.bpm.enums.task.TaskVariableEnum;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.ScrapBillPageReqVO;
import com.sn.platform.module.building.controller.admin.scrapbill.vo.ScrapBillSaveReqVO;
import com.sn.platform.module.building.controller.admin.usebill.vo.UseBillHandleReqVO;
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

import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.building.enums.ErrorCodeConstants.*;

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
        // 插入
        ScrapBillDO scrapBill = BeanUtils.toBean(createReqVO, ScrapBillDO.class);
        //生成一张入库单，更改当前资产的状态
        if (DictTypeConstants.BF_STATUS == scrapBill.getType().intValue()) {
            String attr = PropertyEnum.BF.getAttr();
            scrapBill.setUseNumber(redisUtil.getCode(attr));
        } else if (DictTypeConstants.BD_STATUS == scrapBill.getType().intValue()) {
            String attr = PropertyEnum.BD.getAttr();
            scrapBill.setUseNumber(redisUtil.getCode(attr));
        } else {
            String attr = PropertyEnum.ZY.getAttr();
            scrapBill.setUseNumber(redisUtil.getCode(attr));
        }
        scrapBill.setNumbers(createReqVO.getAccountDOList().size());
        scrapBillMapper.insert(scrapBill);
        //生成工作流工单--将资产信息先存到中间表里面
        //将工单编号和资产列表信息存入到中间表
        List<StoreResourceDO> accountDOList = createReqVO.getAccountDOList();
        if (ObjectUtil.isNotEmpty(accountDOList) && accountDOList.size() > 0) {
            //更改资产状态
            accountDOList.stream().forEach(e -> {
                e.setUseNumber(scrapBill.getUseNumber());
                e.setPropertyId(e.getId());
                e.setId(null);
                if (e.getRfidId() != null) {
                    RfidConfigDO rfidConfigDO = rfidConfigMapper.selectById(e.getRfidId());
                    if (ObjectUtil.isNotEmpty(rfidConfigDO)) {
                        e.setRfidCode(rfidConfigDO.getRfidCode());
                    }
                }
                AccountDO accountDO = new AccountDO();
                if (DictTypeConstants.BF_STATUS == scrapBill.getType().intValue()) {
                    accountDO.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_SCRAP_PENDING);
                    e.setType(PropertyEnum.BF.getDescribe());
                } else if (DictTypeConstants.BD_STATUS == scrapBill.getType().intValue()) {
                    accountDO.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_LOSS_PENDING);
                    e.setType(PropertyEnum.BD.getDescribe());
                } else {
                    accountDO.setSpaceName(e.getSpaceName());
                    accountDO.setSpaceId(e.getNewSpaceId());
                    e.setType(PropertyEnum.ZY.getDescribe());
                }
                e.setIsDisplay(0L);
                if (DictTypeConstants.ZY_STATUS == scrapBill.getType().intValue()) {
                    e.setIsDisplay(1L);
                }
                storeResourceMapper.insert(e);
                LambdaQueryWrapper<AccountDO> lqw = Wrappers.lambdaQuery();
                lqw.eq(true, AccountDO::getId, e.getPropertyId());
                accountMapper.update(accountDO, lqw);

            });
        }
        return scrapBill.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createCurrencyScrapBill(ScrapBillSaveReqVO createReqVO) {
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
        List<Long> list = new ArrayList<>();
        if (pageReqVO.getType() == null) {
            list.add(DictTypeConstants.BF_STATUS.longValue());
            list.add(DictTypeConstants.BD_STATUS.longValue());
        } else {
            list.add(pageReqVO.getType());
        }
        pageReqVO.setTypeList(list);
        return scrapBillMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ScrapBillDO> getScrapBillList(ScrapBillPageReqVO pageReqVO) {
        List<Long> list = new ArrayList<>();
        if (pageReqVO.getType() == null) {
            list.add(DictTypeConstants.BF_STATUS.longValue());
            list.add(DictTypeConstants.BD_STATUS.longValue());
        } else {
            list.add(pageReqVO.getType());
        }
        pageReqVO.setTypeList(list);
        List<ScrapBillDO> scrapBillDOS = scrapBillMapper.selectListByReqVO(pageReqVO);
        if (ObjectUtil.isNotEmpty(scrapBillDOS) && scrapBillDOS.size() > 0) {
            scrapBillDOS.stream().forEach(e -> {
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
    public Boolean handleProcessOrder(UseBillHandleReqVO pageReqVO) {
        //如果是同意，则改变资产的轨迹和存入轨迹表。如果不同意，则不改变
        ScrapBillDO useBillDO = this.getScrapBill(pageReqVO.getId());
        if (pageReqVO.getStatus() == DictTypeConstants.PROCESS_STATUS_1.longValue()) {
            LambdaQueryWrapper<StoreResourceDO> lqw = Wrappers.lambdaQuery();
            lqw.eq(true, StoreResourceDO::getUseNumber, useBillDO.getUseNumber());
            useBillDO.setStatus(DictTypeConstants.SCRAP_BILL_ORDER_STATUS_1.longValue());
            //查询关联的资产设备
        } else {
            useBillDO.setStatus(DictTypeConstants.SCRAP_BILL_ORDER_STATUS_2.longValue());
            //更改资产信息和轨迹数据
            LambdaQueryWrapper<StoreResourceDO> store = Wrappers.lambdaQuery();
            store.eq(true, StoreResourceDO::getUseNumber, useBillDO.getUseNumber());
            List<StoreResourceDO> list = storeResourceMapper.selectList(store);
            if (ObjectUtil.isNotEmpty(list) && list.size() > 0) {
                list.forEach(e -> {
                    e.setIsDisplay(DictTypeConstants.IS_YES_DISPLAYED.longValue());
                    storeResourceMapper.updateById(e);
                    AccountDO accountDO = new AccountDO();
                    accountDO.setExecuteStatus(DictTypeConstants.CURRENT_PROCESS_STATUS_NULL);
                    if (DictTypeConstants.BF_STATUS.toString().equals(useBillDO.getType().toString())) {
                        accountDO.setStatus(DictTypeConstants.PROPERTY_USE_RESPORT_LOST_STATUS);
                    } else {
                        accountDO.setStatus(DictTypeConstants.PROPERTY_USE_IN_USE_SCRAPP_STATUS);
                    }

                    LambdaQueryWrapper<AccountDO> wrapper = Wrappers.lambdaQuery();
                    wrapper.eq(true, AccountDO::getId, e.getPropertyId());
                    accountMapper.update(accountDO, wrapper);
                });
            }
        }
        useBillDO.setResults(pageReqVO.getResult());
        //修改
        scrapBillMapper.updateById(useBillDO);
        //工作流
        BpmTaskHandleReqDTO reqDTO = new BpmTaskHandleReqDTO();
        reqDTO.setResult(1);
        reqDTO.setReason(pageReqVO.getResult());
        reqDTO.setBusinessId(pageReqVO.getId().toString());
        reqDTO.setId(pageReqVO.getProcTaskId());
        CommonResult<TaskRespResultDTO> commonResult = bpmTaskApi.approveResult(reqDTO);
        if (commonResult.isError()) {
            log.error("处理报废报丢审核事件: [{}] 审核异常: [{}]", JSONObject.toJSON(reqDTO), commonResult.getMsg());
            throw exception(TEMPLATE_ORDER_PROCESS_FAILURE);
        }
        if (ObjectUtils.isEmpty(commonResult.getData())) {
            log.error("处理报废报丢审核事件: [{}] 审核结果为空: [{}]", JSONObject.toJSON(reqDTO), JSONObject.toJSON(commonResult));
        }
        return null;
    }

}