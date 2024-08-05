package com.sn.platform.module.maintenance.event;

import com.sn.platform.framework.security.core.util.SecurityFrameworkUtils;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.ApplicationEvent;

import java.io.Serializable;
import java.util.Optional;

/**
 * @author laona
 * @since 2024年7月8日
 */
@Setter
@Getter
public class EntityEvent extends ApplicationEvent implements Serializable {
    private static final long serialVersionUID = -3026819725198148410L;
    
    private String id;
    
    private String clzzName;
    
    private String methodName;
    
    private String sqlCommandType;
    
    private String operator;
    
    public EntityEvent() {
        super(serialVersionUID);
    }
    
    public static EntityEvent of(String id, String clzzName, String methodName, String sqlCommandType) {
        EntityEvent event = new EntityEvent();
        event.setId(id);
        event.setClzzName(clzzName);
        event.setMethodName(methodName);
        event.setSqlCommandType(sqlCommandType);
        return event;
    }
    
    public String getOperator() {
        return Optional.ofNullable(SecurityFrameworkUtils.getLoginUserId())
                .map(String::valueOf)
                .orElse("1");
    }
}
