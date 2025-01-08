package com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.service.impl.hk;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateIosUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.assets.api.space.dto.SpaceDevicePageReqDTO;
import com.sn.platform.module.security.api.hk.HkBaseApi;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.abstraction.AbstractMonitoring;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.factory.MonitoringPointFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PlaybackRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PointStatusRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.PreviewRequestVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk.PointStatusResponseVo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk.ResourceInfo;
import com.sn.platform.module.security.enums.security.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.sn.platform.framework.common.exception.enums.GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR;
import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 海康视频监控点服务实现类
 * @author ZHH
 * @date 2023/7/29
 */

@Slf4j
@Service
public class HkMonitoringPointServiceImpl extends AbstractMonitoring {

    @Autowired
    private HkBaseApi hkBaseApi;

    @Autowired
    private DeviceApi deviceApi;

//    @Autowired
//    private RedisTemplate redisTemplate;


    private final static String CODE = "HK";

    private final static String LOCATE = "办公楼";

    @Value("${hk.isCenter}")
    private Integer isCenter ;

    @PostConstruct
    private void init() {
        //注册类型
        MonitoringPointFactory.register(CODE, this);
    }


    @Override
    public Object getPreviewUrl(PreviewRequestVo vo) {
        try {
            //请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>();
            //监控点唯一标识
            hashMap.put(HkCommonMapEnum.CAMERA_INDEX_CODE.getCode(), vo.getDeviceNameEn());
            //取流协议 先默认传HLS协议
            if (StringUtils.isNotBlank(vo.getProtocolType())) {
                hashMap.put(HkCommonMapEnum.PROTOCOL.getCode(), vo.getProtocolType());
            }else {
                hashMap.put(HkCommonMapEnum.PROTOCOL.getCode(), HkProtocolTypeEnum.HLS.getCode());
            }
            //默认子码流 1
            if (StringUtils.isNotBlank(vo.getStreamType())) {
                hashMap.put(HkCommonMapEnum.STREAM_TYPE.getCode(), vo.getStreamType());
            }else {
                hashMap.put(HkCommonMapEnum.STREAM_TYPE.getCode(), HkStreamTypeEnum.SUB.getCode());
            }
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest("/api/video/v2/cameras/previewURLs", hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get(CommonMapEnum.CODE.getCode()))) {
                throw exception("调用获取监控点预览取流URL接口失败");
            }
            if (StringUtils.isNotBlank(jsonObject.get(CommonMapEnum.DATA.getCode()).toString())) {
                JSONObject result = JSONObject.parseObject(JSONObject.toJSONString(jsonObject.get(CommonMapEnum.DATA.getCode())));
                JSONArray jsonArray = new JSONArray();
                JSONObject resultReturn = new JSONObject();
                JSONObject temp = new JSONObject();
                temp.put(CommonMapEnum.ID.getTmpCode(), vo.getDeviceNameEn());
                temp.put(CommonMapEnum.URL.getTmpCode(), result.get(CommonMapEnum.URL.getCode()).toString());
                jsonArray.add(temp);
                resultReturn.put(CommonMapEnum.DATA.getCode(), jsonArray);
                resultReturn.put(CommonMapEnum.CODE.getCode(), 200);
                resultReturn.put(CommonMapEnum.SUCCESS.getCode(), true);
                return resultReturn;
            }
            return CommonResult.success(jsonObject.get(CommonMapEnum.DATA.getCode()));
        } catch (Exception e) {
            e.printStackTrace();
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取监控点预览取流URL失败");
        }
    }


    @Override
    public CommonResult<Object> getPlaybackUrl(PlaybackRequestVo requestVo) {
        try {
            //请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>();
            //监控点唯一标识
            hashMap.put(HkCommonMapEnum.CAMERA_INDEX_CODE.getCode(), requestVo.getDeviceNameEn());
            //取流协议 先默认传HLS协议
            hashMap.put(HkCommonMapEnum.PROTOCOL.getCode(), requestVo.getType());
            hashMap.put(HkCommonMapEnum.BEGIN_TIME.getCode(), requestVo.getStartTime());
            hashMap.put(HkCommonMapEnum.END_TIME.getCode(), requestVo.getEndTime());
            boolean check = DateIosUtils.comPareTimeToISO(requestVo.getStartTime(), requestVo.getEndTime());
            if (check) {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"开始时间必须小于结束时间！！");
            }
            DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
            respDTO.setDeviceCode(requestVo.getDeviceNameEn());
            //调用海康请求方法
            CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(respDTO);
            if (!byDeviceCode.isSuccess()) {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"调用获取设备信息接口失败！！");
            }
            if (byDeviceCode.getData().getDevicePlace().contains(LOCATE)) {
                hashMap.put(HkCommonMapEnum.RECORD_LOCATION.getCode(), 1);
            }else {
                hashMap.put(HkCommonMapEnum.RECORD_LOCATION.getCode(), isCenter);
            }
            String response = hkBaseApi.postJsonRequest("/api/video/v2/cameras/playbackURLs", hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get(CommonMapEnum.CODE.getCode()))) {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"调用获取监控点回放取流URL接口失败！！");
            }
            return CommonResult.success(jsonObject.get(CommonMapEnum.DATA.getCode()));
        } catch (Exception e) {
            e.printStackTrace();
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取获取监控点回放取流URL失败");
        }
    }


//    @Scheduled(fixedRate = 60000)
    @Override
    public void getPointStatus() {
        try {
            PointStatusRequestVo requestVo = new PointStatusRequestVo();
            requestVo.setPageNo(1);
            requestVo.setPageSize(1000);
            String response = hkBaseApi.postJsonRequest("/api/nms/v1/online/camera/get", requestVo);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get(CommonMapEnum.CODE.getCode()))) {
                throw exception("调用获取监控点在线状态接口失败");
            }
            PointStatusResponseVo responseVo = jsonObject.getObject( CommonMapEnum.DATA.getCode(), PointStatusResponseVo.class);
            //获取资源信息集
            List<ResourceInfo> resourceInfoList = responseVo.getList();
            //查询平台视频监控系统所有设备
            SpaceDevicePageReqDTO devicePageReqDTO = new SpaceDevicePageReqDTO();
            devicePageReqDTO.setProductCategory(ProductCodeEnum.CAMERA.getCode());
            List<DeviceRespDTO> deviceList = deviceApi.getDeviceTreeList(devicePageReqDTO).getData();
            for (DeviceRespDTO device : deviceList) {
                if (device.getThirdId() != null) {
                    for (ResourceInfo resourceInfo : resourceInfoList) {
                        if (device.getThirdId().equals(resourceInfo.getIndexCode())) {
                            Map<String, Object> param = new HashMap<>();
                            param.put(CommonMapEnum.ATTR.getCode(), CommonMapEnum.ONLINE.getCode());
                            param.put(CommonMapEnum.VALUE.getCode(), resourceInfo.getOnline());
//                            deviceApi.changeParam(param, device.getDeviceCode(), null, null);
                        }
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void getPointStatusByParam(PointStatusRequestVo requestVo) {
        try {
            String response = hkBaseApi.postJsonRequest("/api/nms/v1/online/camera/get", requestVo);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get(CommonMapEnum.CODE.getCode()))) {
                throw exception("调用获取监控点在线状态接口失败");
            }
            PointStatusResponseVo responseVo = jsonObject.getObject(CommonMapEnum.DATA.getCode(), PointStatusResponseVo.class);
            //获取资源信息集
            //查询平台视频监控系统所有设备
            List<ResourceInfo> resourceInfoList = responseVo.getList();
            //查询平台视频监控系统所有设备
            SpaceDevicePageReqDTO devicePageReqDTO = new SpaceDevicePageReqDTO();
            devicePageReqDTO.setProductCategory(ProductCodeEnum.CAMERA.getCode());
            List<DeviceRespDTO> deviceList = deviceApi.getDeviceTreeList(devicePageReqDTO).getData();
            for (DeviceRespDTO device : deviceList) {
                if (device.getThirdId() != null) {
                    for (ResourceInfo resourceInfo : resourceInfoList) {
                        if (device.getThirdId().equals(resourceInfo.getIndexCode())) {
                            Map<String, Object> param = new HashMap<>();
                            param.put(CommonMapEnum.ATTR.getCode(), CommonMapEnum.ONLINE.getCode());
                            param.put(CommonMapEnum.VALUE.getCode(), resourceInfo.getOnline());
//                            deviceApi.changeParam(param, device.getDeviceCode(), null, null);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Object getPreviewUrlConfig() {
        try {
            PreviewRequestVo vo = new PreviewRequestVo();
            vo.setDeviceNameEn("24b0311b260742828cedf4d7f479b045");
            //请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>();
            //监控点唯一标识
            hashMap.put(HkCommonMapEnum.CAMERA_INDEX_CODE.getCode(), vo.getDeviceNameEn());
            //取流协议 先默认传HLS协议
            if (StringUtils.isNotBlank(vo.getProtocolType())) {
                hashMap.put(HkCommonMapEnum.PROTOCOL.getCode(), vo.getProtocolType());
            }else {
                hashMap.put(HkCommonMapEnum.PROTOCOL.getCode(), HkProtocolTypeEnum.HLS.getCode());
            }
            //默认子码流 1
            if (StringUtils.isNotBlank(vo.getStreamType())) {
                hashMap.put(HkCommonMapEnum.STREAM_TYPE.getCode(), vo.getStreamType());
            }else {
                hashMap.put(HkCommonMapEnum.STREAM_TYPE.getCode(), HkStreamTypeEnum.SUB.getCode());
            }
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest("/api/video/v2/cameras/previewURLs", hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get(CommonMapEnum.CODE.getCode()))) {
                throw exception("调用获取监控点预览取流URL接口失败");
            }
            if (StringUtils.isNotBlank(jsonObject.get(CommonMapEnum.DATA.getCode()).toString())) {
                JSONObject result = JSONObject.parseObject(JSONObject.toJSONString(jsonObject.get(CommonMapEnum.DATA.getCode())));
                JSONArray jsonArray = new JSONArray();
                JSONObject resultReturn = new JSONObject();
                JSONObject temp = new JSONObject();
                temp.put(CommonMapEnum.ID.getTmpCode(), "8328c387277c43deaafeab17f1fd6209");
//                temp.put(CommonMapEnum.ID.getTmpCode(), vo.getDeviceNameEn());
                temp.put(CommonMapEnum.URL.getTmpCode(), result.get(CommonMapEnum.URL.getCode()).toString());
                //调用海康请求方法

                hashMap.put(HkCommonMapEnum.PROTOCOL.getCode(), HkProtocolTypeEnum.RTSP.getCode());
                String response1 = hkBaseApi.postJsonRequest("/api/video/v2/cameras/previewURLs", hashMap);
                JSONObject jsonObject1 = JSONObject.parseObject(response1);
                if (!"0".equals(jsonObject1.get(CommonMapEnum.CODE.getCode()))) {
                    throw exception("调用获取监控点预览取流URL接口失败");
                }
                if (StringUtils.isNotBlank(jsonObject.get(CommonMapEnum.DATA.getCode()).toString())) {
                    JSONObject result1 = JSONObject.parseObject(JSONObject.toJSONString(jsonObject1.get(CommonMapEnum.DATA.getCode())));
                    temp.put(CommonMapEnum.RTSP.getTmpCode(), result1.get(CommonMapEnum.URL.getCode()).toString());
                    temp.put(CommonMapEnum.RTSP_ID.getTmpCode(), "8328c387277c43deaafeab17f1fd6209");
                }
                JSONObject te = new JSONObject();
                te.put("GbEquipmentUrl", "test");
                te.put("GbChannelUrl", "test");
                temp.put("Gb", te);
                jsonArray.add(temp);
                resultReturn.put(CommonMapEnum.DATA.getCode(), jsonArray);
                resultReturn.put(CommonMapEnum.CODE.getCode(), 200);
                resultReturn.put(CommonMapEnum.SUCCESS.getCode(), true);
                return resultReturn;
            }
            return CommonResult.success(jsonObject.get(CommonMapEnum.DATA.getCode()));
        } catch (Exception e) {
            e.printStackTrace();
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取监控点预览取流URL失败");
        }
    }

    @Override
    public CommonResult<Object> getPlaybackUrlParam(PlaybackRequestVo requestVo) {
        try {
            //请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>();
            //监控点唯一标识
            hashMap.put(HkCommonMapEnum.CAMERA_INDEX_CODE.getCode(), requestVo.getDeviceNameEn());
            //取流协议 先默认传HLS协议
            hashMap.put(HkCommonMapEnum.PROTOCOL.getCode(), requestVo.getType());
            hashMap.put(HkCommonMapEnum.BEGIN_TIME.getCode(), requestVo.getStartTime());
            hashMap.put(HkCommonMapEnum.END_TIME.getCode(), requestVo.getEndTime());
            boolean check = DateIosUtils.comPareTimeToISO(requestVo.getStartTime(), requestVo.getEndTime());
            if (check) {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"开始时间必须小于结束时间！！");
            }
            if (StringUtils.isNotBlank(requestVo.getRecordLocation())) {
                hashMap.put(HkCommonMapEnum.RECORD_LOCATION.getCode(), requestVo.getRecordLocation());
            }
            DeviceQueryRespDTO respDTO = new DeviceQueryRespDTO();
            respDTO.setDeviceCode(requestVo.getDeviceNameEn());
            //调用海康请求方法
            CommonResult<DeviceRespDTO> byDeviceCode = deviceApi.getByDeviceCode(respDTO);
            if (!byDeviceCode.isSuccess()) {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"调用获取设备信息接口失败！！");
            }
            String response = hkBaseApi.postJsonRequest("/api/video/v2/cameras/playbackURLs", hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get(CommonMapEnum.CODE.getCode()))) {
                return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"调用获取监控点回放取流URL接口失败！！");
            }
            return CommonResult.success(jsonObject.get(CommonMapEnum.DATA.getCode()));
        } catch (Exception e) {
            e.printStackTrace();
            return CommonResult.error(INTERNAL_SERVER_ERROR.getCode(),"获取获取监控点回放取流URL失败");
        }
    }

}
