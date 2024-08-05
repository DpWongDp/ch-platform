package com.sn.platform.module.security.convert.trafficrecord;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.es.doc.TrafficRecordDocument;
import com.sn.platform.module.assets.api.driver.hik.entranceguard.LatestTrafficRecord;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordCreateReqVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordExcelVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordRespVO;
import com.sn.platform.module.security.controller.admin.trafficrecord.vo.TrafficRecordUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.trafficrecord.TrafficRecordDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 通行记录 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface TrafficRecordConvert {

    TrafficRecordConvert INSTANCE = Mappers.getMapper(TrafficRecordConvert.class);

    TrafficRecordDO convert(TrafficRecordCreateReqVO bean);

    TrafficRecordDO convert(TrafficRecordUpdateReqVO bean);

    TrafficRecordRespVO convert(TrafficRecordDO bean);

    List<TrafficRecordRespVO> convertList(List<TrafficRecordDO> list);

    PageResult<TrafficRecordRespVO> convertPage(PageResult<TrafficRecordDO> page);

    List<TrafficRecordExcelVO> convertList02(List<TrafficRecordDO> list);

    List<TrafficRecordCreateReqVO> convertDtoList(List<LatestTrafficRecord> insertDto);

    TrafficRecordCreateReqVO convertDto(LatestTrafficRecord latestTrafficRecord);

    List<TrafficRecordDO> convertDocumentToDO(List<TrafficRecordDocument> list);

    TrafficRecordDO convert(TrafficRecordDocument trafficRecordDocument);

    TrafficRecordDocument convertUpdateToDoc(TrafficRecordUpdateReqVO updateReqVO);
}
