package com.sn.platform.module.security.dal.mysql.alarmdevicerelation;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sn.platform.module.security.dal.dataobject.alarmdevicerelation.SecurityDeviceVideoRelationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备与摄像头绑定Mapper接口
 */
@Mapper
public interface SecurityDeviceVideoRelationMapper extends BaseMapper<SecurityDeviceVideoRelationDO> {
}

