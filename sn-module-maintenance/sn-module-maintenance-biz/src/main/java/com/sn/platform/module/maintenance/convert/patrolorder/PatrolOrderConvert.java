package com.sn.platform.module.maintenance.convert.patrolorder;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderCreateReqVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderExcelVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderRespVO;
import com.sn.platform.module.maintenance.controller.admin.patrolorder.vo.PatrolOrderUpdateReqVO;
import com.sn.platform.module.maintenance.dal.dataobject.patrolorder.PatrolOrderDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

/**
 * 巡检工单记录管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolOrderConvert {

    PatrolOrderConvert INSTANCE = Mappers.getMapper(PatrolOrderConvert.class);

    PatrolOrderDO convert(PatrolOrderCreateReqVO bean);

    PatrolOrderDO convert(PatrolOrderUpdateReqVO bean);


    @Mapping(target = "completeStartTime", source = "completeStartTime", qualifiedByName = "localDateTimeToDate")
    @Mapping(target = "completeEndTime", source = "completeEndTime", qualifiedByName = "localDateTimeToDate")
    PatrolOrderRespVO convert(PatrolOrderDO bean);

    List<PatrolOrderRespVO> convertList(List<PatrolOrderDO> list);

    PageResult<PatrolOrderRespVO> convertPage(PageResult<PatrolOrderDO> page);

    List<PatrolOrderExcelVO> convertList02(List<PatrolOrderDO> list);

    // 直接在接口中定义转换方法
    @Named("localDateTimeToDate") // 定义方法名称标识
    default Date localDateTimeToDate(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        // 关键：使用系统默认时区，而非 UTC
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

}
