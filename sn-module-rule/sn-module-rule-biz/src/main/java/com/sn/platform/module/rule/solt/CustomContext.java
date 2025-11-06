package com.sn.platform.module.rule.solt;

import com.alibaba.fastjson.JSON;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.device.dto.ProductSimpleInfoDTO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleDeviceVO;
import com.sn.platform.module.rule.controller.admin.ruleinfo.vo.RuleTriggerVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * <h1>自定义上下文</h1>
 * @author laona
 * @since 2024-10-09
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomContext {
    
    /**
     * 规则信息 ID
     */
    private String id;
    /**
     * 规则名称
     */
    private String name;
    /**
     * 规则类型(所有设备product,节选设备device)
     */
    private String type;
    /**
     * 告警类型(1超规范报警、2故障报警)
     */
    private Integer alarmType;
    /**
     * 规则处理频率(只处理n秒内的第一次)
     */
    private Long frequency;
    /**
     * 产品ID
     */
    private Long productId;
    /**
     * 设备信息(取决于rule_type)
     */
    private String devices;
    /**
     * 设备列表
     */
    private List<RuleDeviceVO> deviceVOList;
    /**
     * 触发条件(同时满足matchAll, 任意任一matchAny)
     */
    private String triggerType;
    /**
     * 触发属性(json数组)
     */
    private String triggers;
    /**
     * 属性列表
     */
    private List<RuleTriggerVO> triggerVOList;
    /**
     * 告警级别ID
     */
    private String noticeLevelId;
    /**
     * 是否自动消警(1是,0否)
     */
    private Boolean autoCancel;
    /**
     * 规则描述(200字内)
     */
    private String remarks;
    
    /**
     * 设备信息
     */
    private DeviceRespDTO deviceRespDTO;
    
    /**
     * 产品信息
     */
    private ProductSimpleInfoDTO productSimpleInfoDTO;
    
    /**
     * 符合的规则(用于结果处理)
     */
    private RuleTriggerVO matchTriggerVO;
    
    /**
     * 符合的规则列表(用于结果处理)
     */
    private List<RuleTriggerVO> matchTriggerVOList;
    /**
     * 不符合的规则列表(用于结果处理)
     */
    private List<RuleTriggerVO> mismatchTriggerVOList;

    /**
     * 链路追踪ID
     */
    private String traceId;

    /**
     * 新增：从Redis获取并合并后的完整设备属性数据
     * 用于跨组件传递完整的设备状态
     */
    private Map<String, Object> mergedPayload;
    
    public List<RuleTriggerVO> covertTriggerVOList() {
        return JSON.parseArray(this.triggers, RuleTriggerVO.class);
    }
    
    public List<RuleDeviceVO> covertDeviceVOList() {
        return JSON.parseArray(this.triggers, RuleDeviceVO.class);
    }
}
