package com.sn.platform.module.assets.dal.dataobject.pendingdevice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 运行时长待定设备 DO
 *
 * @author 超级管理员
 */
@TableName("assets_pending_device")
@KeySequence("assets_pending_device_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PendingDeviceDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 类型,1 60t半龙门桥式起重机 2 100t双梁桥式起重机 3 350t双梁桥式起重机 4 数控切割机 5 三辊卷板机 6 焊接设备 7 滚轮架 8 打砂设备 9 喷涂设备
     */
    private Integer type;
    /**
     * 设备code
     */
    private String deviceCode;

}
