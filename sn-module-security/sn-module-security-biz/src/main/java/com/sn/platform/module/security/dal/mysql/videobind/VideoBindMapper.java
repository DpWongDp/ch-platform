package com.sn.platform.module.security.dal.mysql.videobind;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.mybatis.core.mapper.BaseMapperX;
import com.sn.platform.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindExportReqVO;
import com.sn.platform.module.security.controller.admin.videobind.vo.VideoBindPageReqVO;
import com.sn.platform.module.security.dal.dataobject.videobind.VideoBindDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 安全管理摄像绑定 Mapper
 *
 * @author ZhangHH
 */
@Mapper
public interface VideoBindMapper extends BaseMapperX<VideoBindDO> {

    default PageResult<VideoBindDO> selectPage(VideoBindPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<VideoBindDO>()
                .eqIfPresent(VideoBindDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(VideoBindDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(VideoBindDO::getCreator, reqVO.getUserId())
                .betweenIfPresent(VideoBindDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VideoBindDO::getId));
    }

    default List<VideoBindDO> selectList(VideoBindExportReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<VideoBindDO>()
                .eqIfPresent(VideoBindDO::getOrderType, reqVO.getOrderType())
                .eqIfPresent(VideoBindDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(VideoBindDO::getCreator, reqVO.getUserId())
                .betweenIfPresent(VideoBindDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(VideoBindDO::getId));
    }

}
