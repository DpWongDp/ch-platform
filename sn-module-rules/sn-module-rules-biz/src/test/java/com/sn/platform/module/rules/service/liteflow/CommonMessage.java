package com.sn.platform.module.rules.service.liteflow;

import com.sn.platform.framework.common.enums.UserTypeEnum;
import com.sn.platform.module.system.enums.common.SexEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * @author laona
 * @since 2023/11/22
 */
@Data
public class CommonMessage implements Serializable {
    private static final long serialVersionUID = -2210127795579727932L;
    
    private String name;
    private Integer age;
    private SexEnum gender;
    private UserTypeEnum userType;
}
