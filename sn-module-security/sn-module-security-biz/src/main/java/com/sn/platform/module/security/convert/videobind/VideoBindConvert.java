package com.sn.platform.module.security.convert.videobind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindCreateReqVO;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindExcelVO;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindRespVO;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.videobind.VideoBindDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 安全管理摄像绑定 Convert
 *
 * @author ZhangHH
 */
@Mapper
public interface VideoBindConvert {

    VideoBindConvert INSTANCE = Mappers.getMapper(VideoBindConvert.class);

    VideoBindDO convert(VideoBindCreateReqVO bean);

    VideoBindDO convert(VideoBindUpdateReqVO bean);

    VideoBindRespVO convert(VideoBindDO bean);

    List<VideoBindRespVO> convertList(List<VideoBindDO> list);

    PageResult<VideoBindRespVO> convertPage(PageResult<VideoBindDO> page);

    List<VideoBindExcelVO> convertList02(List<VideoBindDO> list);

}
