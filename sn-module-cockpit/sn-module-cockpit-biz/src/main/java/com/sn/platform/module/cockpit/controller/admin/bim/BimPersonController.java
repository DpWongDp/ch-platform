package com.sn.platform.module.cockpit.controller.admin.bim;

import cn.hutool.core.lang.id.NanoId;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.HttpSendUtil;
import com.sn.platform.module.cockpit.controller.admin.bim.utils.SignUtlis;
import com.sn.platform.module.cockpit.controller.admin.bim.vo.person.*;
import com.sn.platform.module.cockpit.prop.CommonProps;
import com.sn.platform.module.security.api.personnelaccess.PersonnelAccessReportApi;
import com.sn.platform.module.security.api.personnelaccess.dto.resp.PersonnelAccessPageRespDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

@Tag(name = "消防安全-人员轨迹分析")
@RequestMapping("/cockpit/bim")
@RestController
@NoArgsConstructor
@Slf4j
public class BimPersonController {

    public static final String REQUEST_HEADER_PARAM = "";
    public final String REQUEST_HEADER_POST = "POST";

    @Resource
    private CommonProps commonProps;

    @Resource
    private PersonnelAccessReportApi personnelAccessReportApi;

    @Resource
    private DeviceApi deviceApi;

    /**
     * 人员列表查询
     * @param personQueryModel 查询条件类
     * @return JSON字符串格式的人员列表
     */
    @Operation(summary = "人员列表查询", description = "人员列表查询")
    @PermitAll
    @PostMapping(value="/findPersonList")
    public String findPersonList(@RequestBody PersonQueryModel personQueryModel){
        try{
            PersonListRequest request = new PersonListRequest();
            BeanUtils.copyProperties(personQueryModel, request);
            return generateBody(request, PersonListRequest.url);
        }catch (Exception e){
            log.error(e.getMessage());
            return returnMsg("300","查询失败");
        }
    }

    /**
     * 人员轨迹查询
     * @param personTrackModel 查询条件类
     * @return JSON字符串格式的人员轨迹
     */
    @Operation(summary = "人员轨迹查询", description = "人员轨迹查询")
    @PermitAll
    @PostMapping(value="/findPersonTrackList")
    public String findPersonTrackList(@RequestBody PersonTrackModel personTrackModel){
        try{
            PersonTrackListRequest request = new PersonTrackListRequest();
            BeanUtils.copyProperties(personTrackModel, request);
            return generateBody(request, PersonTrackListRequest.url);
        }catch (Exception e){
            log.error(e.getMessage());
            return returnMsg("300","查询失败");
        }
    }

    /**
     * 人员识别记录查询(用于查找陌生人,采集图片对比人脸)
     * @param personRecordModel 查询条件类
     * @return JSON字符串格式的人员识别记录
     */
    @Operation(summary = "人员识别记录查询", description = "人员识别记录查询(用于查找陌生人,采集图片对比人脸)")
    @PermitAll
    @PostMapping(value="/findPersonRecordList")
    public String findPersonRecordList(@RequestBody PersonRecordModel personRecordModel){
        try{
            PersonRecordListRequest request = new PersonRecordListRequest();
            BeanUtils.copyProperties(personRecordModel, request);
            return generateBody(request, PersonRecordListRequest.url);
        }catch (Exception e){
            log.error(e.getMessage());
            return returnMsg("300","查询失败");
        }
    }

    /**
     * 1:N人脸对比接口
     * @param photoSearchModel 查询条件类
     * @return JSON字符串格式的人脸对比结果
     */
    @Operation(summary = "1:N人脸对比接口", description = "1:N人脸对比接口")
    @PermitAll
    @PostMapping(value="/photoSearch")
    public String photoSearch(@RequestBody PhotoSearchModel photoSearchModel){
        try{
            String uri = photoSearchModel.getUri();
            if (StringUtils.isNotBlank(uri)){
                //处理url成uri
                int i = uri.indexOf("_");
                int j = uri.indexOf("?");
                String substring = uri.substring(i, j);
                photoSearchModel.setUri(substring);
            }
            PhotoSearchRequest request = new PhotoSearchRequest();
            BeanUtils.copyProperties(photoSearchModel, request);
            return generateBody(request, PhotoSearchRequest.url);
        }catch (Exception e){
            log.error(e.getMessage());
            return returnMsg("300","查询失败");
        }
    }

    /**
     * 获取对应设备的通行记录
     * @param deviceCode 设备编码
     * @param pageNum 页码
     * @param pageSize 当页条数
     * @return JSON字符串格式的对应设备的通行记录
     */
    @Operation(summary = "获取对应设备的通行记录", description = "获取对应设备的通行记录")
    @PermitAll
    @GetMapping(value="/recordListPage")
    public String recordListPage(@RequestParam(value = "deviceCode") String deviceCode,
                                 @RequestParam(value = "pageNum") Integer pageNum,
                                 @RequestParam(value = "pageSize") Integer pageSize){
        DeviceQueryRespDTO deviceQueryRespDTO = DeviceQueryRespDTO.of()
                .setDeviceCode(deviceCode);
        DeviceRespDTO respDTO = deviceApi.getByDeviceCode(deviceQueryRespDTO).getCheckedData();
        if (ObjectUtil.isNull(respDTO)){
            return returnMsg("300", "该设备编号没有对应设备");
        }
        String deviceId = respDTO.getId();
        PageResult<PersonnelAccessPageRespDTO> pageResult = personnelAccessReportApi.
                getPersonnelPageByDeviceId(deviceId, pageNum, pageSize).getCheckedData();
        return JSONUtil.toJsonStr(pageResult);
    }

    /**
     * 返回前端的信息
     * @param code 状态码
     * */
    public String returnMsg(String code,String msg){
        JSONObject json = new JSONObject();
        json.set("code", code);
        json.set("msg", msg);
        return json.toString();
    }

    private String generateBody(Object request, String requestUrl) {
        String ctimestamp = String.valueOf(System.currentTimeMillis());
        String cnonce = NanoId.randomNanoId(6);
        String method = REQUEST_HEADER_POST;
        String cappKey = commonProps.getMegviiPanguCappKey();
        String secret = commonProps.getMegviiPanguSecret();
        String host = commonProps.getMegviiPanguHost();
        String realUrl = host.concat(requestUrl);
        String csign = SignUtlis.sign(ctimestamp, cnonce, request, REQUEST_HEADER_PARAM,
                requestUrl, method, cappKey, secret);
        return HttpSendUtil.postJson(ctimestamp, cnonce, cappKey, csign, request, realUrl);
    }
}
