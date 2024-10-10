package com.sn.platform.module.system.util.flattening;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.system.dal.dataobject.dept.DeptDO;
import com.sn.platform.module.system.dal.dataobject.tenant.TenantDO;
import com.sn.platform.module.system.dal.mysql.dept.DeptMapper;
import com.sn.platform.module.system.job.vo.DeptTemplateVO;
import com.sn.platform.module.system.job.vo.FrameworkInfoTemplateVO;
import com.sn.platform.module.system.service.dept.DeptService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/10/8
 */
@Component
public class FlatteningUtils {

    /**
     * 部门数据扁平化
     * @param infoList 部门树结构数据
     * @return
     */
    public List<DeptDO> flatteningDeptInfo(List<DeptTemplateVO> infoList){
        List<DeptDO> deptList = new ArrayList<>();
        if (CollUtil.isNotEmpty(infoList)){
            infoList.forEach(
                    info -> {
                        List<DeptDO> tempDeptList = new ArrayList<>();
                        List<DeptDO> incrementDeptList = getDeptList(info, "0", tempDeptList);
                        deptList.addAll(incrementDeptList);
                    }
            );
        }
        return deptList;
    }

    public List<DeptDO> getDeptList(DeptTemplateVO info, String parentId, List<DeptDO> deptList){
        DeptDO deptDO = new DeptDO();
        deptDO.setId((long) Math.abs(info.getId().hashCode()));
        deptDO.setName(info.getLabel());
        if (StrUtil.equals(parentId,"0")){
            //顶级部门
            deptDO.setParentId(0L);
        }else{
            deptDO.setParentId((long) Math.abs(parentId.hashCode()));
        }
        deptList.add(deptDO);
        List<DeptTemplateVO> childrenList = info.getChildren();
        if (CollUtil.isNotEmpty(childrenList)){
            for (DeptTemplateVO children : childrenList){
                getDeptList(children, info.getId(), deptList);
            }
        }
        return deptList;
    }

    /**
     * 租户信息扁平化
     * @param info 租户树结构数据
     * @return
     */
    public List<TenantDO> flatteningTenantInfo(FrameworkInfoTemplateVO info){
        List<TenantDO> tenantList = new ArrayList<>();
        return getTenantList(info,info.getLinkId(), tenantList);
    }

    public List<TenantDO> getTenantList(FrameworkInfoTemplateVO info, String parentId, List<TenantDO> tenantList){
        TenantDO tenantDO = new TenantDO();
        BeanUtils.copyProperties(info,tenantDO);
        tenantDO.setParentId(parentId);
        tenantDO.setThirdId(info.getLinkId());
        tenantList.add(tenantDO);
        List<FrameworkInfoTemplateVO> childrenList = info.getChildren();
        if (CollUtil.isNotEmpty(childrenList)){
            for (FrameworkInfoTemplateVO children : childrenList){
                getTenantList(children, info.getId(), tenantList);
            }
        }
        return tenantList;
    }
}
