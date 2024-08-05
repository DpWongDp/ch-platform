package com.sn.platform.module.security.controller.admin.facegroup.vo;

import com.sn.platform.framework.mybatis.core.dataobject.BaseDO;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @Author ZhangHH
 * @date 2023/1/6 14:07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FaceGroupDeployVO extends BaseDO {

    private static final long serialVersionUID = 4661035365105022195L;

    /**
     * 布控名称
     */
    @Schema(description = "布控名称")
    private String name;

    /**
     * 任务类型
     */
    @Schema(description = "任务类型")
    private String taskType;

    /**
     * 识别计划模式：黑名单/白名单
     */
    @Schema(description = "识别计划模式：黑名单/白名单   布控 黑名单组   人机 白名单")
    private Integer groupType;

    /**
     * 人脸组id
     */
    @Schema(description = "人脸组id")
    private String groupId;

    /**
     * 布控开始时间
     */
    @Schema(description = "布控开始时间")
    private LocalDateTime startTime;

    /**
     * 布控结束时间
     */
    @Schema(description = "布控结束时间")
    private LocalDateTime endTime;

    /**
     * 相似度(0-100)
     */
    @Schema(description = " 相似度(0-100)")
    private String similarity;

    /**
     * 告警级别
     */
    @Schema(description = "告警级别")
    private String alarmLevel;

    /**
     * 告警类型
     */
    @Schema(description = "告警类型")
    private String alarmType;

    /**
     * 工号
     */
    @Schema(description = "工号")
    private String jobNo;


    /**
     * 添加识别计划的唯一标识
     */
    @Schema(description = "添加识别计划的唯一标识")
    private String indexCode;

    @Schema(description = "设备关联")
    private List<DeployDeviceRelationDO> deployDeviceRelations;

    /**
     * id
     */
    @Schema(description = "id")
    private String id;

    @Schema(description = "备注")
    private String remarks;
}
