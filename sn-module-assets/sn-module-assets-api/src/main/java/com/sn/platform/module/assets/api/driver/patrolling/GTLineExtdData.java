package com.sn.platform.module.assets.api.driver.patrolling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
//巡检记录
public class GTLineExtdData {
    //id
    private Integer id;
    //线路ID
    private Integer lineId;
    //地点ID
    private Integer placeId;
    //线路顺序号
    private Integer lineOrder;
    //到达下一地点时间
    private Integer nextPlaceTime;
    //停留时间
    private Integer stayTime;
    //JPG地图坐标X
    private Float mapX;
    //JPG地图坐标Y
    private Float mapY;

}
