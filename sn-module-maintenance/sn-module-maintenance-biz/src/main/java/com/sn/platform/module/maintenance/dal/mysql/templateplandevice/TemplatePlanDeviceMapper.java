package com.sn.platform.module.maintenance.dal.mysql.templateplandevice;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDeviceExportReqVO;
import com.sn.platform.module.maintenance.controller.admin.templateplandevice.vo.TemplatePlanDevicePageReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.templateplandevice.TemplatePlanDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 保养计划关联设备 Mapper
 *
 * @author 广西文船
 */
@Mapper
public interface TemplatePlanDeviceMapper extends BaseMapperX<TemplatePlanDeviceDO> {

    default PageResult<TemplatePlanDeviceDO> selectPage(TemplatePlanDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TemplatePlanDeviceDO>()
                .betweenIfPresent(TemplatePlanDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplatePlanDeviceDO::getId));
    }

    default List<TemplatePlanDeviceDO> selectList(TemplatePlanDeviceExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<TemplatePlanDeviceDO>()
                .betweenIfPresent(TemplatePlanDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TemplatePlanDeviceDO::getId));
    }

}
