package com.sn.platform.module.assets.api.driver.patrolling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
//巡检记录
public class GTLineExtdDTO {
    //当前第几页
    private int pageNum;
    //每页行数
    private int pageSize;
}
