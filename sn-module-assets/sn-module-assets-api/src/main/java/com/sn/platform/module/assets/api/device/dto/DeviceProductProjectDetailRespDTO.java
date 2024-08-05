package com.sn.platform.module.assets.api.device.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author ZHH
 * @description 工艺工程详细计划请求参数类
 * @date 2024/6/13 9:49
 */
@Getter
@Setter
public class DeviceProductProjectDetailRespDTO {
    /**
     * 计划明细id
     */
    private String id;
    /**
     * 工程编码
     */
    private String code;
    /**
     * 工程名称
     */
    private String name;
    /**
     * 施工计划ID
     */
    private String constructionPlanId;
    /**
     * 计划编号
     */
    private String planDetailCode;
    /**
     * 计划名称
     */
    private String planDetailName;
    /**
     * 工程种类
     */
    private String projectCategoryCode;
    /**
     * 经营订单编号
     */
    private String orderCode;
    /**
     * 经营订单名称
     */
    private String orderName;
    /**
     * 计划状态， 枚举值有：未派工、已派工、已开始、已完成
     */
    private String status;

    /**
     * 工程ID
     */
    private String projectId;
    /**
     * 工程机位id
     */
    private String projectSeatId;
    /**
     * 机位ID
     */
    private String seatId;
    /**
     * 机位号
     */
    private String seatCode;
    /**
     * 管段ID
     */
    private String pipeId;
    /**
     * 管段号
     */
    private String pipeCode;
    /**
     * 管节ID
     */
    private String pipeJointId;
    /**
     * 管节号
     */
    private String pipeJointCode;
    /**
     * 机位排序
     */
    private Integer projectSeatSort;
    /**
     *工序ID
     */
    private String projectTechnologyId;
    /**
     *工序名称
     */
    private String projectTechnology;
    /**
     *关联设备id
     */
    private String correlationDeviceId;
    /**
     *计划开始时间
     */
    private long startTime;
    /**
     *计划完成时间
     */
    private long endTime;
    /**
     *周期
     */
    private Integer cycle;
    /**
     *责任部门ID
     */
    private String responsibleDeptId;
    /**
     *责任部门名称
     */
    private String responsibleDept;
    /**
     *协助部门ID
     */
    private String assistDeptId;
    /**
     *协助部门名称
     */
    private String assistDept;
    /**
     *备注
     */
    private String remark;
    /**
     *派工责任部门
     */
    private String respDept;

    /**
     *派工指定用户ID
     */
    private String respId;
    /**
     *派工指定用户名称
     */
    private String respUserName;
    /**
     *派工时间
     */
    private long respTime;
    /**
     *派工开始时间
     */
    private long respStartTime;
    /**
     *派工结束时间
     */
    private long respEndTime;
    /**
     *主物量编码
     */
    private String mainVolumeFlag;

    /**
     *创建时间
     */
    private long createdTime;
    /**
     *修改时间
     */
    private long updatedTime;
    /**
     *设备列表
     */
    private List<DeviceProjectDetailDeviceRespDTO> deviceList;
    /**
     *物量列表
     */
    private List<DeviceVolumeRespDTO> volumeList;
    /**
     *页码
     */
    private Integer pageNum;
    /**
     *页码大小
     */
    private Integer pageSize;

    /**
     *大小
     */
    private Integer size;
    /**
     *开始下标
     */
    private Integer startRow;
    /**
     *结束下标
     */
    private Integer endRow;
    /**
     *总页数
     */
    private Integer pages;
}
