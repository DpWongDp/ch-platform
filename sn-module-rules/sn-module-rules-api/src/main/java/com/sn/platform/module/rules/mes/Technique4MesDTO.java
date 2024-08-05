package com.sn.platform.module.rules.mes;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

/**
 * <h1>MES 返回的工艺参数 DTO</h1>
 *
 * @author laona
 * @since 2024/3/25
 */
@Getter
@Setter
public class Technique4MesDTO implements Serializable {
    /**
     * 工程编号
     */
    private String code;
    /**
     * 工程名称
     */
    private String name;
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
     * 计划编号
     */
    private String planDetailCode;
    /**
     * 计划名称
     */
    private String planDetailName;
    /**
     * 计划审核状态
     */
    private String approvalStatus;
    /**
     * 计划执行状态
     */
    private String planDetailStatus;
    /**
     * 机位号
     */
    private String seatCode;
    /**
     * 管段号
     */
    private String pipeCode;
    /**
     * 管节号
     */
    private String pipeJointCode;
    /**
     * 关联工序
     */
    private String projectTechnology;
    /**
     * 关联设备id（多个）
     */
    private String correlationDeviceId;
    /**
     * 关联设备名称（多个）
     */
    private String correlationDeviceName;
    /**
     * 设备列表
     */
    private List<TechniqueDevice4MesDTO> deviceList;
    /**
     * 计划开始日期
     */
    private String startTime;
    /**
     * 计划完成日期
     */
    private String endTime;
    /**
     * 实际开始日期
     */
    private String respStartTime;
    /**
     * 实际完成日期
     */
    private String respEndTime;
    /**
     * 周期（天）
     */
    private Integer cycle;
    /**
     * 责任人
     */
    private String respUserName;
    /**
     * 责任部门
     */
    private String responsibleDept;
    /**
     * 物量列表
     */
    private List<TechniqueDeviceVolume4MesDTO> volumeList;
    /**
     * 主物量名称
     */
    private String mainVolumeFlag;
}
