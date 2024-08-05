package com.sn.platform.module.security.controller.admin.videoMonitoring.event.vo.door;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExtEventCustomerNumInfo {

    /**
     * 通道号
     *
     */
    private Integer AccessChannel;
    /**
     * 进人数
     *
     */
    private Integer EntryTimes;
    /**
     * 出人数
     *
     */
    private Integer ExitTimes;
    /**
     * 总通行人数
     *
     */
    private Integer TotalTimes;

}
