package com.sn.platform.module.security.api.security.dto;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.sn.platform.framework.common.util.json.JsonUtils;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 报警事件
 *
 * @Author ZHH
 */
@Data
public class SecurityEventPicDataDTO {

    //monitorPointCapture
    private String linkageType;

    private String content;

    private List<SecurityEventPicDataContentDTO> pic;

    public void buildData(JSONArray picData) {
        List<SecurityEventPicDataContentDTO> content = new ArrayList<>();
        if (Objects.nonNull(picData)) {
            if (picData.size() > 0) {
                for (Object datum : picData) {
                    SecurityEventPicDataContentDTO te = JsonUtils.parseObject(datum.toString(), SecurityEventPicDataContentDTO.class);
                    if (te == null) {
                        te = new SecurityEventPicDataContentDTO();
                    }
                    JSONObject pic = JSONObject.parseObject(datum.toString());
                    if (Objects.nonNull(pic.getJSONArray("picUrls"))) {
                        SecurityEventPicDataContentDTO picList = new SecurityEventPicDataContentDTO();
                        JSONArray jsonArray = pic.getJSONArray("picUrls");
                        String[] picUrlList = new String[jsonArray.size()];
                        for (int i = 0; i < jsonArray.size(); i++) {
                            picUrlList[i] = jsonArray.getString(i);
                        }
                        picList.setPicUrls(picUrlList);
                        te.setPicUrls(picUrlList);
                    }
                    content.add(te);
                }
            }
            this.pic = content;
        }
    }
}
