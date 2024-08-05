package com.sn.platform.module.emergency.service.drilllogs;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.cron.pattern.CronPattern;
import cn.hutool.cron.pattern.CronPatternUtil;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.security.core.LoginUser;
import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import com.sn.platform.module.emergency.api.emergency.dto.DrillLogsRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyMiddleInfoRespDTO;
import com.sn.platform.module.emergency.api.emergency.dto.EmergencyMiddleInfoRespVO;
import com.sn.platform.module.emergency.controller.admin.drilllogs.vo.*;
import com.sn.platform.module.emergency.convert.drilllogs.DrillLogsConvert;
import com.sn.platform.module.emergency.dal.dataobject.drilllogs.DrillLogsDO;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import com.sn.platform.module.emergency.dal.mysql.drilllogs.DrillLogsMapper;
import com.sn.platform.module.emergency.dal.mysql.drillplan.DrillPlanMapper;
import com.sn.platform.module.emergency.enums.BimTypeConstants;
import com.sn.platform.module.emergency.enums.DataTypeConstants;
import com.sn.platform.module.emergency.enums.EmergencyDataTypeEnums;
import com.sn.platform.module.emergency.service.drillplan.DrillPlanService;
import com.sn.platform.module.event.api.event.CenterOrderApi;
import com.sn.platform.module.event.api.event.dto.CenterOrderBusinessReqDTO;
import com.sn.platform.module.event.enums.event.EventLevelEnum;
import com.sn.platform.module.event.enums.event.EventTypeEnum;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import jakarta.annotation.Resource;
import jodd.util.StringUtil;
import org.apache.commons.collections4.SetUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.emergency.enums.ErrorCodeConstants.DRILL_LOGS_NOT_EXISTS;

/**
 * 应急演练记录管理 Service 实现类
 *
 * @author 广西文船
 */
@Service
@Validated
public class DrillLogsServiceImpl implements DrillLogsService {

    @Resource
    private DrillLogsMapper drillLogsMapper;
    @Resource
    private DrillPlanMapper drillPlanMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private FileApi fileApi;
    @Resource
    private DrillPlanService drillPlanService;
    @Resource
    private CenterOrderApi centerOrderApi;

    @Override
    public Long createDrillLogs(DrillLogsCreateReqVO createReqVO) {
        // 插入
        DrillLogsDO drillLogs = DrillLogsConvert.INSTANCE.convert(createReqVO);
        drillLogsMapper.insert(drillLogs);
        // 返回
        return drillLogs.getId();
    }

    @Override
    public void updateDrillLogs(DrillLogsUpdateReqVO updateReqVO) {
        // 校验存在
        validateDrillLogsExists(updateReqVO.getId());
        // 更新
        DrillLogsDO updateObj = DrillLogsConvert.INSTANCE.convert(updateReqVO);
        drillLogsMapper.updateById(updateObj);
        if (EmergencyDataTypeEnums.DRILL_START.getValue().equals(String.valueOf(updateReqVO.getEmergencyDrilLogsType()))){
            //修改事件中心状态
            CenterOrderBusinessReqDTO centerOrderBusinessReqDTO=new CenterOrderBusinessReqDTO();
            centerOrderBusinessReqDTO.setBusinessKey(String.valueOf(updateReqVO.getId()));
            centerOrderBusinessReqDTO.setEventType(EventTypeEnum.EMERGENCY_DRILL.getValue());
            centerOrderBusinessReqDTO.setStatus(1);
            centerOrderApi.updateBusiness(centerOrderBusinessReqDTO);
        }
    }

    @Override
    public void deleteDrillLogs(Long id) {
        // 校验存在
        validateDrillLogsExists(id);
        // 删除
        drillLogsMapper.deleteById(id);
    }

    private void validateDrillLogsExists(Long id) {
        if (drillLogsMapper.selectById(id) == null) {
            throw exception(DRILL_LOGS_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchDrillLogs(Set<Long> ids) {
        // 校验存在
        validateDrillLogsExists(ids);
        // 删除
        drillLogsMapper.deleteBatchIds(ids);
    }

    private void validateDrillLogsExists(Set<Long> ids) {
        Set<Long> idResult = drillLogsMapper
            .selectList(DrillLogsDO::getId, ids)
            .stream()
            .map(DrillLogsDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            DRILL_LOGS_NOT_EXISTS.getCode(),
            DRILL_LOGS_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public DrillLogsRespVO getDrillLogs(Long id) {
        DrillLogsDO drillLogs = drillLogsMapper.selectById(id);
        DrillLogsRespVO drillLogsRespVO=DrillLogsConvert.INSTANCE.convert(drillLogs);
        DrillPlanDO drillPlanDO= drillPlanService.getDrillPlan(Long.valueOf(drillLogsRespVO.getEmergencyDrilId()));
        //转换
        getDrillLogsConstants(drillPlanDO,drillLogsRespVO);
        return drillLogsRespVO;
    }
    public DrillLogsRespDTO getDrillLogsDTO(Long id){
        System.out.println(id);
        DrillLogsDO drillLogs = drillLogsMapper.selectById(id);
        DrillLogsRespDTO drillLogsRespVO=DrillLogsConvert.INSTANCE.convertDTO(drillLogs);
//        DrillPlanDO drillPlanDO= drillPlanService.getDrillPlan(Long.valueOf(drillLogsRespVO.getEmergencyDrilId()));
//        //转换
//        getDrillLogsConstantsDTO(drillPlanDO,drillLogsRespVO);
        return drillLogsRespVO;
    }

    @Override
    public List<DrillLogsDO> getDrillLogsList(Collection<Long> ids) {
        return drillLogsMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<DrillLogsRespVO> getDrillLogsPage(DrillLogsPageReqVO pageReqVO) {
        PageResult<DrillLogsDO> pageResult = drillLogsMapper.selectListDrillLogsPage(pageReqVO);
        PageResult<DrillLogsRespVO> respVOPageResult=DrillLogsConvert.INSTANCE.convertPage(pageResult);
        if (ObjectUtils.isNotEmpty(respVOPageResult.getList())){
            respVOPageResult.getList().stream().forEach(e->{
                DrillPlanDO drillPlanDO= drillPlanMapper.selectById(e.getEmergencyDrilId());
                //转换
                getDrillLogsPageConstants(drillPlanDO,e);
            });
        }
        return respVOPageResult;
    }

    @Override
    public List<DrillLogsDO> getDrillLogsList(DrillLogsExportReqVO exportReqVO) {
        return drillLogsMapper.selectList(exportReqVO);
    }

    @Override
    public DrillLogsCountRespVO getDrillLogsCountInfo(DrillLogsExportReqVO exportReqVO) {
        List<DrillLogsDO> list=drillLogsMapper.selectListDrillLogsList(exportReqVO);
        DrillLogsCountRespVO drillLogsCountRespVO=new DrillLogsCountRespVO();
        drillLogsCountRespVO.setFilteredTotal(list.size());
        drillLogsCountRespVO.setTotal(drillLogsMapper.selectCount());
        drillLogsCountRespVO.setUnpublishedTotal(list.stream().filter(s->EmergencyDataTypeEnums.DRILL_STOP.getValue().equals(String.valueOf(s.getEmergencyDrilLogsType()))).count());
        drillLogsCountRespVO.setPublishedTotal(list.stream().filter(s->EmergencyDataTypeEnums.DRILL_START.getValue().equals(String.valueOf(s.getEmergencyDrilLogsType()))).count());
        return drillLogsCountRespVO;
    }

    @Override
    public DrillLogsCountByProposalRespVO getDrillLogsCountByProposalType(String type) {
        DrillLogsCountByProposalRespVO drillLogsCountByProposalRespVO=new DrillLogsCountByProposalRespVO();
        List<DrillLogsDO> list=new ArrayList<>();
        if (StringUtil.isNotEmpty(type)){
            DrillLogsTimeRespVO drillLogsTimeRespVO=getDateConstants(LocalDateTime.now(),type);
            list=drillLogsMapper.selectListDrillLogsDO(drillLogsTimeRespVO.getFirstDay(),drillLogsTimeRespVO.getLastDay());
        }else {
            list=drillLogsMapper.selectAllListDrillLogsDO();
        }


        System.out.println(list);
        if (list.size()>0){
            list.stream().collect(Collectors.groupingBy(DrillLogsDO::getEmergencyProposalType, Collectors.toList()))
                    .forEach((accountId, shopProductVoList) -> {
                        switch (accountId){
                            case DataTypeConstants.PROPOSAL_COMPOSITE:drillLogsCountByProposalRespVO.setCompositeTotal(shopProductVoList.size());break;
                            case DataTypeConstants.PROPOSAL_SPECIAL:drillLogsCountByProposalRespVO.setSpecialTotal(shopProductVoList.size());break;
                            case DataTypeConstants.PROPOSAL_SCENE:drillLogsCountByProposalRespVO.setSceneTotal(shopProductVoList.size());break;
                            default:break;
                        }
                    });
            drillLogsCountByProposalRespVO.setTotal(list.size());
        };
        return drillLogsCountByProposalRespVO;
    }

    @Override
    public DrillLogsCountByTimeRespVO getDrillLogsCountByTime(String type) {
        DrillLogsCountByTimeRespVO drillLogsCountByTimeRespVO=new DrillLogsCountByTimeRespVO();
        LambdaQueryWrapper<DrillLogsDO> lqw= Wrappers.lambdaQuery();
        DrillLogsTimeRespVO drillLogsTimeRespVO=new DrillLogsTimeRespVO();
        if (StringUtil.isNotEmpty(type)){
             drillLogsTimeRespVO=this.getDateConstants(LocalDateTime.now(),type);
            lqw.between(true,DrillLogsDO::getCreateTime,drillLogsTimeRespVO.getFirstDay(),drillLogsTimeRespVO.getLastDay());

        }
       //根据时间查询记录
        List<DrillLogsDO> list=drillLogsMapper.selectList(lqw);
        drillLogsCountByTimeRespVO.setTotal(list.size());
        drillLogsCountByTimeRespVO.setUnpublishedTotal(list.stream().filter(s->EmergencyDataTypeEnums.DRILL_STOP.getValue().equals(String.valueOf(s.getEmergencyDrilLogsType()))).count());
        drillLogsCountByTimeRespVO.setPublishedTotal(drillLogsCountByTimeRespVO.getTotal()-drillLogsCountByTimeRespVO.getUnpublishedTotal());
       if (ObjectUtils.isNotEmpty(drillLogsTimeRespVO.getLastDate())){
           drillLogsCountByTimeRespVO.setCompares(this.getCompares(drillLogsTimeRespVO.getLastDate(),list.size(),type));
       }
        return drillLogsCountByTimeRespVO;
    }

    @Override
    public List<DrillLogsCountByYearVo> getProposalCountByYear() {
        List<DrillLogsCountByYearVo> resultList = null;
        List<Map<String, String>> countTimeList = null;
        int capacity;
        Date currentDate = new Date();
        // 近一年(近12个月)
        capacity = 12;
        countTimeList = new ArrayList<>(capacity);
        resultList = new ArrayList<>(capacity);
        DateTime beginDate = DateUtil.offsetMonth(currentDate, 1 - DataTypeConstants.BEFORE_ONE_YEAR_BY_MONTH);
        DateTime endDate = DateTime.now();
        while (beginDate.isBeforeOrEquals(endDate)) {
            countTimeList.add(generatorStartAndEndDateMap(beginDate));
            beginDate = beginDate.offset(DateField.MONTH, 1);
        }
        for (Map<String, String> map : countTimeList) {
            String start = map.get(DataTypeConstants.KEY_START_TIME);
            String end = map.get(DataTypeConstants.KEY_END_TIME);
            DrillLogsCountByYearVo drillLogsCountByYearVo=new DrillLogsCountByYearVo();
            LambdaQueryWrapper<DrillLogsDO> lqw=Wrappers.lambdaQuery();
            lqw.between(true,DrillLogsDO::getRealityTime,start,end);
            lqw.eq(true,DrillLogsDO::getEmergencyDrilLogsType,EmergencyDataTypeEnums.DRILL_START.getValue());
            drillLogsCountByYearVo.setDimension(DateUtil.parse(start).getMonth()+1+"月");
            drillLogsCountByYearVo.setValue(BigDecimal.valueOf(drillLogsMapper.selectCount(lqw)));
            resultList.add(drillLogsCountByYearVo);
        }
        return resultList;
    }

    @Override
    public Boolean createDrillLogsByJob() {
        //每天更新第二天的数据
        Date date=new Date();
        //后一天的时间(开始和结束)
        LambdaQueryWrapper<DrillPlanDO> lqw=Wrappers.lambdaQuery();
        lqw.eq(true,DrillPlanDO::getStatus,1);
        List<DrillPlanDO> planDOS=drillPlanMapper.selectList(lqw);
        LoginUser loginUser = new LoginUser();
        loginUser.setId(235L);
        loginUser.setUserType(UserTypeEnum.ADMIN.getValue());
        loginUser.setTenantId(1L);
        SecurityFrameworkUtils.setLoginUserNoRequest(loginUser);
        //获取本日的开始时间和结束时间
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime =LocalDateTime.of(now.toLocalDate(), LocalTime.MIN);
        long startTimetampMillis = startTime.toEpochSecond(ZoneOffset.UTC) * 1000L; // 转换为毫秒级时间戳
        LocalDateTime endTime = LocalDateTime.of(now.toLocalDate(), LocalTime.MAX);
        long endTimestampMillis = endTime.toEpochSecond(ZoneOffset.UTC) * 1000L; // 转换为毫秒级时间戳
        if (planDOS.size()>0) {
            for (DrillPlanDO drillPlanDO : planDOS) {
                if (drillPlanDO.getEmergencyDrilFrequencyType() < 2) {
                    //获取cron
                    CronPattern cronPattern = CronPattern.of(drillPlanDO.getEmergencyDrilCron());
                    Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(ZoneId.of("UTC+8")));
                    calendar.setTime(new Date());
                    calendar.add(Calendar.DAY_OF_MONTH, -1);
                    List<Date> matchedDates = CronPatternUtil.matchedDates(cronPattern,
                            startTimetampMillis,
                            endTimestampMillis,
                            1,
                            true);
                    if (CollUtil.isNotEmpty(matchedDates)) {
                        matchedDates.forEach(m -> {
                            //根据返回的时间列表,增加工单数据
                            DrillLogsCreateReqVO drillLogsCreateReqVO = new DrillLogsCreateReqVO();
                            drillLogsCreateReqVO.setEmergencyDrilId(drillPlanDO.getId().toString());
                            drillLogsCreateReqVO.setEmergencyDrilTime(m);
                            drillLogsCreateReqVO.setEmergencyDrilLogsType(0);
                            Long id = this.createDrillLogs(drillLogsCreateReqVO);
                            //新增记录数据
                            //存入事件中心
                            CenterOrderBusinessReqDTO createReqDTO = new CenterOrderBusinessReqDTO();
                            createReqDTO.setEventType(EventTypeEnum.EMERGENCY_DRILL.getValue());
                            createReqDTO.setEventName(EventTypeEnum.EMERGENCY_DRILL.getCode());
                            createReqDTO.setEventLevel(EventLevelEnum.COMMONLY.getValue());
                            createReqDTO.setStatus(0);
                            createReqDTO.setBusinessKey(String.valueOf(id));
                            createReqDTO.setUserId(235L);
                            CommonResult<String> event = centerOrderApi.updateBusiness(createReqDTO);
                            if (event.isError() || StringUtils.isBlank(event.getData())) {
                                throw exception("创建事件失败！");
                            }
                        });

                    }

                }
            }
        }
        return true;
    }

    @Override
    public EmergencyMiddleInfoRespDTO getEmergencyMiddleInfo() {
        LocalDateTime firstDayOfYear = LocalDateTime.of(LocalDate.from(LocalDateTime.now().with(TemporalAdjusters.firstDayOfYear())), LocalTime.MIN);
        LocalDateTime lastDayOfYear = LocalDateTime.of(LocalDate.from(LocalDateTime.now().with(TemporalAdjusters.lastDayOfYear())), LocalTime.MAX);
        EmergencyMiddleInfoRespDTO respDTO=new EmergencyMiddleInfoRespDTO();
        LambdaQueryWrapper<DrillLogsDO> lqw=new LambdaQueryWrapper<>();
        lqw.between(true,DrillLogsDO::getRealityTime,firstDayOfYear,lastDayOfYear);
        respDTO.setLeftTopAreaNum(drillLogsMapper.selectCount(lqw)+ BimTypeConstants.SECOND);
        respDTO.setLeftTopAreaName("本年应急演练");
        LambdaQueryWrapper<DrillLogsDO> lqw1=new LambdaQueryWrapper<>();
        lqw1.between(true,DrillLogsDO::getRealityTime,firstDayOfYear,lastDayOfYear);
        lqw1.eq(true,DrillLogsDO::getEmergencyDrilLogsType,1);
        respDTO.setLeftBotAreaNum(drillLogsMapper.selectCount(lqw1)+BimTypeConstants.SECOND);
        respDTO.setLeftBotAreaName("已演练");
        List<Long> longList=new ArrayList<>();
        List<EmergencyMiddleInfoRespVO> list=new ArrayList<>();
        EmergencyMiddleInfoRespVO middleInfoRespVO=new EmergencyMiddleInfoRespVO();
        for (int i=0;i<BimTypeConstants.QUARTER;i++){
            LocalDateTime startTime=firstDayOfYear.plusMonths(i*3);
            LocalDateTime endTime=firstDayOfYear.plusMonths((i+1)*3);
            LambdaQueryWrapper<DrillLogsDO> lqws= Wrappers.lambdaQuery();
            lqws.between(true,DrillLogsDO::getRealityTime,startTime,endTime);
            longList.add(drillLogsMapper.selectCount(lqws));
        }
        middleInfoRespVO.setName("数据列表");
        middleInfoRespVO.setData(longList);
        list.add(middleInfoRespVO);
        respDTO.setData(list);
        return respDTO;
    }

    @NotNull
    private static HashMap<String, String> generatorStartAndEndDateMap(DateTime beginDate) {
        HashMap<String, String> map = new HashMap<>(2);
        map.put(DataTypeConstants.KEY_START_TIME, DateUtil.beginOfMonth(beginDate.toJdkDate()).toString());
        String endTime = DateUtil.endOfMonth(beginDate.toJdkDate()).toString();
        map.put(DataTypeConstants.KEY_END_TIME, endTime);
        return map;
    }
    public Double getCompares(LocalDateTime localDateTime,int total,String type){
         DrillLogsTimeRespVO drillLogsTimeRespVO=this.getDateConstants(localDateTime,type);
         LambdaQueryWrapper<DrillLogsDO> lqws= Wrappers.lambdaQuery();
         lqws.between(true,DrillLogsDO::getCreateTime,drillLogsTimeRespVO.getFirstDay(),drillLogsTimeRespVO.getLastDay());
         Long count=drillLogsMapper.selectCount(lqws);
        BigDecimal thisMonthRatio = BigDecimal.ZERO;
        if(count>0){
            thisMonthRatio = BigDecimal.valueOf(total).subtract(BigDecimal.valueOf(count))
                    .divide(BigDecimal.valueOf(count), 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
        }
         return thisMonthRatio.doubleValue();
     }

     public DrillLogsTimeRespVO getDateConstants(LocalDateTime localDateTime,String type){
         DrillLogsTimeRespVO drillLogsTimeRespVO=new DrillLogsTimeRespVO();
        TemporalAdjuster firstTemporalAdjuster=null;
         TemporalAdjuster lastTemporalAdjuster=null;
         if (EmergencyDataTypeEnums.DATE_MONTH.getValue().equals(type)){
             firstTemporalAdjuster=TemporalAdjusters.firstDayOfMonth();
             lastTemporalAdjuster=TemporalAdjusters.lastDayOfMonth();
         }else {
             firstTemporalAdjuster=TemporalAdjusters.firstDayOfYear();
             lastTemporalAdjuster=TemporalAdjusters.lastDayOfYear();
         }
         drillLogsTimeRespVO.setLastDate(LocalDateTime.now().minusYears(1));
         LocalDateTime   firstDay = localDateTime.with(firstTemporalAdjuster).withHour(0).withMinute(0).withSecond(0).withNano(0);
         LocalDateTime  lastDay = localDateTime.with(lastTemporalAdjuster).withHour(23).withMinute(59).withSecond(59).withNano(59);
         drillLogsTimeRespVO.setFirstDay(firstDay);
         drillLogsTimeRespVO.setLastDay(lastDay);
         return drillLogsTimeRespVO;
     }

     public DrillLogsRespVO getDrillLogsConstants(DrillPlanDO drillPlanDO, DrillLogsRespVO drillLogsRespVO){
         if (ObjectUtils.isNotEmpty(drillPlanDO)){
             drillLogsRespVO.setEmergencyDrilType(drillPlanDO.getEmergencyDrilType());
             drillLogsRespVO.setEmergencyDrilName(drillPlanDO.getEmergencyDrilName());
             drillLogsRespVO.setEmergencyProposalType(drillPlanDO.getEmergencyProposalType());
             AdminUserRespDTO data = adminUserApi.getUser(drillPlanDO.getMajorPeopleId()).getData();
             drillLogsRespVO.setMajorPeopleName(data!=null?data.getNickname():null);
             DeptRespDTO respDTO = deptApi.getDept(drillPlanDO.getDepartmentId()).getData();
             drillLogsRespVO.setDepartmentName(respDTO!=null?respDTO.getName():null);
             drillLogsRespVO.setEmergencyDrilPictureList(fileApi.getFileData(drillLogsRespVO.getEmergencyDrilPicture()).getData());
             drillLogsRespVO.setEmergencyDrilFileList(fileApi.getFileData(drillLogsRespVO.getEmergencyDrilFile()).getData());
             drillLogsRespVO.setProposalTypeDrilFileList(drillPlanDO.getFileList());
         }
         return drillLogsRespVO;
     }
    public DrillLogsRespDTO getDrillLogsConstantsDTO(DrillPlanDO drillPlanDO, DrillLogsRespDTO dto){
        if (ObjectUtils.isNotEmpty(drillPlanDO)){
            dto.setEmergencyDrilType(drillPlanDO.getEmergencyDrilType());
            dto.setEmergencyDrilName(drillPlanDO.getEmergencyDrilName());
            AdminUserRespDTO data = adminUserApi.getUser(drillPlanDO.getMajorPeopleId()).getData();
            dto.setMajorPeopleName(data!=null?data.getNickname():null);
            DeptRespDTO respDTO = deptApi.getDept(drillPlanDO.getDepartmentId()).getData();
            dto.setDepartmentName(respDTO!=null?respDTO.getName():null);
//            dto.setEmergencyDrilPictureList(fileApi.getFileData(dto.getEmergencyDrilPicture()).getData());
//            dto.setEmergencyDrilFileList(fileApi.getFileData(dto.getEmergencyDrilFile()).getData());
//            dto.setProposalTypeDrilFileList(drillPlanDO.getFileList());
        }
        return dto;
    }
    public DrillLogsRespVO getDrillLogsPageConstants(DrillPlanDO drillPlanDO, DrillLogsRespVO drillLogsRespVO){
        if (ObjectUtils.isNotEmpty(drillPlanDO)){
            drillLogsRespVO.setEmergencyDrilType(drillPlanDO.getEmergencyDrilType());
            drillLogsRespVO.setEmergencyDrilName(drillPlanDO.getEmergencyDrilName());
            drillLogsRespVO.setEmergencyProposalType(drillPlanDO.getEmergencyProposalType());
            AdminUserRespDTO data = adminUserApi.getUser(drillPlanDO.getMajorPeopleId()).getData();
            drillLogsRespVO.setMajorPeopleName(data!=null?data.getNickname():null);
            DeptRespDTO respDTO = deptApi.getDept(drillPlanDO.getDepartmentId()).getData();
            drillLogsRespVO.setDepartmentName(respDTO!=null?respDTO.getName():null);
        }
        return drillLogsRespVO;
    }
    public boolean isInThisMonth(LocalDateTime localDateTime) {
        LocalDate localDate = localDateTime.toLocalDate();
        LocalDate now = LocalDate.now();
        return localDate.isAfter(now.minusMonths(1).with(TemporalAdjusters.lastDayOfMonth())) &&localDate.isBefore(now.plusMonths(1).with(TemporalAdjusters.firstDayOfMonth()));
    }
    public boolean isInThisDays(LocalDateTime localDateTime) {
        LocalDate localDate = localDateTime.toLocalDate();
        LocalDateTime now=LocalDateTime.now();
        return localDate.isAfter(LocalDateTime.of(now.toLocalDate(), LocalTime.MIN).toLocalDate()) &&localDate.isBefore(LocalDateTime.of(now.toLocalDate(), LocalTime.MAX).toLocalDate());
    }
}
