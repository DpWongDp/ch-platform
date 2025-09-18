package com.sn.platform.module.system.api.user;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.sn.platform.framework.common.enums.CommonStatusEnum;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.object.BeanUtils;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import com.sn.platform.module.system.convert.user.UserConvert;
import com.sn.platform.module.system.dal.dataobject.dept.DeptDO;
import com.sn.platform.module.system.dal.dataobject.user.AdminUserDO;
import com.sn.platform.module.system.service.dept.DeptService;
import com.sn.platform.module.system.service.permission.PermissionService;
import com.sn.platform.module.system.service.user.AdminUserService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static com.sn.platform.framework.common.pojo.CommonResult.success;
import static com.sn.platform.framework.common.util.collection.CollectionUtils.convertSet;

@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class AdminUserApiImpl implements AdminUserApi {

    @Resource
    private AdminUserService userService;
    @Resource
    private DeptService deptService;
    @Resource
    private PermissionService permissionService;

    @Override
    public CommonResult<AdminUserRespDTO> getUser(Long id) {
        AdminUserDO user = userService.getUser(id);
        return success(BeanUtils.toBean(user, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListBySubordinate(Long id) {
        // 1.1 获取用户负责的部门
        AdminUserDO user = userService.getUser(id);
        if (user == null) {
            return success(Collections.emptyList());
        }
        ArrayList<Long> deptIds = new ArrayList<>();
        DeptDO dept = deptService.getDept(user.getDeptId());
        if (dept == null) {
            return success(Collections.emptyList());
        }
        if (ObjUtil.notEqual(dept.getLeaderUserId(), id)) { // 校验为负责人
            return success(Collections.emptyList());
        }
        deptIds.add(dept.getId());
        // 1.2 获取所有子部门
        List<DeptDO> childDeptList = deptService.getChildDeptList(dept.getId());
        if (CollUtil.isNotEmpty(childDeptList)) {
            deptIds.addAll(convertSet(childDeptList, DeptDO::getId));
        }

        // 2. 获取部门对应的用户信息
        List<AdminUserDO> users = userService.getUserListByDeptIds(deptIds);
        users.removeIf(item -> ObjUtil.equal(item.getId(), id)); // 排除自己
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserList(Collection<Long> ids) {
        List<AdminUserDO> users = userService.getUserList(ids);
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListByDeptIds(Collection<Long> deptIds) {
        List<AdminUserDO> users = userService.getUserListByDeptIds(deptIds);
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<List<AdminUserRespDTO>> getUserListByPostIds(Collection<Long> postIds) {
        List<AdminUserDO> users = userService.getUserListByPostIds(postIds);
        return success(BeanUtils.toBean(users, AdminUserRespDTO.class));
    }

    @Override
    public CommonResult<Boolean> validateUserList(Collection<Long> ids) {
        userService.validateUserList(ids);
        return success(true);
    }

    @Override
    public CommonResult<List<Long>> getIdFromCheck(String... permissions) {
        List<AdminUserDO> users = userService.getUserListByStatus(CommonStatusEnum.ENABLE.getStatus(), null);
        List<Long> re = new ArrayList<>();
        for (AdminUserDO user : users) {
            boolean b = permissionService.hasAnyPermissions(user.getId(), permissions);
            if (b) {
                re.add(user.getId());
            }
        }
        return success(re);
    }

    @Override
    public CommonResult<AdminUserRespDTO> getFromName(String userName) {
        AdminUserDO re =  userService.getFromName(userName);
        return success(UserConvert.INSTANCE.convert4(re));
    }

    @Override
    public CommonResult<AdminUserRespDTO> getFromNickName(String nickName) {
        List<AdminUserDO> re =  userService.getUserListByNickname(nickName);
        if (re.size() > 0) {
            return success(UserConvert.INSTANCE.convert4(re.get(0)));
        }
        return success(new AdminUserRespDTO());
    }

    @Override
    public CommonResult<AdminUserRespDTO> getProcessUser() {
        return success(UserConvert.INSTANCE.convert4(userService.getProcessUser()));
    }

    @Override
    public CommonResult<AdminUserRespDTO> getProcessUserWithOutDpm() {
        return success(UserConvert.INSTANCE.convert4(userService.getProcessUserWithOutDpm()));
    }
}
