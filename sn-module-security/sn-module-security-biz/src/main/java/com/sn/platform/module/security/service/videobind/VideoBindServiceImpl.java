package com.sn.platform.module.security.service.videobind;

import com.sn.platform.framework.common.exception.ErrorCode;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.security.controller.admin.videobind.vo.*;
import com.sn.platform.module.security.convert.videobind.VideoBindConvert;
import com.sn.platform.module.security.dal.dataobject.videobind.VideoBindDO;
import com.sn.platform.module.security.dal.mysql.videobind.VideoBindMapper;
import org.apache.commons.collections4.SetUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.VIDEO_BIND_NOT_EXISTS;

/**
 * 安全管理摄像绑定 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class VideoBindServiceImpl implements VideoBindService {

    @Resource
    private VideoBindMapper videoBindMapper;

    @Override
    public String createVideoBind(VideoBindCreateReqVO createReqVO) {
        // 插入
        VideoBindDO videoBind = VideoBindConvert.INSTANCE.convert(createReqVO);
        videoBind.setId(IdGenerator.getGeneratorId());
        videoBindMapper.insert(videoBind);
        // 返回
        return videoBind.getId();
    }

    @Override
    public void updateVideoBind(VideoBindUpdateReqVO updateReqVO) {
        // 校验存在
        validateVideoBindExists(updateReqVO.getId());
        // 更新
        VideoBindDO updateObj = VideoBindConvert.INSTANCE.convert(updateReqVO);
        videoBindMapper.updateById(updateObj);
    }

    @Override
    public void deleteVideoBind(String id) {
        // 校验存在
        validateVideoBindExists(id);
        // 删除
        videoBindMapper.deleteById(id);
    }

    private void validateVideoBindExists(String id) {
        if (videoBindMapper.selectById(id) == null) {
            throw exception(VIDEO_BIND_NOT_EXISTS);
        }
    }

    @Override
    public void deleteBatchVideoBind(Set<String> ids) {
        // 校验存在
        validateVideoBindExists(ids);
        // 删除
        videoBindMapper.deleteBatchIds(ids);
    }

    private void validateVideoBindExists(Set<String> ids) {
        Set<String> idResult = videoBindMapper
            .selectList(VideoBindDO::getId, ids)
            .stream()
            .map(VideoBindDO::getId)
            .collect(Collectors.toSet());
            if (!SetUtils.isEqualSet(idResult, ids)) {
            ErrorCode checkTypeNotExists = new ErrorCode(
            VIDEO_BIND_NOT_EXISTS.getCode(),
            VIDEO_BIND_NOT_EXISTS.getMsg()
            .concat(SetUtils.disjunction(ids, idResult).toString()));
            throw exception(checkTypeNotExists);
            }
    }

    @Override
    public VideoBindDO getVideoBind(String id) {
        return videoBindMapper.selectById(id);
    }

    @Override
    public List<VideoBindDO> getVideoBindList(Collection<String> ids) {
        return videoBindMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<VideoBindDO> getVideoBindPage(VideoBindPageReqVO pageReqVO) {
        return videoBindMapper.selectPage(pageReqVO);
    }

    @Override
    public List<VideoBindDO> getVideoBindList(VideoBindExportReqVO exportReqVO) {
        return videoBindMapper.selectList(exportReqVO);
    }


    @Override
    public void updateVideoBindConfig(List<VideoBindConfigUpdateReqVO> updateReqVO) {
        if (updateReqVO.size() > 0) {
            Map<String, Object>  videoBind = new HashMap<>();
            videoBind.put("order_type",updateReqVO.get(0).getOrderType());
            if (StringUtils.isNotBlank(updateReqVO.get(0).getUserId())) {
                videoBind.put("creator",updateReqVO.get(0).getUserId());
            }
            videoBindMapper.deleteByMap(videoBind);
            for (VideoBindConfigUpdateReqVO videoBindConfigUpdateReqVO : updateReqVO) {
                VideoBindDO pb = new VideoBindDO();
                pb.setId(IdGenerator.getGeneratorId());
                pb.setOrderType(videoBindConfigUpdateReqVO.getOrderType());
                pb.setDeviceId(videoBindConfigUpdateReqVO.getDeviceId());
                pb.setDeviceName(videoBindConfigUpdateReqVO.getDeviceName());
                if (StringUtils.isNotEmpty(videoBindConfigUpdateReqVO.getVideoUrl())) {
                    pb.setVideoUrl(videoBindConfigUpdateReqVO.getVideoUrl());
                }
                pb.setDeviceNameEn(videoBindConfigUpdateReqVO.getDeviceNameEn());
                pb.setPollTime(videoBindConfigUpdateReqVO.getPollTime());
                videoBindMapper.insert(pb);
            }
        }
    }
}
