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
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.List;

/**
 * 巡检工单记录管理 Convert
 *
 * @author 广西文船
 */
@Mapper
public interface PatrolOrderListConvert {

    PatrolOrderListConvert INSTANCE = Mappers.getMapper(PatrolOrderListConvert.class);

    PatrolOrderDO convert(PatrolOrderCreateReqVO bean);

    PatrolOrderDO convert(PatrolOrderUpdateReqVO bean);

    @Mapping(source = "completeStartTime", target = "completeStartTime", qualifiedByName = "localDateTimeToDate")
    @Mapping(source = "completeEndTime", target = "completeEndTime", qualifiedByName = "localDateTimeToDate")
    PatrolOrderRespVO convert(PatrolOrderDO bean);

    List<PatrolOrderRespVO> convertList(List<PatrolOrderDO> list);

    List<PatrolOrderExcelVO> convertList02(List<PatrolOrderDO> list);

    // 自定义的 PageResult 转换方法
    default PageResult<PatrolOrderRespVO> convertPage(PageResult<PatrolOrderDO> page) {
        if (page == null) {
            return null;
        }
        List<PatrolOrderRespVO> respList = convertList(page.getList());
        PageResult<PatrolOrderRespVO> respPage = new PageResult<>();
        respPage.setTotal(page.getTotal());
        respPage.setList(respList);
        return respPage;
    }

    @Named("localDateTimeToDate")
    default Date localDateTimeToDate(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        return Date.from(zonedDateTime.toInstant());
    }
}
