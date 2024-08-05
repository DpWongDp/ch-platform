package com.sn.platform.module.emergency.utils;


import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.sn.platform.framework.common.util.date.DateUtils;
import com.sn.platform.module.emergency.dal.dataobject.drillplan.DrillPlanDO;
import com.sn.platform.module.emergency.dal.dataobject.supplies.SuppliesDO;
import com.sn.platform.module.emergency.dal.dataobject.team.TeamDO;
import com.sn.platform.module.emergency.enums.DictTypeConstants;
import com.sn.platform.module.emergency.enums.EmergencyDataTypeEnums;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.dict.DictDataApi;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Component
public class RpcUtils {
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DeptApi deptApi;
    @Resource
    private DictDataApi dictDataApi;

    public List<SuppliesDO> suppliesRefactorList(List<SuppliesDO> list){
        if (list.size()>0){
            list.stream().forEach(e->{
                AdminUserRespDTO admin= adminUserApi.getUser(e.getMajorPeopleId()).getData();
                e.setMajorPeopleName(admin!=null?admin.getNickname():null);
            });
        }
        return list;
    }
    public List<TeamDO> teamRefactorList(List<TeamDO> list){
        if (list.size()>0){
            list.stream().forEach(e->{
                AdminUserRespDTO data = adminUserApi.getUser(e.getMajorPeopleId()).getData();
                e.setMajorPeopleName(data!=null?data.getNickname():null);
                AdminUserRespDTO dataDeputy = adminUserApi.getUser(e.getDeputyPeopleId()).getData();
                e.setDeputyPeopleName(dataDeputy!=null?dataDeputy.getNickname():null);

            });
        }
        return list;
    }
    public List<SuppliesDO> suppliesRefactorLists(List<SuppliesDO> list,String emergencyProposalId){
        if (list.size()>0){
            list.stream().forEach(e->{
                e.setEmergencyProposalId(emergencyProposalId);
                AdminUserRespDTO admin= adminUserApi.getUser(e.getMajorPeopleId()).getData();
                e.setMajorPeopleName(admin!=null?admin.getNickname():null);
                e.setMaterialsTypeName(dictDataApi.getDictData(DictTypeConstants.EMERGENCY_SUPPLIES_TYPE,String.valueOf(e.getMaterialsType())).getData().getLabel());
            });
        }
        return list;
    }
    public List<DrillPlanDO> drillRefactorList(List<DrillPlanDO> list){
        if (list.size()>0){
            list.stream().forEach(e->{
                AdminUserRespDTO data = adminUserApi.getUser(e.getMajorPeopleId()).getData();
                e.setMajorPeopleName(data!=null?data.getNickname():null);
              DeptRespDTO dto= deptApi.getDept(e.getDepartmentId()).getData();
                e.setDepartmentName(ObjectUtils.isNotEmpty(dto)?dto.getName():null);
                if (e.getEmergencyDrilTime()!=null){
                    LocalDateTime localDateTime=DateUtils.of(e.getEmergencyDrilTime());
                    int year=localDateTime.getYear();
                    int month=localDateTime.getMonthValue();
                    int day=localDateTime.getDayOfMonth();
                    if (EmergencyDataTypeEnums.EMERGENCY_DRIL_FREQUENCY_MONTH.getValue().equals(String.valueOf(e.getEmergencyDrilFrequencyType()))){
                        e.setEmergencyDrilTimeName(day+"日");
                    }else if (EmergencyDataTypeEnums.EMERGENCY_DRIL_FREQUENCY_YEAR.getValue().equals(String.valueOf(e.getEmergencyDrilFrequencyType()))){
                        e.setEmergencyDrilTimeName(month+"月"+day+"日");
                    } else if (EmergencyDataTypeEnums.EMERGENCY_DRIL_FREQUENCY_DAY.getValue().equals(String.valueOf(e.getEmergencyDrilFrequencyType()))) {
                        e.setEmergencyDrilTimeName(year+"年"+month+"月"+day+"日");
                    }
                }
            });
        }
        return list;
    }

    public static void main(String[] args) {
        LocalDateTime localDateTime=DateUtils.of(new Date());
        int year=localDateTime.getYear();
        int month=localDateTime.getMonthValue();
        int day=localDateTime.getDayOfMonth();
        System.out.println(year+"年"+month+"月"+day+"日");
    }
}
