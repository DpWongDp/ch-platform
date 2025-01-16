// package com.sn.platform.module.linkage.service.scene.domain;
//
// import com.sn.platform.framework.common.core.KeyValue;
// import com.sn.platform.module.linkage.enums.scene.SceneSelectorTypeEnum;
// import com.sn.platform.module.linkage.enums.scene.SceneSourceTypeEnum;
// import io.swagger.v3.oas.annotations.media.Schema;
// import lombok.Data;
//
// import java.io.Serial;
// import java.io.Serializable;
// import java.util.List;
// import java.util.Map;
//
// /**
//  * <h1>设备触发器 BO</h1>
//  *
//  * 固定设备:<pre>{@code
//  *
//  *     {
//  *         "selector":"fixed",
//  *         "source":"fixed", //设备ID来源为固定值
//  *         "selectorValues":[{"value":"设备ID"}]
//  *     }
//  *
//  *  }</pre>
//  * <p>
//  *
//  * @author laona
//  * @since 2025/1/15
//  */
// @Data
// public class DeviceTriggerBO implements Serializable {
//     @Serial
//     private static final long serialVersionUID = -3440822189098847932L;
//
//     @Schema(description = "来源")
//     private SceneSourceTypeEnum source;
//
//     @Schema(description = "固定值,[source]为[fixed]时不能为空")
//     private Object value;
//
//     @Schema(description = "上游key,[source]为[upper]时不能为空")
//     private String upperKey;
//
//     @Schema(description = "关系,[source]为[relation]时不能为空")
//     private String relation;
//
//     @Schema(description = "拓展信息")
//     private Map<String, Object> options;
//
//     /**
//      * 选择器类型，详细见
//      * @see SceneSelectorTypeEnum#getText()
//      */
//     @Schema(description = "选择器标识")
//     private String selector;
//
//     /**
//      * <pre>{@code
//      *
//      * 固定设备 : [{"value":"设备ID","name":"设备名称"}]
//      *
//      * }</pre>
//      *
//      */
//     @Schema(description = "选择器的值")
//     private List<KeyValue<String, Object>> selectorValues;
// }
