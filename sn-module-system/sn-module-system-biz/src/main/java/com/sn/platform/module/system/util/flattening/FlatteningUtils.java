package com.sn.platform.module.system.util.flattening;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.module.system.dal.dataobject.dept.DeptDO;
import com.sn.platform.module.system.dal.dataobject.tenant.TenantDO;
import com.sn.platform.module.system.enums.tenant.TenantTypeEnum;
import com.sn.platform.module.system.job.vo.DeptTemplateVO;
import com.sn.platform.module.system.job.vo.FrameworkInfoTemplateVO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 数据扁平化工具类
 * @date 2024/10/8
 */
@Component
public class FlatteningUtils {

    /**
     * 部门数据扁平化
     * @param infoList 部门树结构数据
     * @return 部门信息集合
     */
    public List<DeptDO> flatteningDeptInfo(List<DeptTemplateVO> infoList){
        List<DeptDO> deptList = new ArrayList<>();
        Optional.ofNullable(infoList)
                .ifPresent(
                        infos -> infos.stream().map(info -> getDeptList(info,"0",new ArrayList<>()))
                                .forEach(deptList::addAll)
                );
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
     * 飞企平台租户信息扁平化
     * @param info 租户树结构数据
     * @return 租户信息集合
     */
    public List<TenantDO> flatteningTenantInfo(FrameworkInfoTemplateVO info){
        List<TenantDO> tenantList = new ArrayList<>();
        return getTenantList(info, tenantList);
    }

    public List<TenantDO> getTenantList(FrameworkInfoTemplateVO info, List<TenantDO> tenantList){
        TenantDO tenantDO = new TenantDO();
        tenantDO.setName(info.getName());
        tenantDO.setType(info.getType());
        //根据类型处理：
        //如果是集团或运营公司侧，则将linkId作为本平台对应租户的第三方id -> 集团和园区侧的第三方id用于同步组织架构信息
        //如果是园区，则将id作为本平台对应租户的第三方id -> 园区侧的第三方id用于获取园区侧IOC报表数据
        if (TenantTypeEnum.COMPANY.getValue().equals(info.getType())){
            tenantDO.setThirdId(info.getLinkId());
        }else if (TenantTypeEnum.PARK.getValue().equals(info.getType())){
            tenantDO.setThirdId(info.getId());
        }
        tenantList.add(tenantDO);
        List<FrameworkInfoTemplateVO> childrenList = info.getChildren();
        if (CollUtil.isNotEmpty(childrenList)){
            for (FrameworkInfoTemplateVO children : childrenList){
                getTenantList(children, tenantList);
            }
        }
        return tenantList;
    }
}
