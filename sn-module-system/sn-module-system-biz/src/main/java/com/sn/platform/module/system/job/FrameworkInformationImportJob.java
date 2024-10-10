package com.sn.platform.module.system.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.system.config.FrameWorkConfigProperties;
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
import com.sn.platform.module.system.service.tenant.TenantService;
import com.sn.platform.module.system.util.flattening.FlatteningUtils;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 飞企架构信息导入job
 * @date 2024/9/29
 */
@Component
@Slf4j
public class FrameworkInformationImportJob {

    private static final String PREFIX_AUTH = "Bearer ";

    private static final String TOKEN_NAME = "Authorization";

    @Resource
    private FrameWorkConfigProperties frameWorkConfigProperties;

    @Resource
    private FrameWorkConfigProperties.Url urlProperties;

    @Resource
    private FrameWorkConfigProperties.User userProperties;

    @Resource
    private FlatteningUtils flatteningUtils;

    @Resource
    private TenantMapper tenantMapper;

    @Resource
    private TenantService tenantService;

    @Resource
    private DeptMapper deptMapper;

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private AdminUserMapper userMapper;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private UserRoleMapper userRoleMapper;

    /**
     * 获取集团信息job
     * 执行的cron : 0 0 0/1 * * ? 每隔1个小时执行一次
     */
    @XxlJob("importFrameworkInfoJob")
    public void importFrameworkInfoJob(){
        //1、根据集团code拿到集团第三方id
        String groupUrl = urlProperties.getBaseUrl()
                + StrUtil.format(urlProperties.getGroupUrl(),Map.of("code",frameWorkConfigProperties.getCode()));
        String groupRespBody = HttpUtil.createGet(groupUrl)
                .header(TOKEN_NAME, PREFIX_AUTH.concat(getTokenValue()))
                .execute()
                .body();
        GroupInfoRespVO groupInfoResp = JSONUtil.toBean(groupRespBody, GroupInfoRespVO.class);
        if (ObjectUtil.isNotEmpty(groupInfoResp) && ObjectUtil.isNotEmpty(groupInfoResp.getData())){
            GroupInfoVO groupInfo = groupInfoResp.getData();
            //拿到集团租户的第三方id->请求获取租户第三方id
            String tenantUrl = urlProperties.getBaseUrl()
                    + StrUtil.format(urlProperties.getTenantUrl(),Map.of("entId",groupInfo.getId()));
            String tenantRespBody = HttpUtil.createGet(tenantUrl)
                    .header(TOKEN_NAME, PREFIX_AUTH.concat(getTokenValue()))
                    .execute()
                    .body();
            FrameworkInfoRespVO frameworkInfoResp = JSONUtil.toBean(tenantRespBody, FrameworkInfoRespVO.class);
            if (ObjectUtil.isNotEmpty(frameworkInfoResp) && ObjectUtil.isNotEmpty(frameworkInfoResp.getData())){
                FrameworkInfoTemplateVO data = frameworkInfoResp.getData();
                //处理层级关系，拿到飞企平台所有租户信息
                List<TenantDO> newTenantList = flatteningUtils.flatteningTenantInfo(data);
                //查出当前sn平台所有租户信息
                List<TenantDO> tenantList = tenantService.getTenantList();
                //3、根据名字进行匹配更新
                newTenantList.forEach(
                        flyRiseTenant -> {
                            //根据名称校验
                            boolean exit = tenantList.stream().anyMatch(
                                    tenantDO -> tenantDO.getName().equals(flyRiseTenant.getName())
                            );
                            if (exit){
                                //租户存在->更新企业id
                                tenantMapper.update(flyRiseTenant,new LambdaQueryWrapperX<TenantDO>()
                                        .eq(TenantDO::getName,flyRiseTenant.getName())
                                );
                            }
                        }
                );
            }
        }
    }

    /**
     * 定时更新部门信息
     * 执行的cron : 0 0 0/1 * * ? 每隔1个小时执行一次
     */
    @XxlJob("importDeptInfoJob")
     public void importDeptInfoJob(){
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
                            String url = urlProperties.getBaseUrl()
                                    + StrUtil.format(urlProperties.getDeptUrl(), MapUtil.of("entId",tenant.getThirdId()));
                            String respBody = HttpUtil.createGet(url)
                                    .header(TOKEN_NAME, PREFIX_AUTH.concat(getTokenValue()))
                                    .execute()
                                    .body();
                            DeptInfoRespVO deptInfoResp = JSONUtil.toBean(respBody, DeptInfoRespVO.class);
                            //4、响应数据扁平化并处理父子关系
                            List<DeptDO> deptDOList = flatteningUtils.flatteningDeptInfo(deptInfoResp.getData());
                            //5、落库
                            deptMapper.insertOrUpdateBatch(deptDOList);

                        }
                );
    }


    /**
     * 定时更新角色信息
     * 执行的cron : 0 0 0/1 * * ? 每隔1个小时执行一次
     */
    @XxlJob("importRoleInfoJob")
    public void importRoleInfoJob(){
        //获取租户信息
        //1、获取所有租户信息
        List<TenantDO> tenantList = tenantService.getTenantList();
        if (CollUtil.isEmpty(tenantList)){
            //没有租户信息，不处理
            log.info("系统租户信息为空，不处理");
            return;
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
                            //3、根据租户第三方id查询角色信息-第一次查询需要拿到角色的总数，转换成页数，多次调用分页接口获取
                            //3.1 第一次查询
                            Map<String,Object> map = new HashMap<>();
                            map.put("tenantId",tenant.getThirdId());
                            map.put("page",1);
                            map.put("size",100);
                            String url = urlProperties.getBaseUrl()
                                    + StrUtil.format(urlProperties.getRoleUrl(),map);
                            String respBody = HttpUtil.createGet(url)
                                    .header(TOKEN_NAME, PREFIX_AUTH.concat(getTokenValue()))
                                    .execute()
                                    .body();
                            RoleInfoRespVO roleResp = JSONUtil.toBean(respBody, RoleInfoRespVO.class);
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
                                    Map<String,Object> variableMap = new HashMap<>();
                                    variableMap.put("tenantId",tenant.getThirdId());
                                    variableMap.put("page",totalPage);
                                    variableMap.put("size",pageSize);
                                    String tempUrl = urlProperties.getBaseUrl()
                                            + StrUtil.format(urlProperties.getRoleUrl(),variableMap);
                                    String tempRespBody = HttpUtil.createGet(tempUrl)
                                            .header(TOKEN_NAME, PREFIX_AUTH.concat(getTokenValue()))
                                            .execute()
                                            .body();
                                    RoleInfoRespVO tempRoleResp = JSONUtil.toBean(tempRespBody, RoleInfoRespVO.class);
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
                            roleMapper.insertOrUpdateBatch(newRoleList);
                        }
                );
    }

    /**
     * 定时更新用户信息
     * 执行的cron : 0 0 0/1 * * ? 每隔1个小时执行一次
     */
    @XxlJob("importUserInfoJob")
    public void importUserInfoJob(){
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
                            //3、根据租户第三方id查询用户信息
                            //3.1 第一次查询
                            HashMap<String, Object> map = new HashMap<>();
                            map.put("id",tenant.getThirdId());
                            map.put("type",tenant.getType());
                            map.put("page",1);
                            map.put("size",100);
                            String url = urlProperties.getBaseUrl()
                                    + StrUtil.format(urlProperties.getUserUrl(), map);
                            String respBody = HttpUtil.createGet(url)
                                    .header(TOKEN_NAME, PREFIX_AUTH.concat(getTokenValue()))
                                    .execute()
                                    .body();
                            UserInfoRespInfoVO userResp = JSONUtil.toBean(respBody, UserInfoRespInfoVO.class);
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
                                    Map<String,Object> variableMap = new HashMap<>();
                                    variableMap.put("id",tenant.getThirdId());
                                    variableMap.put("type",TenantTypeEnum.COMPANY.getValue());
                                    variableMap.put("page",totalPage);
                                    variableMap.put("size",pageSize);
                                    String tempUrl = urlProperties.getBaseUrl()
                                            + StrUtil.format(urlProperties.getUserUrl(),variableMap);
                                    String tempRespBody = HttpUtil.createGet(tempUrl)
                                            .header(TOKEN_NAME, PREFIX_AUTH.concat(getTokenValue()))
                                            .execute()
                                            .body();
                                    UserInfoRespInfoVO tempUserResp = JSONUtil.toBean(tempRespBody, UserInfoRespInfoVO.class);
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
                                //处理角色与用户的关系
                                disposeUserAndRoleRelation(updateUserList,totalUserList, tenant.getId());
                            }
                        }
                );
    }

    /**
     * 处理用户和角色关系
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

    private String getTokenValue(){
        return "6590cc2c-3aa8-4403-bfe7-93c348a70526";
    }

}
