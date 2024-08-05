package com.sn.platform.module.knowl.event.examineinfo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

/**
 * 培训、考核事件推送bean
 * @author LLD
 * @date 2024/1/31
 */
@Getter
@Setter
public class ExamineInfoEvent extends ApplicationEvent {

    public ExamineInfoEvent(Object source) {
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

    public static ExamineInfoEvent of(Object object) {
        return new ExamineInfoEvent(object);
    }
}
