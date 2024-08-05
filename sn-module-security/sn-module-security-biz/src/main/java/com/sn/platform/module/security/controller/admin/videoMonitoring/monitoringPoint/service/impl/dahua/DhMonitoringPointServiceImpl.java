//package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.service.impl.dahua;
//
//import com.alibaba.fastjson.JSON;
//import com.alibaba.fastjson.JSONObject;
//import com.sn.platform.framework.common.pojo.CommonResult;
//import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.abstraction.AbstractMonitoring;
//import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.factory.MonitoringPointFactory;
//import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PreviewRequestVo;
//import com.sunente.framework.baseApi.dh.DhBaseApi;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.abstraction.AbstractMonitoring;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.factory.MonitoringPointFactory;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.vo.PlaybackRequestVo;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.vo.PreviewRequestVo;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.vo.dh.DhHlsPlaybackRequestVo;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.vo.dh.DhPreviewRequestVo;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.vo.dh.DhVideoResponseVo;
//import com.sunente.framework.iot.videoMonitoring.monitoringPoint.vo.dh.Records;
//import com.sunente.framework.vo.CommonResult;
//import org.jetbrains.annotations.Nullable;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import jakarta.annotation.PostConstruct;
//import java.util.HashMap;
//import java.util.List;
//
///**
// * 大华视频监控点服务实现类
// * @author ZHH
// * @date 2023/8/23
// */
//
//@Service
//public class DhMonitoringPointServiceImpl extends AbstractMonitoring {
//
//    private final static String CODE = "DH";
//
//    private final static String SUCCESS = "Success";
//
//    @Autowired
//    private DhBaseApi dhBaseApi;
//
//
//    @PostConstruct
//    private void init() {
//        //注册类型
//        MonitoringPointFactory.register(CODE, this);
//    }
//
//
//    @Override
//    public CommonResult getPreviewUrl(PreviewRequestVo requestVo) {
//        try {
//            String rtspUrl = "/evo-apigw/admin/API/MTS/Video/StartVideo";
//            String hlsUrl = "/evo-apigw/admin/API/video/stream/realtime";
//
//            //请求参数
//            HashMap<String, Object> hashMap = new HashMap<>(2);
//            String response = null;
//            //如果需要获取的为rtsp流,则调用获取rtsp流地址接口
//            if ("rtsp".equals(requestVo.getProtocolType())) {
//                DhPreviewRequestVo rtspVo = DhPreviewRequestVo.builder()
//                        .channelId(requestVo.getChannelId())
//                        .streamType(requestVo.getStreamType())
//                        .dataType(requestVo.getDataType()).build();
//                hashMap.put("data", rtspVo);
//                response = dhBaseApi.postJsonRequest(rtspUrl, JSON.toJSONString(hashMap));
//            } else if ("hls".equals(requestVo.getProtocolType())) {
//                //需要hls流，则调用获取hls流地址接口
//                DhPreviewRequestVo hlsVo = DhPreviewRequestVo.builder()
//                        .channelId(requestVo.getChannelId())
//                        .streamType(requestVo.getStreamType())
//                        .type(requestVo.getProtocolType()).build();
//                hashMap.put("data", hlsVo);
//                response = dhBaseApi.postJsonRequest(hlsUrl, JSON.toJSONString(hashMap));
//            }
//            JSONObject jsonObject = JSONObject.parseObject(response);
//            String msg = String.valueOf(jsonObject.get("desc"));
//            Object data = jsonObject.get("data");
//            return CommonResult.success(msg, data);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取监控点预览取流URL失败");
//        }
//    }
//
//
//    @Override
//    public CommonResult getPlaybackUrl(PlaybackRequestVo requestVo) {
//        try {
//            //hls接口路径
//            String hlsUrl = "/evo-apigw/admin/API/video/stream/record";
//            //通过文件形式回放的接口地址(录像来源为中心录像时使用)
//            String rtspUrlByFile = "/evo-apigw/admin/API/SS/Playback/StartPlaybackByFile";
//            //通过时间形式回放的接口地址(录像来源为设备录像时使用)
//            String rtspUrlByTime = "/evo-apigw/admin/API/SS/Playback/StartPlaybackByTime";
//            //根据所需流协议和录像来源的不同 调用不同的接口
//            String response = playbackRequestMethod(requestVo, hlsUrl, rtspUrlByFile, rtspUrlByTime);
//            JSONObject jsonObject = JSONObject.parseObject(response);
//            String msg = String.valueOf(jsonObject.get("desc"));
//            if (!SUCCESS.equals(msg)) {
//                throw exception("调用录像回放接口异常!");
//            }
//            Object data = jsonObject.get("data");
//            return CommonResult.success(msg, data);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"录像回放异常");
//        }
//    }
//
//    @Nullable
//    private String playbackRequestMethod(PlaybackRequestVo requestVo, String hlsUrl, String rtspUrlByFile, String rtspUrlByTime) throws Exception {
//        HashMap<String, Object> hashMap = new HashMap<>();
//        String type = requestVo.getType();
//        String recordSource = requestVo.getRecordSource();
//        //如果类型为rtsp,则调用获取rtsp流地址接口
//        if ("rtsp".equals(type)) {
//            //请求获取rtsp流地址的参数
//            PlaybackRequestVo build = PlaybackRequestVo.builder()
//                    .channelId(requestVo.getChannelId())
//                    .recordSource(recordSource)
//                    .startTime(requestVo.getStartTime())
//                    .endTime(requestVo.getEndTime())
//                    .streamType(requestVo.getStreamType())
//                    .recordType(requestVo.getRecordType())
//                    .fileName(requestVo.getFileName())
//                    .ssId(requestVo.getSsId())
//                    .diskId(requestVo.getDiskId())
//                    .streamId(requestVo.getStreamId())
//                    .build();
//            hashMap.put("data", build);
//            String json = JSON.toJSONString(hashMap);
//            //如果 录像来源为3,即中心录像, 则调用以文件形式回放录像的接口
//            if ("3".equals(recordSource)) {
//                return dhBaseApi.postJsonRequest(rtspUrlByFile, json);
//            } else if ("2".equals(recordSource)) {
//                return dhBaseApi.postJsonRequest(rtspUrlByTime, json);
//            }
//        } else if ("hls".equals(type)) {
//            //如果类型为hls,构建获取hls流地址接口请求参数
//            DhHlsPlaybackRequestVo build = DhHlsPlaybackRequestVo.builder()
//                    .channelId(requestVo.getChannelId())
//                    .streamType(requestVo.getStreamType())
//                    .type(requestVo.getType())
//                    .recordType(requestVo.getRecordType())
//                    .beginTime(requestVo.getStartTime())
//                    .endTime(requestVo.getEndTime())
//                    .build();
//            hashMap.put("data", build);
//            return dhBaseApi.postJsonRequest(hlsUrl, JSON.toJSONString(hashMap));
//        }
//        throw exception("请求获取回放录像地址异常");
//    }
//
//
//    @Override
//    public CommonResult getVideoData(PlaybackRequestVo requestVo) throws Exception {
//        String url = "/evo-apigw/admin/API/SS/Record/QueryRecords";
//
//        PlaybackRequestVo build = PlaybackRequestVo.builder()
//                .channelId(requestVo.getChannelId())
//                .recordSource(requestVo.getRecordSource())
//                .startTime(requestVo.getStartTime())
//                .endTime(requestVo.getEndTime())
//                .streamType(requestVo.getStreamType())
//                .recordType(requestVo.getRecordType())
//                .build();
//
//        HashMap<String, Object> hashMap = new HashMap<>();
//        hashMap.put("data", build);
//        String json = JSON.toJSONString(hashMap);
//        String response = dhBaseApi.postJsonRequest(url, json);
//        JSONObject jsonObject = JSONObject.parseObject(response);
//        String msg = String.valueOf(jsonObject.get("desc"));
//        if (!SUCCESS.equals(msg)) {
//            throw exception("调用查询录像信息接口异常!");
//        }
//        DhVideoResponseVo responseVo = (DhVideoResponseVo) jsonObject.get("data");
//        List<Records> records = responseVo.getRecords();
//        return CommonResult.success(records);
//    }
//}
