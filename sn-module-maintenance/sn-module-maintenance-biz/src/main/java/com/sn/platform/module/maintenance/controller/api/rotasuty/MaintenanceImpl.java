package com.sn.platform.module.maintenance.controller.api.rotasuty;

import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.maintenance.api.rotaduty.MaintenanceApi;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyReqDTO;
import com.sn.platform.module.maintenance.api.rotaduty.dto.RotaDutyRespDTO;
import com.sn.platform.module.maintenance.controller.admin.rotaduty.vo.RotaDutyExportReqVO;
import com.sn.platform.module.maintenance.convert.rotaduty.RotaDutyConvert;
import com.sn.platform.module.maintenance.dal.dataobject.rotaduty.RotaDutyDO;
import com.sn.platform.module.maintenance.service.rotaduty.RotaDutyService;
import com.sn.platform.module.system.api.dept.DeptApi;
import com.sn.platform.module.system.api.dept.dto.DeptRespDTO;
import com.sn.platform.module.system.api.user.AdminUserApi;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;

/**
 * @author ZHH
 * @description api实现类
 * @date 2023/11/28 10:34
 */
@RestController
@Validated
public class MaintenanceImpl implements MaintenanceApi {

    @Resource
    private RotaDutyService rotaDutyService;
    @Autowired
    private AdminUserApi userApi;

    @Autowired
    private DeptApi deptApi;

    @Override
    public CommonResult<List<RotaDutyRespDTO>> findList(RotaDutyReqDTO reqVO) {
        RotaDutyExportReqVO exportReqVO = new RotaDutyExportReqVO();
        BeanUtils.copyProperties(reqVO, exportReqVO);
        List<RotaDutyDO> list = rotaDutyService.getRotaDutyList(exportReqVO);
        if (list.size() > 0) {
            list = convertList(list);
        }
        return success(RotaDutyConvert.INSTANCE.convertListDTO(list));
    }
    public List<RotaDutyDO> convertList(List<RotaDutyDO> list){
        if(ObjectUtil.isNotEmpty(list)){
            if (list.size()>0){
                list.forEach(r->{
                    CommonResult<AdminUserRespDTO> result = userApi.getUser(r.getDutyUser());
                    if (ObjectUtil.isNotEmpty(result.getData())){
                        r.setDutyUserNumber(result.getData().getMobile());
                        r.setDutyUserName(result.getData().getNickname());
                        CommonResult<DeptRespDTO> dCommonResult=deptApi.getDept(result.getData().getDeptId());
                        if (ObjectUtil.isNotEmpty(dCommonResult.getData())){
                            r.setDutyUserDepartment(dCommonResult.getData().getName());
                        }
                    }
                });
            }
        }
        return list;
    }
}
