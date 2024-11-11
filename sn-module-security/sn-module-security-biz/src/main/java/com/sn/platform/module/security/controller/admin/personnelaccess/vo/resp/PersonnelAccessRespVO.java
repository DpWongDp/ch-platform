package com.sn.platform.module.security.controller.admin.personnelaccess.vo.resp;

import cn.hutool.core.date.DateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录 Response VO
 * @date 2024/11/7
 */
@Data
@Builder
@Schema(description = "人员通行记录响应类")
public class PersonnelAccessRespVO {

    @Schema(description = "id")
    private String id;

    @Schema(description = "人员姓名")
    private String personnelName;

    @Schema(description = "人员类型(0:内部人员;1:访客)")
    private Integer personnelType;

    @Schema(description = "所属部门名称")
    private String organizationName;

    @Schema(description = "设备id")
    private String deviceId;

    @Schema(description = "设备第三方id")
    private String thirdId;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "产品类型(用于判断是否是进出园记录)")
    private Integer productType;

    @Schema(description = "通行时间")
    private DateTime accessTime;

    @Schema(description = "通行位置")
    private String accessLocation;

    @Schema(description = "抓拍照片地址")
    private String pictureUrl;

    @Schema(description = "通行类型")
    private Integer accessType;

}
