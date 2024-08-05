package com.sn.platform.module.security.controller.admin.blacklistwhitelist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 黑白名单管理 Base VO，提供给添加、修改、详细的子 VO 使用
 * 如果子 VO 存在差异的字段，请不要添加到这里，影响 Swagger 文档生成
 */
@Data
public class BlacklistWhitelistBaseVO {

    @Schema(description = "抓拍照片", example = "https://www.iocoder.cn")
    private String photoUrl;

    @Schema(description = "分组名称", example = "李四")
    private String groupName;

    @Schema(description = "事件编码")
    private String alarmEventCode;

    @Schema(description = "事件名称", example = "芋艿")
    private String alarmEventName;

    @Schema(description = "告警类型 ID", example = "1")
    private String alarmType;

    @Schema(description = "告警类型名称", example = "赵六")
    private String alarmTypeName;

    @Schema(description = "event_alarm 记录 ID ", example = "4663")
    private String alarmRecordId;

    @Schema(description = "事件 ID", example = "13994")
    private Long alarmEventId;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "性别(male,female,unknown)")
    private String gender;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "证件类型(idCard,other)", example = "1")
    private String idCardType;

    @Schema(description = "证件号码")
    private String idCard;

    @Schema(description = "单位")
    private String workUnit;

    @Schema(description = "部门")
    private String dept;

    @Schema(description = "岗位")
    private String job;

}
