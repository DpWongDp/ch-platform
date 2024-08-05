package com.sn.platform.module.assets.controller.admin.processtype.vo;

import com.sn.platform.module.assets.controller.admin.processdetailtype.vo.ProcessDetailTypeRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 生产工艺类型宏观 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProcessTypeRespVO extends ProcessTypeBaseVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "16113")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "关联微观工序")
    private List<ProcessDetailTypeRespVO> detailTypeRespVOList;

}
