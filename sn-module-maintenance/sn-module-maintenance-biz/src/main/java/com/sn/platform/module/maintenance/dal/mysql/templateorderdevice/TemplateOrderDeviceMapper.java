package com.sn.platform.module.maintenance.dal.mysql.templateorderdevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.templateorder.vo.MaintenanceDeviceRespVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateorderdevice.vo.TemplateOrderDevicePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateorderdevice.TemplateOrderDeviceDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 工单关联设备管理 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TemplateOrderDeviceMapper extends BaseMapperX<TemplateOrderDeviceDO> {

    default PageResult<TemplateOrderDeviceDO> selectPage(TemplateOrderDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TemplateOrderDeviceDO>()
                .eqIfPresent(TemplateOrderDeviceDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(TemplateOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(TemplateOrderDeviceDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(TemplateOrderDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateOrderDeviceDO::getId));
    }

    default List<TemplateOrderDeviceDO> selectList(TemplateOrderDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TemplateOrderDeviceDO>()
                .eqIfPresent(TemplateOrderDeviceDO::getOrderId, reqVO.getOrderId())
                .eqIfPresent(TemplateOrderDeviceDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(TemplateOrderDeviceDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(TemplateOrderDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplateOrderDeviceDO::getId));
    }
    MaintenanceDeviceRespVO countDeviceByTime(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Map<String,Object>>   selectDeviceListGroupStatus(@Param("startTime")LocalDateTime startTime,@Param("endTime")LocalDateTime endTime);
}
