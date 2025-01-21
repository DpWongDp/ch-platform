package com.sn.platform.module.security.controller.admin.personnelaccess.vo.req;

import com.sn.platform.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static com.sn.platform.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author wangyusi
 * @version 1.0
 * @description: 人员通行记录分页 Request VO
 * @date 2024/11/7
 */
@Data
@Schema(description = "人员通行记录分页查询请求对象")
@AllArgsConstructor
public class PersonnelAccessPageReqVO extends PageParam {

    @Schema(description = "产品分类code")
    @NotNull(message = "产品分类编码不能为空")
    private String categoryCode;

    @Schema(description = "id")
    private String id;

    @Schema(description = "设备主键id")
    private String deviceId;

    @Schema(description = "人员姓名")
    private String personnelName;

    @Schema(description = "人员类型(0:内部人员;1:访客)")
    private Integer personnelType;

    @Schema(description = "所属部门名称")
    private String organizationName;

    @Schema(description = "设备名称")
    private String deviceName;

    @Schema(description = "通行时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] accessTime;

    @Schema(description = "通行位置(即：设备的安装位置)")
    private String accessLocation;

    @Schema(description = "抓拍照片的地址")
    private String pictureUrl;

    @Schema(description = "通行类型(0:出;1:进)")
    private Integer accessType;

    public PersonnelAccessPageReqVO(String deviceId, Integer pageNo, Integer pageSize) {
        this.deviceId = deviceId;
        super.setPageNo(pageNo);
        super.setPageSize(pageSize);
    }
}
