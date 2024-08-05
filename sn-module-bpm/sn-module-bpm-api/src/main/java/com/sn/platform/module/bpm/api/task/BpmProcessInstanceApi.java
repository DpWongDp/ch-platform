package com.sn.platform.module.bpm.api.task;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.bpm.api.task.dto.*;
import com.sn.platform.module.bpm.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

/**
 * 流程实例 Api 接口
 *
 * @author ""
 */
@FeignClient(name = ApiConstants.NAME) // ① @FeignClient 注解
@Tag(name = "RPC 服务 - 创建流程") // ② Swagger 接口文档
public interface BpmProcessInstanceApi {
    String PREFIX = ApiConstants.PREFIX + "/process";
    /**
     * 创建流程实例（提供给内部）
     *
     * @param userId 用户编号
     * @param reqDTO 创建信息
     * @return 实例的编号
     */
    @PostMapping(PREFIX + "/create")
    @Operation(summary = "创建流程实例")
    String createProcessInstance(@RequestParam("userId") Long userId,
                                 @Valid @RequestParam("reqDTO") BpmProcessInstanceCreateReqDTO reqDTO);

    /**
     * 查询已办流程
     * @param pageReqDTO 分页查询已办流程参数
     * @return {@link PageResult<BpmTaskDonePageItemRespDTO>} 已办流程分页记录
     */
    @PostMapping(PREFIX + "/getDoneTaskPage") // ③ Spring MVC 接口注解
    @Operation(summary = "查询已办流程")  // ② Swagger 接口文档
    CommonResult <PageResult<BpmTaskDonePageItemRespDTO>> getDoneTaskPage(@RequestBody BpmTaskDonePageReqDTO pageReqDTO);

    /**
     *  查询待办流程
     * @param pageReqDTO 分页查询已办流程参数
     * @return {@link PageResult<BpmTaskTodoPageItemRespDTO>} 待办流程分页记录
     */
    @PostMapping(PREFIX + "/getTodoTaskPage") // ③ Spring MVC 接口注解
    @Operation(summary = "查询待办流程")  // ② Swagger 接口文档
    CommonResult <PageResult<BpmTaskTodoPageItemRespDTO>> getTodoTaskPage(@RequestBody BpmTaskTodoPageReqDTO pageReqDTO);

    /**
     * 获取所有已经发布的流程实例
     * @param id 流程ID
     * @return {@link BpmProcessInstanceRespDTO} 实例信息
     */
    @GetMapping(PREFIX + "/get")
    @Operation(summary = "获取工作流中的实例信息", description = "供业务方进行调用")
    CommonResult<BpmProcessInstanceRespDTO> getMyProcessInstance(@Valid @RequestParam("id") String id);
}
