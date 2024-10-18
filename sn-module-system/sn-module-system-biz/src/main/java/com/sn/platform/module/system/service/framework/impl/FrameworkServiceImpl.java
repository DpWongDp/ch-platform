package com.sn.platform.module.system.service.framework.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.system.config.FlyRiseFrameWorkProperties;
import com.sn.platform.module.system.dal.dataobject.dept.DeptDO;
import com.sn.platform.module.system.dal.dataobject.permission.RoleDO;
import com.sn.platform.module.system.dal.dataobject.permission.UserRoleDO;
import com.sn.platform.module.system.dal.dataobject.tenant.TenantDO;
import com.sn.platform.module.system.dal.dataobject.user.AdminUserDO;
import com.sn.platform.module.system.dal.mysql.dept.DeptMapper;
import com.sn.platform.module.system.dal.mysql.permission.RoleMapper;
import com.sn.platform.module.system.dal.mysql.permission.UserRoleMapper;
import com.sn.platform.module.system.dal.mysql.tenant.TenantMapper;
import com.sn.platform.module.system.dal.mysql.user.AdminUserMapper;
import com.sn.platform.module.system.enums.permission.DataScopeEnum;
import com.sn.platform.module.system.enums.permission.RoleTypeEnum;
import com.sn.platform.module.system.enums.tenant.TenantTypeEnum;
import com.sn.platform.module.system.job.vo.*;
import com.sn.platform.module.system.service.framework.FrameworkService;
import com.sn.platform.module.system.service.tenant.TenantService;
import com.sn.platform.module.system.util.flattening.FlatteningUtils;
import com.sn.platform.module.system.util.flyrise.FlyRiseUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 组织架构同步Service实现类
 * @date 2024/10/15
 */
@Service
@Slf4j
public class FrameworkServiceImpl implements FrameworkService {

    @Resource
    private FlyRiseUtils flyRiseUtils;

    @Resource
    private FlatteningUtils flatteningUtils;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private FlyRiseFrameWorkProperties.User userProperties;

    @Resource
    private TenantService tenantService;

    @Resource
    private TenantMapper tenantMapper;

    @Resource
    private DeptMapper deptMapper;

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private AdminUserMapper userMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Override
    public void importGroupInfo() {
        //1、根据集团code拿到集团第三方id
        GroupInfoRespVO groupInfoResp = flyRiseUtils.getGroupInfoByFlyRise();
        if (ObjectUtil.isNotEmpty(groupInfoResp) && ObjectUtil.isNotEmpty(groupInfoResp.getData())){
            GroupInfoVO groupInfo = groupInfoResp.getData();
            //2、拿到集团租户的第三方id->请求获取租户第三方id
            FrameworkInfoRespVO frameworkInfoResp = flyRiseUtils.getTenantInfoByFlyRise(groupInfo.getId());
            if (ObjectUtil.isNotEmpty(frameworkInfoResp) && ObjectUtil.isNotEmpty(frameworkInfoResp.getData())){
                FrameworkInfoTemplateVO data = frameworkInfoResp.getData();
                //3、处理层级关系，拿到飞企平台所有租户信息
                List<TenantDO> newTenantList = flatteningUtils.flatteningTenantInfo(data);
                //4、查出当前sn平台所有租户信息
                List<TenantDO> tenantList = tenantService.getTenantList();
                //5、根据名字进行匹配更新
                newTenantList.forEach(
                        flyRiseTenant -> {
                            //根据名称校验
                            boolean exit = tenantList.stream().anyMatch(
                                    tenantDO -> tenantDO.getName().equals(flyRiseTenant.getName())
                            );
                            if (exit){
                                //租户存在->更新  租户不存在即不处理
                                tenantMapper.update(flyRiseTenant,new LambdaQueryWrapperX<TenantDO>()
                                        .eq(TenantDO::getName,flyRiseTenant.getName())
                                );
                            }
                        }
                );
            }
        }
    }

    @Override
    public void importDeptInfo() {
        //1、获取所有租户信息
        List<TenantDO> tenantList = tenantService.getTenantList();
        if (CollUtil.isEmpty(tenantList)){
            //没有租户信息，不处理
            log.info("系统租户信息为空，不处理");
        }
        //只有集团和运营公司的租户需要更新部门信息
        tenantList.stream()
                .filter(
                        //目前飞企的架构设计中，只有运营公司有部门/角色/岗位/用户信息  -- 2024.10.10
//                        tenant -> TenantTypeEnum.GROUP.getValue().equals(tenant.getType())
//                                || TenantTypeEnum.COMPANY.getValue().equals(tenant.getType())
                        tenant -> TenantTypeEnum.COMPANY.getValue().equals(tenant.getType())
                )
                .collect(Collectors.toList())
                .forEach(
                        tenant -> {
                            //2、设置当前租户
                            TenantContextHolder.setTenantId(tenant.getId());
                            TenantContextHolder.setIgnore(false);
                            //3、根据租户第三方id查询部门信息
                            DeptInfoRespVO deptInfoResp = flyRiseUtils.getDeptInfoByFlyRise(tenant.getThirdId());
                            //4、响应数据扁平化并处理父子关系
                            List<DeptDO> deptDOList = flatteningUtils.flatteningDeptInfo(deptInfoResp.getData());
                            //5、落库
                            List<DeptDO> oldDeptDOList = deptMapper.selectList();
                            List<DeptDO> insertDeptList = new ArrayList<>();
                            List<DeptDO> updateDeptList = new ArrayList<>();
                            deptDOList.forEach(
                                    deptDO -> {
                                        //根据id匹配
                                        DeptDO tempOldDept = oldDeptDOList.stream()
                                                .filter(oldDept -> NumberUtil.equals(oldDept.getId(), deptDO.getId()))
                                                .findFirst()
                                                .orElse(null);
                                        if (ObjectUtil.isNotNull(tempOldDept)){
                                            //更新
                                            updateDeptList.add(deptDO);
                                        }else {
                                            //新增
                                            insertDeptList.add(deptDO);
                                        }
                                    }
                            );
                            if (CollUtil.isNotEmpty(insertDeptList)){
                                deptMapper.insertBatch(insertDeptList);
                            }
                            if (CollUtil.isNotEmpty(updateDeptList)){
                                deptMapper.updateBatch(updateDeptList);
                            }
                        }
                );
    }

    @Override
    public void importRoleInfo() {
        //获取租户信息
        //1、获取所有租户信息
        List<TenantDO> tenantList = tenantService.getTenantList();
        if (CollUtil.isEmpty(tenantList)){
            //没有租户信息，不处理
            log.info("系统租户信息为空，不处理");
            return;
        }
        //只有集团和运营公司的租户需要更新角色信息
        tenantList.stream()
                .filter(
                        //目前飞企的架构设计中，只有运营公司有部门/角色/岗位/用户信息  -- 2024.10.10
//                        tenant -> TenantTypeEnum.GROUP.getValue().equals(tenant.getType())
//                                || TenantTypeEnum.COMPANY.getValue().equals(tenant.getType())
                        tenant -> TenantTypeEnum.COMPANY.getValue().equals(tenant.getType())
                )
                .collect(Collectors.toList())
                .forEach(
                        tenant -> {
                            //2、设置当前租户
                            TenantContextHolder.setTenantId(tenant.getId());
                            TenantContextHolder.setIgnore(false);
                            //3、根据租户第三方id查询角色信息-第一次查询需要拿到角色的总数，转换成页数，多次调用分页接口获取
                            //3.1 第一次查询
                            RoleInfoRespVO roleResp = flyRiseUtils.getRoleInfoByFlyRise(tenant.getThirdId(), 1, 100);
                            if (ObjectUtil.isEmpty(roleResp.getData()) || CollUtil.isEmpty(roleResp.getData().getRecords())){
                                //当前租户没有角色信息，跳过
                                log.info("当前租户:{}，没有角色信息，不处理",tenant.getName());
                                return;
                            }
                            List<RoleRecordVO> recordList = roleResp.getData().getRecords();
                            List<RoleRecordVO> totalRole = new ArrayList<>(recordList);
                            //3.2 判断是否需要多次查询
                            Integer total = roleResp.getData().getTotal();
                            Integer pageSize = roleResp.getData().getSize();
                            int totalPage = NumberUtil
                                    .div(
                                            new BigDecimal(total),
                                            new BigDecimal(roleResp.getData().getSize()),
                                            0,
                                            RoundingMode.CEILING
                                    ).intValue();
                            if (totalPage > 1){
                                for (int i = 2; i <= totalPage; i++){
                                    RoleInfoRespVO tempRoleResp = flyRiseUtils.getRoleInfoByFlyRise(tenant.getThirdId(), i, pageSize);
                                    if (ObjectUtil.isEmpty(roleResp.getData()) || CollUtil.isEmpty(roleResp.getData().getRecords())){
                                        //当前租户没有角色信息，跳过
                                        log.info("当前租户:{}，没有角色信息，不处理",tenant.getName());
                                        return;
                                    }
                                    List<RoleRecordVO> tempRoleList = tempRoleResp.getData().getRecords();
                                    totalRole.addAll(tempRoleList);
                                }
                            }
                            //4、数据转换-只需要存角色名称、角色标识（角色权限字符串）、显示顺序、状态、类型（2）、数据范围（1）、
                            List<RoleDO> newRoleList = totalRole.stream()
                                    .map(
                                            roleRecord ->
                                            {
                                                RoleDO roleDO = new RoleDO()
                                                        .setId((long)Math.abs(roleRecord.getRoleId().hashCode()))
                                                        .setName(roleRecord.getRoleName())
                                                        .setType(ObjectUtil.defaultIfNull(null, RoleTypeEnum.CUSTOM.getType()))
                                                        .setStatus(CommonStatusEnum.ENABLE.getStatus())
                                                        .setDataScope(DataScopeEnum.ALL.getScope())
                                                        .setSort(roleRecord.getRoleSort());
                                                roleDO.setTenantId(tenant.getId());
                                                return roleDO;
                                            }
                                    )
                                    .collect(Collectors.toList());
                            //5、落库
                            List<RoleDO> oldRoleList = roleMapper.selectList();
                            List<RoleDO> insertRoleList = new ArrayList<>();
                            List<RoleDO> updateRoleList = new ArrayList<>();
                            newRoleList.forEach(
                                    roleDO -> {
                                        //根据id匹配
                                        RoleDO tempOldRole = oldRoleList.stream()
                                                .filter(oldRole -> NumberUtil.equals(oldRole.getId(), roleDO.getId()))
                                                .findFirst()
                                                .orElse(null);
                                        if (ObjectUtil.isNotNull(tempOldRole)){
                                            //更新
                                            updateRoleList.add(roleDO);
                                        }else {
                                            //新增
                                            insertRoleList.add(roleDO);
                                        }
                                    }
                            );
                            if (CollUtil.isNotEmpty(insertRoleList)){
                                roleMapper.insertBatch(insertRoleList);
                            }
                            if (CollUtil.isNotEmpty(updateRoleList)){
                                roleMapper.updateBatch(updateRoleList);
                            }
                        }
                );
    }

    @Override
    public void importUserInfo() {
        //1、获取所有租户信息
        List<TenantDO> tenantList = tenantService.getTenantList();
        if (CollUtil.isEmpty(tenantList)){
            //没有租户信息，不处理
            log.info("系统租户信息为空，不处理");
        }
        //只有集团和运营公司的租户需要更新用户信息
        tenantList.stream()
                .filter(
                        //目前飞企的架构设计中，只有运营公司有部门/角色/岗位/用户信息  -- 2024.10.10
//                        tenant -> TenantTypeEnum.GROUP.getValue().equals(tenant.getType())
//                                || TenantTypeEnum.COMPANY.getValue().equals(tenant.getType())
                        tenant -> TenantTypeEnum.COMPANY.getValue().equals(tenant.getType())
                )
                .collect(Collectors.toList())
                .forEach(
                        tenant -> {
                            //2、设置当前租户
                            TenantContextHolder.setTenantId(tenant.getId());
                            TenantContextHolder.setIgnore(false);
                            //3、根据租户第三方id查询用户信息
                            //3.1 第一次查询
                            UserInfoRespInfoVO userResp = flyRiseUtils.getUserInfoByFlyRise(tenant, 1, 100);
                            if (ObjectUtil.isEmpty(userResp.getData()) || CollUtil.isEmpty(userResp.getData().getRecords())){
                                //当前租户没有角色信息，跳过
                                log.info("当前租户:{}，没有角色信息，不处理",tenant.getName());
                                return;
                            }
                            List<UserRecordVO> recordList = userResp.getData().getRecords();
                            List<UserRecordVO> totalUserList = new ArrayList<>(recordList);
                            //3.2 判断是否需要多次查询
                            Integer total = userResp.getData().getTotal();
                            Integer pageSize = userResp.getData().getSize();
                            int totalPage = NumberUtil
                                    .div(
                                            new BigDecimal(total),
                                            new BigDecimal(userResp.getData().getSize()),
                                            0,
                                            RoundingMode.CEILING
                                    ).intValue();
                            if (totalPage > 1){
                                for (int i = 2; i <= totalPage; i++){
                                    UserInfoRespInfoVO tempUserResp = flyRiseUtils.getUserInfoByFlyRise(tenant, i, pageSize);
                                    if (ObjectUtil.isEmpty(userResp.getData()) || CollUtil.isEmpty(userResp.getData().getRecords())){
                                        //当前租户没有角色信息，跳过
                                        log.info("当前租户:{}，没有角色信息，不处理",tenant.getName());
                                        return;
                                    }
                                    List<UserRecordVO> tempUserList = tempUserResp.getData().getRecords();
                                    totalUserList.addAll(tempUserList);
                                }
                            }
                            //4、数据处理
                            List<AdminUserDO> newUserList = totalUserList.stream().map(
                                    userRecord -> {
                                        AdminUserDO user = new AdminUserDO()
                                                //唯一标识是电话号码，所以使用电话号码作为本系统的username
                                                .setUsername(userRecord.getStaffPhone())
                                                .setPassword(passwordEncoder.encode(userProperties.getDefaultPassword()))
                                                .setNickname(userRecord.getStaffName())
                                                .setEmail(userRecord.getStaffEmail())
                                                .setMobile(userRecord.getStaffPhone());
                                        user.setTenantId(tenant.getId());
                                        if (StrUtil.isNotBlank(userRecord.getStaffDeptId())){
                                            user.setDeptId((long) Math.abs(userRecord.getStaffDeptId().hashCode()));
                                        }
                                        if (StrUtil.isNotBlank(userRecord.getStaffPostId())){
                                            user.setPostIds(Set.of((long) Math.abs(userRecord.getStaffPostId().hashCode())));
                                        }
                                        return user;
                                    }
                            ).collect(Collectors.toList());
                            //5、落库
                            //5.1 全表查一遍
                            List<AdminUserDO> oldUserList = userMapper.selectList(AdminUserDO::getTenantId, tenant.getId());
                            //5.2 根据手机号判断是需要更新还是需要新增
                            List<AdminUserDO> insertUserList = new ArrayList<>();
                            List<AdminUserDO> updateUserList = new ArrayList<>();
                            for (AdminUserDO newUser : newUserList){
                                //是否是需要更新的记录
                                boolean flag = false;
                                for (AdminUserDO oldUser : oldUserList){
                                    //根据电话号码校验
                                    if (StrUtil.equals(oldUser.getMobile(),newUser.getMobile())){
                                        //已存在的用户记录，待更新
                                        updateUserList.add(newUser);
                                        flag = true;
                                    }
                                }
                                if (!flag){
                                    insertUserList.add(newUser);
                                }
                            }
                            if (CollUtil.isNotEmpty(insertUserList)){
                                userMapper.insertBatch(insertUserList);
                                //处理角色与用户的关系
                                disposeUserAndRoleRelation(insertUserList,totalUserList,tenant.getId());
                            }
                            if (CollUtil.isNotEmpty(updateUserList)){
                                userMapper.updateBatch(updateUserList);
                            }
                        }
                );
    }

    /**
     * 处理用户和角色关系 只有新增用户的时候才需要绑定用户角色关系
     * 如果当前新增的用户没有绑定角色关系，默认给一个系统管理员角色
     * @param userList 用户列表
     * @param userRecordList 用户记录列表
     * @param tenantId 租户id
     */
    private void disposeUserAndRoleRelation(List<AdminUserDO> userList, List<UserRecordVO> userRecordList, Long tenantId){
        if (CollUtil.isNotEmpty(userList)){
            userList.forEach(
                    user -> {
                        UserRecordVO userRecord = userRecordList.stream()
                                .filter(record -> StrUtil.equals(user.getMobile(), record.getStaffPhone()))
                                .findFirst()
                                .orElse(null);
                        if (ObjectUtil.isNull(userRecord)){
                            return;
                        }
                        List<UserRoleDO> insertUserRoleList = new ArrayList<>();
                        if (CollUtil.isNotEmpty(userRecord.getRoleIds())){
                            //当前用户有绑定角色
                            List<String> roleIdList = userRecord.getRoleIds();
                            //处理角色id
                            List<Long> convertRoleIdList = roleIdList.stream()
                                    .map(id -> (long) Math.abs(id.hashCode()))
                                    .collect(Collectors.toList());
                            //查询当前租户下，当前用户的用户角色绑定关系
                            List<UserRoleDO> userRoleList = userRoleMapper.selectList(
                                    UserRoleDO::getTenantId, tenantId, UserRoleDO::getUserId, user.getId()
                            );
                            if (CollUtil.isNotEmpty(userRecordList)){
                                List<Long> oldRoleIdList = userRoleList.stream()
                                        .map(UserRoleDO::getRoleId)
                                        .collect(Collectors.toList());
                                //处理出待新增的用户角色关系
                                List<Long> insertIdList = convertRoleIdList.stream()
                                        .filter(id -> !oldRoleIdList.contains(id))
                                        .collect(Collectors.toList());
                                List<UserRoleDO> collect = insertIdList.stream().map(
                                        roleId -> new UserRoleDO()
                                                .setUserId(user.getId())
                                                .setRoleId(roleId)
                                ).collect(Collectors.toList());
                                insertUserRoleList.addAll(collect);
                            }
                        }else{
                            //没有绑定角色就给一个默认角色
                            RoleDO defaultRole = roleMapper.selectOne(
                                    RoleDO::getTenantId, tenantId,
                                    RoleDO::getType, RoleTypeEnum.SYSTEM.getType()
                            );
                            UserRoleDO userRoleDO = new UserRoleDO()
                                    .setUserId(user.getId())
                                    .setRoleId(defaultRole.getId());
                            insertUserRoleList.add(userRoleDO);
                        }
                        //批量新增用户角色关系
                        userRoleMapper.insertBatch(insertUserRoleList);
                    }
            );
        }

    }
}
