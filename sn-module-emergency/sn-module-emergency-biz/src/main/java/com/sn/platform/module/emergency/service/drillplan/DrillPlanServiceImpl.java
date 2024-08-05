package com.sn.platform.module.emergency.service.drillplan;

import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.DrillLogsCreateReqVO;
import com.sn.platform.module.emergency.controller.admin.drillplan.vo.*;
import com.sn.platform.module.emergency.convert.drilllogs.DrillLogsConvert;
import com.sn.platform.module.emergency.convert.drillplan.DrillPlanConvert;
import com.sn.platform.module.emergency.dal.dataobject.drilllogs.DrillLogsDO;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import com.sn.platform.module.emergency.dal.dataobject.proposal.ProposalDO;
import com.sn.platform.module.emergency.dal.mysql.drilllogs.DrillLogsMapper;
import com.sn.platform.module.emergency.dal.mysql.drillplan.DrillPlanMapper;
import com.sn.platform.module.emergency.dal.mysql.proposal.ProposalMapper;
import com.sn.platform.module.emergency.enums.EmergencyDataTypeEnums;
import com.sn.platform.module.emergency.utils.RpcUtils;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.infra.api.file.FileApi;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.DRILL_PLAN_LOG_EXISTS;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.DRILL_PLAN_NOT_EXISTS;

/**
 * 应急演练计划管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class DrillPlanServiceImpl implements DrillPlanService {

    @Resource
    private DrillPlanMapper drillPlanMapper;
    @Resource
    private RpcUtils rpcUtils;
    @Resource
    private ProposalMapper proposalMapper;
    @Resource
    private FileApi fileApi;
    @Resource
    private DrillLogsMapper drillLogsMapper;
    @Resource
    private CenterOrderApi centerOrderApi;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDrillPlan(DrillPlanCreateReqVO createReqVO) {
        // 插入
        DrillPlanDO drillPlan = DrillPlanConvert.INSTANCE.convert(createReqVO);
        drillPlanMapper.insert(drillPlan);
        LoginUser user = SecurityFrameworkUtils.getLoginUser();
        //临时并且发布的。需要增加记录数据
        if (EmergencyDataTypeEnums.EMERGENCY_DRIL_FREQUENCY_DAY.getValue().equals(String.valueOf(drillPlan.getEmergencyDrilFrequencyType()))){
            if (EmergencyDataTypeEnums.SWITCH_START.getValue().equals(String.valueOf(drillPlan.getStatus()))){
                DrillLogsCreateReqVO logsCreateReqVO=new DrillLogsCreateReqVO();
                logsCreateReqVO.setEmergencyDrilLogsType(0);
                logsCreateReqVO.setEmergencyDrilId(String.valueOf(drillPlan.getId()));
                logsCreateReqVO.setEmergencyDrilTime(drillPlan.getEmergencyDrilTime());
                // 插入
                DrillLogsDO drillLogs = DrillLogsConvert.INSTANCE.convert(logsCreateReqVO);
                drillLogsMapper.insert(drillLogs);
                //添加到事件中心
                LambdaQueryWrapper<DrillLogsDO> logId=Wrappers.lambdaQuery();
                logId.orderByDesc(true,DrillLogsDO::getId);
                logId.last("limit 1");
                CenterOrderBusinessReqDTO centerOrderBusinessReqDTO=new CenterOrderBusinessReqDTO();
                centerOrderBusinessReqDTO.setBusinessKey(drillLogsMapper.selectOne(logId).getId().toString());
                centerOrderBusinessReqDTO.setRemarks(createReqVO.getRemark());
                centerOrderBusinessReqDTO.setEventType(EventTypeEnum.EMERGENCY_DRILL.getValue());
                centerOrderBusinessReqDTO.setEventLevel(EventTypeEnum.EMERGENCY_DRILL.getValue());
                centerOrderBusinessReqDTO.setEventName(EventTypeEnum.EMERGENCY_DRILL.getCode());
                centerOrderBusinessReqDTO.setStatus(0);
                centerOrderBusinessReqDTO.setUserId(user.getId());
                centerOrderApi.updateBusiness(centerOrderBusinessReqDTO);
            }
        }
        return drillPlan.getId();
    }

    @Override
    public void updateDrillPlan(DrillPlanUpdateReqVO updateReqVO)  {
        // 校验存在
        validateDrillPlanExists(updateReqVO.getId());
        // 更新
        DrillPlanDO updateObj = DrillPlanConvert.INSTANCE.convert(updateReqVO);
        drillPlanMapper.updateById(updateObj);
        //临时并且发布的。需要增加记录数据
        if (EmergencyDataTypeEnums.EMERGENCY_DRIL_FREQUENCY_DAY.getValue().equals(String.valueOf(updateReqVO.getEmergencyDrilFrequencyType()))){
            if (EmergencyDataTypeEnums.SWITCH_START.getValue().equals(String.valueOf(updateReqVO.getStatus()))){
               LambdaQueryWrapper<DrillLogsDO> lqw=Wrappers.lambdaQuery();
               lqw.eq(true,DrillLogsDO::getEmergencyDrilId,updateReqVO.getId());
               Long count=drillLogsMapper.selectCount(lqw);
               if (count<1){
                   DrillLogsCreateReqVO logsCreateReqVO=new DrillLogsCreateReqVO();
                   logsCreateReqVO.setEmergencyDrilLogsType(0);
                   logsCreateReqVO.setEmergencyDrilId(String.valueOf(updateReqVO.getId()));
                   logsCreateReqVO.setEmergencyDrilTime(updateReqVO.getEmergencyDrilTime());
                   // 插入
                   DrillLogsDO drillLogs = DrillLogsConvert.INSTANCE.convert(logsCreateReqVO);
                   drillLogsMapper.insert(drillLogs);
               }
            }
        }
    }

    @Override
    public void deleteDrillPlan(Long id) {
        // 校验存在
        validateDrillPlanExists(id);
        LambdaQueryWrapper<DrillLogsDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,DrillLogsDO::getEmergencyDrilId,id);
        if (drillLogsMapper.selectCount(lqw)>0){
            throw exception(DRILL_PLAN_LOG_EXISTS);
        }
        // 删除
        drillPlanMapper.deleteById(id);
    }

    private void validateDrillPlanExists(Long id) {
        if (drillPlanMapper.selectById(id) == null) {
            throw exception(DRILL_PLAN_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchDrillPlan(Set<Long> ids) {
        // 校验存在
        validateDrillPlanExists(ids);
        // 删除
        drillPlanMapper.deleteBatchIds(ids);
    }

    private void validateDrillPlanExists(Set<Long> ids) {
        Set<Long> idResult = drillPlanMapper
            .selectList(DrillPlanDO::getId, ids)
            .stream()
            .map(DrillPlanDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DRILL_PLAN_NOT_EXISTS.getCode(),
            DRILL_PLAN_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public DrillPlanDO getDrillPlan(Long id) {
       DrillPlanDO drillPlanDO=drillPlanMapper.selectById(id);
       ProposalDO proposalDO= proposalMapper.selectById(drillPlanDO.getEmergencyProposalId());
       if (ObjectUtils.isNotEmpty(proposalDO)){
           if (StringUtils.isNotEmpty(proposalDO.getFileUrl())){
               drillPlanDO.setFileList(fileApi.getFileData(proposalDO.getFileUrl()).getData());
           }
       }
        return drillPlanDO;
    }

    @Override
    public List<DrillPlanDO> getDrillPlanList(Collection<Long> ids) {
        return drillPlanMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DrillPlanDO> getDrillPlanPage(DrillPlanPageReqVO pageReqVO) {
        PageResult<DrillPlanDO> pageResult=drillPlanMapper.selectPage(pageReqVO);
        pageResult.setList(rpcUtils.drillRefactorList(pageResult.getList()));
        return pageResult;
    }

    @Override
    public List<DrillPlanDO> getDrillPlanList(DrillPlanExportReqVO exportReqVO) {
        return drillPlanMapper.selectList(exportReqVO);
    }

    @Override
    public DrillPlanCountRespVO getDrillPlanInfo(DrillPlanExportReqVO pageVO) {
        DrillPlanCountRespVO respVO=new DrillPlanCountRespVO();
        Long total=drillPlanMapper.selectCount();
        List<DrillPlanDO> list=drillPlanMapper.selectList(pageVO);
        respVO.setTotal(total);
        respVO.setFilteredTotal(Long.valueOf(list.size()));
        Long unpublishedTotal=list.stream().filter(s->EmergencyDataTypeEnums.SWITCH_STOP.getValue().equals(String.valueOf(s.getStatus()))).count();
        respVO.setUnpublishedTotal(unpublishedTotal);
        respVO.setPublishedTotal(list.stream().filter(s->EmergencyDataTypeEnums.SWITCH_START.getValue().equals(String.valueOf(s.getStatus()))).count());
        return respVO;
    }
}
