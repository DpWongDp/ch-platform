package com.sn.platform.module.security.api.security.dto;

import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.util.json.JsonUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 报警事件
 * @Author ZHH
 */
@Data
public class SecurityAlarmDataEventDTO {

    @Schema(description = "事件唯一标识\t是\t64\t同一事件若上报多次，则上报事件的eventId相同")
    private String eventId;

    @Schema(description = "事件源编号，物理设备是资源编号\t是\t64")
    private String srcIndex;

    @Schema(description = "事件源类型\t是\t64")
    private String srcType;

    @Schema(description = "事件源名称\t否\t64")
    private String srcName;

    @Schema(description = "事件类型\t是\t32")
    private String eventType;

    @Schema(description = "事件状态\t是\t32\t0-瞬时 1-开始 2-停止 4-事件联动结果更新5-事件图片异步上传")
    private Integer status;

    @Schema(description = "事件等级\t否\t32\t事件等级：0-未配置 1-低 2-中 3-高，注意，此处事件等级是指在事件联动中配置的等级，需要配置了事件联动，才返回这个字段")
    private Integer eventLvl;

    @Schema(description = "脉冲超时时间\t是\t32\t单位：秒")
    private Integer timeout;

    @Schema(description = "事件发生时间（设备时间）\t是\t64\tISO8601，示例：2018-08-15T 15:53:47.000+08:00")
    private String happenTime;

    @Schema(description = "事件发生的事件源父设备编码\t否\t64")
    private String srcParentIndex;

    @Schema(description = "具体图片")
    private SecurityAlarmDataEventDataDTO data;

    @Schema(description = "联动事件")
    private List<SecurityEventDetailsDataDTO> eventDetails;

    @Schema(description = "联动事件")
    private List<SecurityEventPicDataDTO> linkageResult;

    public void buildData(JSONObject data) {
        if (Objects.nonNull(data.get("data"))) {
            this.data = JsonUtils.parseObject(JSONUtil.toJsonStr(data.get("data")), SecurityAlarmDataEventDataDTO.class);
            JSONObject pic = JSONObject.parseObject(JSONUtil.toJsonStr(data.get("data")));
            if (Objects.nonNull(pic.getJSONArray("linedetection"))) {
                this.data.setCommonPic(pic.getJSONArray("linedetection").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.getJSONArray("regionEntrance"))) {
                this.data.setCommonPic(pic.getJSONArray("regionEntrance").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.getJSONArray("regionExiting"))) {
                this.data.setCommonPic(pic.getJSONArray("regionExiting").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.getJSONArray("group"))) {
                this.data.setCommonPic(pic.getJSONArray("group").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.getJSONArray("peoplenumChange"))) {
                this.data.setCommonPic(pic.getJSONArray("peoplenumChange").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.getJSONArray("leavePosition"))) {
                this.data.setCommonPic(pic.getJSONArray("leavePosition").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.getJSONArray("fallDown"))) {
                this.data.setCommonPic(pic.getJSONArray("fallDown").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.getJSONArray("fielddetection"))) {
                this.data.setCommonPic(pic.getJSONArray("fielddetection").toJavaList(SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.get("picUrl"))) {
                this.data.setPicUrl(JsonUtils.parseObject(JSONUtil.toJsonStr(pic.get("picUrl")), SecurityAlarmCrossDataDTO.class));
            }
            if (Objects.nonNull(pic.get("speed"))) {
                this.data.setPlateNo((JSONUtil.toJsonStr(pic.get("speed"))));
            }
            if (Objects.nonNull(pic.get("plateNo"))) {
                this.data.setPlateNo((JSONUtil.toJsonStr(pic.get("plateNo"))));
            }
            if (Objects.nonNull(pic.get("faceRecognitionResult"))) {
                SecurityAlarmFaceCrossDataDTO face = new SecurityAlarmFaceCrossDataDTO();
                SecurityAlarmFaceSnapDataDTO snap = new SecurityAlarmFaceSnapDataDTO();
                snap = JsonUtils.parseObject(JSONUtil.toJsonStr(JSONObject.parseObject(JSONUtil.toJsonStr(pic.get("faceRecognitionResult"))).get("snap")), SecurityAlarmFaceSnapDataDTO.class);
                face.setSnap(snap);
                this.data.setFaceRecognitionResult(face);
            }
            if (Objects.nonNull(pic.getJSONArray("smokeAndFireDetection"))) {
                this.data.setCommonPic((pic.getJSONArray("smokeAndFireDetection").toJavaList(SecurityAlarmCrossDataDTO.class)));
            }

            if (Objects.nonNull(pic.getJSONArray("fireDetection"))) {
                this.data.setCommonPic((pic.getJSONArray("fireDetection").toJavaList(SecurityAlarmCrossDataDTO.class)));
            }

            if (Objects.nonNull(pic.getJSONArray("thermometryDiff"))) {
                this.data.setCommonPic((pic.getJSONArray("thermometryDiff").toJavaList(SecurityAlarmCrossDataDTO.class)));
            }

            if (Objects.nonNull(pic.getJSONArray("thermometry"))) {
                this.data.setCommonPic(pic.getJSONArray("thermometry").toJavaList(SecurityAlarmCrossDataDTO.class));
            }

        }else {
            this.data = new SecurityAlarmDataEventDataDTO();
        }
        if (Objects.nonNull(data.get("eventDetails"))) {
            List<SecurityEventDetailsDataDTO> detail = new ArrayList<>();
            if (Objects.nonNull(data.getJSONArray("eventDetails"))) {
                JSONArray eventDetailsTe = data.getJSONArray("eventDetails");
                if (data.size() > 0) {
                    for (Object datum : eventDetailsTe) {
                        SecurityEventDetailsDataDTO te = JsonUtils.parseObject(datum.toString(), SecurityEventDetailsDataDTO.class);
                        if (te == null) {
                            te = new SecurityEventDetailsDataDTO();
                        }
                        if (te.getEventType() != null && te.getEventType() > 0) {
                            this.eventType = te.getEventType().toString();
                        }
                        detail.add(te);
                    }
                }
            }
            this.eventDetails = detail;
        }

        if (Objects.nonNull(data.get("linkageResult"))) {
            List<SecurityEventPicDataDTO> linkageResult = new ArrayList<>();
            if (Objects.nonNull(data.get("linkageResult"))) {
                JSONArray linkageResultData = data.getJSONArray("linkageResult");
                if (Objects.nonNull(linkageResultData)) {
                    if (linkageResultData.size() > 0) {
                        for (Object datum : linkageResultData) {
                            SecurityEventPicDataDTO te = JsonUtils.parseObject(datum.toString(), SecurityEventPicDataDTO.class);
                            if (te == null) {
                                te = new SecurityEventPicDataDTO();
                            }
                            if (StringUtils.isNotBlank(te.getContent())) {
                                JSONArray content = JSONObject.parseArray(te.getContent());
                                if (StringUtils.isNotBlank(te.getLinkageType()) && te.getLinkageType().equals("monitorPointCapture")) {
                                    te.buildData(content);
                                }
                            }
                            linkageResult.add(te);
                        }
                    }
                }
                this.linkageResult = linkageResult;
            }
        }
    }

}
