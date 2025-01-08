package com.sn.platform.module.security.api.personnelaccess.dto.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: 人员通行分页接口 response DTO
 * @date 2025/1/8
 */
@Data
@Builder
public class PersonnelAccessPageRespDTO {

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

    @Schema(description = "通行时间(时间戳)")
    private Long accessTime;

    @Schema(description = "通行位置")
    private String accessLocation;

    @Schema(description = "抓拍照片地址")
    private String pictureUrl;

    @Schema(description = "通行类型")
    private Integer accessType;

}
