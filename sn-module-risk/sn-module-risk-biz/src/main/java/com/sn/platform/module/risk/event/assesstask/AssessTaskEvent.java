package com.sn.platform.module.risk.event.assesstask;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

/**
 * 风险评估事件推送bean
 * @author LLD
 * @date 2024/1/31
 */
@Getter
@Setter
public class AssessTaskEvent extends ApplicationEvent {

    public AssessTaskEvent(Object source) {
        super(source);
    }

    @Schema(description = "主键ID", example = "28233")
    private Long id;

    @Schema(description = "流程状态")
    private Integer state;

    @Schema(description = "创建人")
    private Long creator;

    @Schema(description = "扩展字段")
    private String extended;

    public static AssessTaskEvent of(Object object) {
        return new AssessTaskEvent(object);
    }
}
