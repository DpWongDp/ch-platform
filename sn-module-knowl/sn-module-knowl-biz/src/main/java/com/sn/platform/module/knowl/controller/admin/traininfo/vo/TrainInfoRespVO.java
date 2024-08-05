package com.sn.platform.module.knowl.controller.admin.traininfo.vo;

import com.sn.platform.module.knowl.controller.admin.examineinfo.vo.ExamineInfoBaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 培训计划 Response VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TrainInfoRespVO extends TrainInfoBaseVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18568")
    private Long id;

    @Schema(description = "培训人数")
    private Long userNumber;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "考核计划信息")
    private ExamineInfoBaseVO examineInfo;

    @Schema(description = "培训用户绑定Id")
    private Long trainUserBindId;

}
