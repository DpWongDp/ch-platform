package com.sn.platform.module.assets.api.driver.aggregate;

import lombok.Data;

import java.io.Serializable;

/**
 * 说明：
 *
 * @author liDongMing
 * @version 2023-1-6
 */
@Data
public class BaseAggregate implements Serializable {
    private static final long serialVersionUID = 2048099700767274434L;
    protected Boolean deleted = false;
}
