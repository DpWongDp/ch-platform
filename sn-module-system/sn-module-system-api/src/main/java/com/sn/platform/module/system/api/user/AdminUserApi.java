package com.sn.platform.module.system.api.user;

import cn.hutool.core.convert.Convert;
import com.fhs.core.trans.anno.AutoTrans;
import com.fhs.trans.service.AutoTransable;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.collection.CollectionUtils;
import com.sn.platform.module.system.api.user.dto.AdminUserRespDTO;
import com.sn.platform.module.system.enums.ApiConstants;
import feign.FeignIgnore;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.sn.platform.module.system.api.user.AdminUserApi.PREFIX;

@FeignClient(name = ApiConstants.NAME) // TODO 芋艿：fallbackFactory =
@Tag(name = "RPC 服务 - 管理员用户")
@AutoTrans(namespace = PREFIX, fields = {"nickname"})
public interface AdminUserApi extends AutoTransable<AdminUserRespDTO> {

    String PREFIX = ApiConstants.PREFIX + "/user";

    @GetMapping(PREFIX + "/get")
    @Operation(summary = "通过用户 ID 查询用户")
    @Parameter(name = "id", description = "用户编号", example = "1", required = true)
    CommonResult<AdminUserRespDTO> getUser(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/list-by-subordinate")
    @Operation(summary = "通过用户 ID 查询用户下属")
    @Parameter(name = "id", description = "用户编号", example = "1", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserListBySubordinate(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/list")
    @Operation(summary = "通过用户 ID 查询用户们")
    @Parameter(name = "ids", description = "部门编号数组", example = "1,2", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserList(@RequestParam("ids") Collection<Long> ids);

    @GetMapping(PREFIX + "/list-by-dept-id")
    @Operation(summary = "获得指定部门的用户数组")
    @Parameter(name = "deptIds", description = "部门编号数组", example = "1,2", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserListByDeptIds(@RequestParam("deptIds") Collection<Long> deptIds);

    @GetMapping(PREFIX + "/list-by-post-id")
    @Operation(summary = "获得指定岗位的用户数组")
    @Parameter(name = "postIds", description = "岗位编号数组", example = "2,3", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserListByPostIds(@RequestParam("postIds") Collection<Long> postIds);

    /**
     * 获得用户 Map
     *
     * @param ids 用户编号数组
     * @return 用户 Map
     */
    default Map<Long, AdminUserRespDTO> getUserMap(Collection<Long> ids) {
        List<AdminUserRespDTO> users = getUserList(ids).getCheckedData();
        return CollectionUtils.convertMap(users, AdminUserRespDTO::getId);
    }

    /**
     * 校验用户是否有效。如下情况，视为无效：
     * 1. 用户编号不存在
     * 2. 用户被禁用
     *
     * @param id 用户编号
     */
    default void validateUser(Long id) {
        validateUserList(Collections.singleton(id));
    }

    @GetMapping(PREFIX + "/valid")
    @Operation(summary = "校验用户们是否有效")
    @Parameter(name = "ids", description = "用户编号数组", example = "3,5", required = true)
    CommonResult<Boolean> validateUserList(@RequestParam("ids") Collection<Long> ids);

    @Override
    @FeignIgnore
    default List<AdminUserRespDTO> selectByIds(List<?> ids) {
        return getUserList(Convert.toList(Long.class, ids)).getCheckedData();
    }

    @Override
    @FeignIgnore
    default AdminUserRespDTO selectById(Object id) {
        return getUser(Convert.toLong(id)).getCheckedData();
    }
    /**
     * 查询权限符合用户Id
     * @param permissions 权限标识
     * @return {@link CommonResult<List<Long>>} 用户Ids
     * @author ZHH
     */
    @GetMapping(PREFIX + "/getIdFromCheck")
    @Operation(summary = "查询权限符合用户Ids")
    @Parameter(name = "permissions", description = "权限", example = "read,write", required = true)
    CommonResult<List<Long>> getIdFromCheck(@RequestParam("permissions") String... permissions);

    /**
     * 查询用户名称相同用户
     * @param userName 用户名称
     * @return {@link CommonResult<List<Long>>} 用户Ids
     * @author ZHH
     */
    @GetMapping(PREFIX + "/getFromName")
    @Operation(summary = "查询用户名称相同用户")
    @Parameter(name = "userName", description = "名字", example = "read,write", required = true)
    CommonResult<AdminUserRespDTO> getFromName(@RequestParam("userName") String userName);

    /**
     * 查询用户昵称相同用户
     * @param nickName 用户昵称
     * @return {@link CommonResult<List<Long>>} 用户Ids
     * @author ZHH
     */
    @GetMapping(PREFIX + "/getFromNickName")
    @Operation(summary = "查询用户昵称相同用户")
    @Parameter(name = "nickName", description = "名字", example = "read,write", required = true)
    CommonResult<AdminUserRespDTO> getFromNickName(@RequestParam("nickName") String nickName);

    /**
     * 查询流程默认发起人
     * @return 未登录状态下的流程默认发起人
     */
    @GetMapping(PREFIX + "/get-process-user")
    @Operation(summary = "查询流程默认发起人")
    CommonResult<AdminUserRespDTO> getProcessUser();

    /**
     * 查询流程默认发起人（过滤数据权限）
     * @return 未登录状态下的流程默认发起人
     */
    @GetMapping(PREFIX + "/get-process-user-without-dpm")
    @Operation(summary = "查询流程默认发起人")
    CommonResult<AdminUserRespDTO> getProcessUserWithOutDpm();
}
