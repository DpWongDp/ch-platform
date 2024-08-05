package com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.impl.hk;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.google.common.collect.Lists;
import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.framework.common.util.date.DateIosUtils;
import com.sn.platform.module.assets.api.device.DeviceApi;
import com.sn.platform.module.assets.api.device.dto.DeviceQueryRespDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceRespDTO;
import com.sn.platform.module.infra.api.file.FileApi;
import com.sn.platform.module.security.api.hk.HkBaseApi;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelUpdateReqVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory.FaceInfoFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.SyncFaceInfoService;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo.*;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk.HkFaceInfo;
import com.sn.platform.module.security.controller.admin.videoMonitoring.monitoringPoint.vo.hk.HkFacePic;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import com.sn.platform.module.security.service.facegroup.FaceGroupService;
import com.sn.platform.module.security.service.personnel.PersonnelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.*;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 同步海康人脸信息实现类
 * @author ZHH
 * @date 2023/7/24
 */

@Slf4j
@Service
public class HkBaseFaceInfoServiceImpl implements SyncFaceInfoService {


    @Autowired
    private HkBaseApi hkBaseApi;

    @Autowired
    private FaceGroupService faceGroupService;

    @Autowired
    private PersonnelService personnelService;

    @Autowired
    private FileApi fileApi;

    @Autowired
    private DeviceApi deviceApi;
    private final static String CODE = "HK";


    @PostConstruct
    private void init() {
        //注册类型
        FaceInfoFactory.register(CODE, this);
    }

    @Override
    public void addPersonnelToGroup(String personnelId, String groupId){
        try {
            //调用平台新增人员至人脸组接口
            faceGroupService.addPersonnelToGroup(personnelId, groupId);
            PersonnelDO personnel = personnelService.getPersonnel(personnelId);
            FaceGroupDO faceGroup = faceGroupService.getFaceGroup(groupId);
            String url = "/api/frs/v1/face/single/addition";
            //构造请求体参数
            HkFaceInfo hkFaceInfo = new HkFaceInfo();
            hkFaceInfo.setName(personnel.getName());
            hkFaceInfo.setSex(personnel.getGender());
            //通过文件名下载文件并转为base64,传到海康
            CommonResult<byte[]> byteByUrl = fileApi.getByteByUrl(personnel.getPictureUrl());
            if (byteByUrl.isError()) {
                throw exception("获取人脸图片内容异常");
            }
            //todo
            String pic = Arrays.toString(Base64.getEncoder().encode(byteByUrl.getData()));
            HkFacePic hkFacePic = new HkFacePic();
            hkFacePic.setFaceBinaryData(pic);

            HashMap<String, Object> hashMap = new HashMap<>(4);
            hashMap.put("faceGroupIndexCode", faceGroup.getIndexCode());
            hashMap.put("faceInfo", hkFaceInfo);
            hashMap.put("facePic", hkFacePic);
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest(url, hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("调用同步新增人脸信息异常");
            }
            //获取返回data中的indexCode,更新进人脸组实体中
            Map<String,String> data = (Map<String, String>) jsonObject.get("data");
            String indexCode = data.get("indexCode");
            personnel.setIndexCode(indexCode);
            //把人脸唯一标识更新进人员信息中
            PersonnelUpdateReqVO updateReqVO = new PersonnelUpdateReqVO();
            BeanUtils.copyProperties(personnel,updateReqVO);
            personnelService.updatePersonnel(updateReqVO);
        } catch (Exception e) {
            log.error("同步新增人脸信息异常",e);
            throw exception("同步新增人脸信息异常");
        }
    }


    @Override
    public void removePersonnelFromGroup(String personnelIds,String groupId){
        try {
            //调用平台从人脸组移除人员的接口
            faceGroupService.deletePersonnelFromGroup(personnelIds,groupId);
            //ids切割查询出每个人员的indexCode
            String[] split = personnelIds.split(",");
            List<String> list = Lists.newArrayList();
            for (String s : split) {
                PersonnelDO personnel = personnelService.getPersonnel(s);
                list.add(personnel.getIndexCode());
            }
            //查询人脸组的faceGroupIndexCode
            FaceGroupDO faceGroup =  faceGroupService.getFaceGroup(groupId);

            String url = "/api/frs/v1/face/deletion";
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>(2);
            hashMap.put("indexCodes", list);
            hashMap.put("faceGroupIndexCode", faceGroup.getIndexCode());
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest(url, hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("调用同步删除人脸信息异常");
            }
        } catch (Exception e) {
            log.error("同步删除人脸信息异常",e);
            throw exception("同步删除人脸信息异常");
        }
    }


    @Override
    public void updatePersonnel(PersonnelUpdateReqVO updateReqVO) {
        try {
            //调用平台新增人员至人脸组接口
            personnelService.updatePersonnel(updateReqVO);

            String url = "/api/frs/v1/face/single/update";
            //构造请求体参数
            HkFaceInfo hkFaceInfo = new HkFaceInfo();
            hkFaceInfo.setName(updateReqVO.getName());
            HkFacePic hkFacePic = new HkFacePic();
            hkFacePic.setFaceUrl(updateReqVO.getPictureUrl());

            HashMap<String, Object> hashMap = new HashMap<>(4);
            hashMap.put("indexCode", updateReqVO.getIndexCode());
            hashMap.put("faceInfo", hkFaceInfo);
            hashMap.put("facePic", hkFacePic);
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest(url, hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("调用同步修改人脸信息异常");
            }
        } catch (Exception e) {
            log.error("同步修改人脸信息异常",e);
            throw exception("同步修改人脸信息异常");
        }
    }


    //第一版需求
    /*@Override
    public CommonResult captureSearch(CaptureSearchRequestVo requestVo){
        *//*String url = "/api/frs/v1/application/captureSearch";
        String response = hkBaseApi.postJsonRequest(url, requestVo);
        JSONObject jsonObject = JSONObject.parseObject(response);
        if (!"0".equals(jsonObject.get("code"))) {
            throw exception("调用以图搜图接口异常");
        }
        String data = (String) jsonObject.get("data");
        CaptureSearchResponseVo responseVo = JSONObject.parseObject(data, CaptureSearchResponseVo.class);
        //根据第三方标识符查询设备信息
        Device device = assetsFeign.getByDeviceNameEn(responseVo.getCameraIndexCode()).getData();
        //通行位置
        responseVo.setLocation(device.getDeviceLocation().getParentPaths() + "-" + device.getDeviceLocation().getName());
        return CommonResult.success(responseVo);*//*

        List<CaptureSearchData> captureSearchDataList = BetaJson.tempSearch(captureEventPath);
        JSONObject jsonObject = BetaJson.tempMap(captureSearchDataPath);
        CaptureSearchResponseVo captureSearchResponseVo = jsonObject.toJavaObject(CaptureSearchResponseVo.class);

        //对轨迹记录进行解析封装
        //人员轨迹list
        List<TrackVo> trackList = new ArrayList<>();
        //室内人员轨迹list
        List<CaptureSearchData> inTrackList = new ArrayList<>();
        //轨迹记录list
        List<CaptureSearchData> recordList = new ArrayList<>();
        TrackVo inTrackVo = null;
        for (CaptureSearchData captureSearchData : captureSearchDataList) {
            //根据海康摄像头标识符，查询出我们的设备信息
            Device device = assetsFeign.getByDeviceNameEn(captureSearchData.getCameraIndexCode()).getData();
            if (device==null) continue;
            //获取设备摄像头的位置 获取 parentPath+name拼接起来后去掉首级”科考码头-“的位置path
            String parentPaths = device.getDeviceLocation().getParentPaths();
            String path = device.getDeviceLocation().getParentPaths() + "-" + device.getDeviceLocation().getName();
            //去掉第一层级 科考码头-
            String newPath = path.substring(path.indexOf("-")+1);
            //把摄像头位置重新set入轨迹记录中
            captureSearchData.setLocation(newPath);
            //判断摄像头设备的空间位置是否在室外
            if (StringUtils.contains(parentPaths, OUTDOOR)) {
                TrackVo outTrackVo = TrackVo.builder()
                        .code(captureSearchData.getCameraIndexCode())
                        .eventTime(captureSearchData.getCaptureTime())
                        .location(newPath)
                        .photoUrl(captureSearchData.getBkgPicUrl())
                        .type(OUTDOOR).build();
                trackList.add(outTrackVo);
            } else {
                inTrackList.add(captureSearchData);
                inTrackVo = TrackVo.builder()
                        .code(device.getDeviceLocation().getDeviceLocationCode())
                        .location(newPath)
                        .type(INDOOR).build();
            }
            //把设置了通行位置的抓拍记录放入轨迹记录list中
            recordList.add(captureSearchData);
        }
        //室内通行记录结果添加
        inTrackVo.setResult(inTrackList);
        trackList.add(inTrackVo);
        //更新返回数据中的结果集
        captureSearchResponseVo.setList(recordList);

        HashMap<String, Object> hashMap = new HashMap<>(4);
        hashMap.put("record", captureSearchResponseVo);
        hashMap.put("track", trackList);
        return CommonResult.success(hashMap);

    }*/

    @Override
    public HashMap<String, Object> captureSearch(CaptureSearchRequestVo requestVo) {
        String url = "/api/frs/v1/application/captureSearch";
        //转一下ISO时间
        String isoStartTime = DateIosUtils.timeToISO(requestVo.getStartTime());
        String isoEndTime = DateIosUtils.timeToISO(requestVo.getEndTime());
        requestVo.setStartTime(isoStartTime);
        requestVo.setEndTime(isoEndTime);
//        requestVo.setFacePicBinaryData("/9j/4AClW0lEOjEwMTIwLGV2dDoxXQpbc2NlbmVfaWQ6MF0KW2ZhY2Ugb3JnIHJlY3Q6MC4zMzY1KDQzMCksIDAuMjk0NCgyMTIpLCAwLjAyOTIoMzcpLCAwLjA1MDAoMzYpXQpbZXJyb3JDb2RlOjB4MV0KW2ZhY2VTY29yZTozNV0KW2N1cklkeDowXQpbSnBlZ1F1YWxpdHk6OTVdCltiX2JnOjFdCv/gABBKRklGAAECAAABAAEAAP/bAEMAAgEBAQEBAgEBAQICAgICBAMCAgICBQQEAwQGBQYGBgUGBgYHCQgGBwkHBgYICwgJCgoKCgoGCAsMCwoMCQoKCv/bAEMBAgICAgICBQMDBQoHBgcKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCgoKCv/AABEIAFgAYAMBIgACEQEDEQH/3QAEAAb/xAAfAAABBQEBAQEBAQAAAAAAAAAAAQIDBAUGBwgJCgv/xAC1EAACAQMDAgQDBQUEBAAAAX0BAgMABBEFEiExQQYTUWEHInEUMoGRoQgjQrHBFVLR8CQzYnKCCQoWFxgZGiUmJygpKjQ1Njc4OTpDREVGR0hJSlNUVVZXWFlaY2RlZmdoaWpzdHV2d3h5eoOEhYaHiImKkpOUlZaXmJmaoqOkpaanqKmqsrO0tba3uLm6wsPExcbHyMnK0tPU1dbX2Nna4eLj5OXm5+jp6vHy8/T19vf4+fr/xAAfAQADAQEBAQEBAQEBAAAAAAAAAQIDBAUGBwgJCgv/xAC1EQACAQIEBAMEBwUEBAABAncAAQIDEQQFITEGEkFRB2FxEyIygQgUQpGhscEJIzNS8BVictEKFiQ04SXxFxgZGiYnKCkqNTY3ODk6Q0RFRkdISUpTVFVWV1hZWmNkZWZnaGlqc3R1dnd4eXqCg4SFhoeIiYqSk5SVlpeYmZqio6Slpqeoqaqys7S1tre4ubrCw8TFxsfIycrS09TV1tfY2dri4+Tl5ufo6ery8/T19vf4+fr/2gAMAwEAAhEDEQA/APcY8btzZBDcjH5U5RkK27GRzxTUUomRkADg5zg1ISOdvABOAR/WgXUDhB87YCtyFGfxrxP9tX9uLwt+xj4QtLu90rTbrxBrcDS+HdH1d53kvo1ZlaVYLfEnkhkZDMzIm7IDEqRXuenT6HYTjU/E1vezafao099babGGuJYo1LusQJwXKqQM8ZIr8J/2kf2k/H/7XHxj1v8AaT+IE0Md/wCI2RLDSbL/AI9NE02IbbXTbfgZihj2qW6yPukcs7MxiTbYpNo+l7//AIL0/tdwXTXEPwQ+DZBnZo45NF1YTJET9zemoiMnHRjEcZ74r5O+Ovxq8a/tEfFjxN8WPHbRQ3HifxDd6vNpNpPI9rZPO5byYhIxOxAQoJ64z3rjsSbgyjAY9Qcc1JA6zZXaqlSTtBoUES73LVpMI2VZIyVJydvYcflUmo6U00kOqWbSJcW0m+C8tmKTQMuCHVhypHUGorW4a0O8IXTP3dvJHsRXSaPFFNp63jKzQykkgDBOB0IPcZxVWQH3P/wTz/4LJa/pV9pv7OP7dniqPVPDc00Vp4X+K81nHFeaAzCGGKDVDGFFzYfIWNyytPEzMWMiHav6QappF3ol9Jp18qB0CkvHIsiSIwDI6OpKsjKysrAkMGBBIOa/n1uPDdhLqNuszLEl1aSRyEY8tiOArf7yf1r9pv8AgnF48uviZ/wTf+CHiPWJjNqWneFrzw/eyAnayaZqt7Y2uD3xZwWqntlT0zgMak2z18JkjC5B+7j1/GnxptDDJIGcf57U3ncwcZJIxz27/wBKeGygXawYjgj0I/8A1UFn/9D3NBkAsAG28EnPenI2SMAgkfdJwf1/zzUcalWK8kkHIPHepF5ABTr3zQD1Mb4puLP4K+PNQkuZreOy8B6zPNLay7JljSxmZtj87WwDhucda/Arw3HHc+FLJJJAZVsIsGM9BtXgDpjrX9F/wog0C+8f6Vpvi5YX0u7vUg1OGVQUkt2O2RWB4IKkgj3r+dfRdD1zwXcXHhDxro8unaroFxPpmr2UjASQXFvI0UkbAEjcroynHHy1LSWolC7Kcf8Ao7gsCWG4AgZA9Kmt9MUXsWQwUHBy3YjPX/PSuy8ceAbbw9f6Zp15HJFNPZNcuknVV8wxgnjuwb8jVe302DT44Z7uMBJT+7lbgk8Afpn8qXtIlulJMraNoEDSwyXKL5QkAcA4Cj1+lXr3WdHR8WETLsQrgjIJ4ySPXOealvbNI7mC0eV44b11iimP3Sxz8p/EdPyrnTpOpokrNA263cLOiD7gOQGI7LweenSkqibJdKSLcd7LcOLaTcsjthAB0PbrX7N/8EvbOzsv+CW/wDXTbsXNvP4a1mcTtb+W7St4j1bzww6sUnE0at/EkaHjNfi4UNjbtPdFohgFXYYAGeufTqc1+33/AAT1uNL1b/gmB+zhqOh3UM1vH8N7iFmtlIVZE1vU0mU7hncJ0mDHoW3Y+XFWpJiskepKsYB4AGemccfSpIwS5wBuU8AHp/hTSRx0A7c54p8PygqQcE5zjFMbP//R9xULlgqggHoTipU28LgDjnI5x7VGuAjdCBjOeacrEt82Mg4xg5oeoPQmillRldSRg54ODn61+WX/AAWC/ZhsPh5+3Ne+Pfh/p19NoXxc0GPxjKkcG5bXVZJ3ttVjVlJOPtapcYOCq30YxjDH9TIlAJycAgYA5wK+fv8AgoP4Z8YeMfAWqfEXwhMt1L+z7Lp00eiRxoBqx8RCyOsRTNLjaLaxPh65jKMqky3O/JjXZhWlywNKVvaK58HftEfA7x74t+FNn8dPCvhC8vU8LNe23jiG1i3y2Ni4tLi2uyigs0amS8Dt/CIwfWuU034KeJvi/wDAzwhqvgXwzfavqOr6hq2kRWWjWMlxcDUdPnFx5GxAT5k1kJvLQ8klAASRn7Q8E/tz+G/hb4Nu7j4g/sr+MrY3kj2t7N4T1HRdagk8sESJPFBemSJdrdXG05Ydq72x/aiuvhT4Asfjj+x3+yPc6u3jiG+bUH8M2iaVGt7alYkbUDCMvIGcglUaQ4I44NeFPG1acrSj+J9VDL8JWfNCWh8r/s5fsbePP2nfhNpfiXwf4Vmm0xdNn07U7zU9MniEssbjZcRZUbZVRkZWIxvR1buK+lP2fv8AgnJ8Dvgf8O9a8OX0t74i8R+LrBbLxR4q1uKMkRCYuqWsBBW2H3dwBJJHXGBXFa/+2j8b/GsL+JPjl+2dY22u6U9lbar8OvB/gTXNHvtFmufMFvFcXWsxwJKCI3GYxIOAd+AM+7+Hfi7H4f8Ahvp8NmLHxd8RPEVy1n4Z8Cjxjp+pXFq0abptR1qTTppRYadbqRJNI2JHysUY3uWTnrVMS29bJndhqOEjFO2qPin4JfsnfAvw1+1l8VtL/ao8J3eu/Dz4CeGX1HU9Ju7a/W01m+1DUbTTtDgvHsHW4WJlvVvdiNmRbc5Bj8wV+ifwe0G60D4n+JYNG8YvqPg7V/Bulal4S0rSrW1svD+mLdTvdkaXY20MSWkLmSZsbcv5jNJukJY8ToHgHwb8HprLw/H8Sri6+IXx00m18QfFPxlcsfMu4SDJp8ht8+Tbf6NHJLBbqAsEV7GCuOvrHgjQrLwvDGdLlkeCG2ht7R5H3HyIi5Qe3LtwOBxjpXoYarXq4uKe0Vr9xwYyjh8HllRWV5PT7/0RsoxdBtYqOMYHSniL5QWBAJOCOabKkYlaNcgFiUU9cHkU9QQu9cAMOme9e3c+Ssz/0vcN6rkbsYHGAaUtwNxAAPzHNRh8DAUkZ5BAz/n/AApSx5bIBJydooAsRMEGCDz2Poa4zwj8OviRY3HxW8BeNfH1lc+CfH2pXOq6bdeF9CibXIYr2I295Z3kupJcwYt44bMW5hhbKl9zLsVK62MgMQDg45J71NaS3CXkctuWE4cGJlGTntgHr9O9RKEJbgm09Dw3wt/wSusPiF8U4Pix4L8WTa9rk80dp4jl8Kaj4M0N5Yi8ZkiktBpNpGrtsUsM7icndkknC+C3wI/4KNeL/wBmNfBviv4NzWmvaP8AEjVbbxB4EtPAF/b2M5lcmS7n1WykmS6gWZCUe0mjgO87i5UEex2dxN8UviF4o0PT/jP4S/tDwnrcWk6za+GdJW11K2vpY/OaB34imkCsCSoPO4EllYD6a/ZS8R3Xgb4fp8Ir+8ltbeDUpF0ZZJGO5FVUKFiclmILe+a6VkdCvBTubU+JK1CTg4r8jxrwr+xJ+0V4d8bW/jLStK+Bmi/a5HM+o3cOp63eWZJ+ZowbaFJsZJANx26jGT6h8Iv2Wf2SoPjvqnxR+IVrpni3xHqiaTpfi27s/DlrpVnq0duZVQT20RkklwrxMY5LiRCbeAsGMaket+IfAfgfWdCm1L4i6tNp2k2zH7RdP4nn0y1jB4PmFZkiYez561heCdM+DunSRWn7PFnpni2OGYR29xoEMi2EcrEAKL1gYrl2YYxD5hyCDg1008ow0He2pw4jiDGzXxWXl/Vz4k17xd8TvhZpc/xC8eaj4duPH3xM+Num/C+8m8RwSf2dBdRWt7d3yrFBIhVPMsdNs7dVJ8lIkQDacV1mlfE/x9c6JDqOt/Akm9ljZprHRvE4lEKhiqvmeCIhSAGwclemTjJ+Wf8Ags3+0t8P/FHg7wl8Q/AvgX/hHrLwh+0MNQuvEdhrTXS65qJuJpL3UbeNwRFEDbMEfcfMVt+FBVa+1/Dxn8TaP4N8T3cAiu9V0W2mvEXlRNIjKyn05Bz7g18tOsqc5KDuk7X7n0FS+KtUkrNpaFPS9W1zV9pufDdvaKsIxK2oBhkdB9wfStVLS+jhDSQJtJAXy5A31wOv6V1GieHINMJDRp1+UgfKCef/ANVF1eWGlRSSayipDbSItzP5e4Qq4Uhmx/CC3J7demaSx1VGLwsGf//T9pDHbjHGeee1KHI2/Nkgc89cU0NHv3MwAxngUpZuCFOSeB161PNcByOdhyQQTkAjODjFc78Q/F+rW2iaz4T+Hr+d4im0K7+z3EbfLYyeS2xyw4MmcbVHQkE1H488dHw95fhbw8hudcvAFCxAMLNTwJGGc7jzgduCam+G/gqTwxc28+sv58jh1vS0oO4sDkE9WOOvpn3rzsTilF2ib0qTmeC6z4f8Y/sr/FBvj5pHw+13V/AHi7w3bWXxS8KiO4nv5ngZDaa5aoFKSXtmGlJVikjxPLEjAyCvrXwj8R/D3xN+G+m/FP4b/GvTPF/hjWg50jxVody/lvMgUyQSxvGk1rcpuTfbzpHMm5SygMM8prOl6r4Z0y60aXw7e+KfCN0rnU9NgRptVsC2d0kHQXEa4z5f+s4wN3FfFnxK/ZX/AGr/AIZa9qfxb/4J1/tDzWD6rP8AadY0Hw14hltoPEbIpO2eyuYXg+3jgYmXLE+rZbqy/OpYaHs6iuuhy4zK41588XZn6b+EfjNo+tXlnB8UvCuka9dWq4i1bWbQ3TRgD5dqygxoeByB6GuD/a5/bxs/EPhvVPhR8K/HMepeL9bsX0eS602ci08LadKCl3JG6nD6hJFugTbjyRKXyCqhvy98Lft8fGD4q6xN4Z+MP7a3ivw7r2nzSW2p6VrmqWXhWXT5lJjlhkW1gtAXBJVlfdzn1Na4/aI+BXwvu44U8bWfiHdIJpbLwMRftMzNuY+ejCBXJOSWkzk5NPH53iMRRdLD02m+v+RrgMmo06qq15ppdP8AMu/8FRbLQdG/ZQPg+wtbe00/QUjvLezhQJFEZLaeziRAOg/e8AcfL6iv038K6brtr4N0aPxCsi39jpunSanHcQ+XIt5dRreThlwNhWa4ZSoA2kFRwK/Nv9miXVf+ClH/AAUd8AaN418IQ+Hfh54Ahk8a6v4dS6a7mutN0cI1vHdv8qSPdX80EBVQqqkzAFiuX/VRRqmt3Dal4rmFxf6hNJqOqzSgDzLmWXeAfdRjOO4FfPvD1MPBRluz3J1o1qjcdi/OY/tL2kuFJX5GHRTgHH8/yqlqFstzpt5a3FtuhuoGinRjxKpBGD/ntT9WVg8dysxBDAKoPUnOSRjJoub1prb54RIx+9k4x35zzUNsk//U9mX5iAucdwxrE8c+NE8H2sVnp1oLzV78YsLPGQBux5jY5wDwB3NbcXb6f0rg/iP/AMlf8Nf9g1f/AEea5K8nGGhrRipSOi+Hfw/k0ZZvEGvXBuNXvI917dhsBSx3FUx+prsZNNjmhESxKEKYVFJB7DjNQWf/AB4t/uv/ACFaMP3oPx/nXhVG7nqU4pRKuk389tfHQ9SvG+0jc1ldEYM0aj2/jUfeH/AuhqHXPh5aeKL867Dq8+lauq4jvrWFSsoHQTKB+9HbJ5A4BqLUP+R30T/cv/8A0QK6i2++P+uX9RUJtFNJnnPjr4I/ss/tC6lLpn7cn7I/w88ZalN9njPjQ2lzp2q3EUACRr/aGmvb3LBV2rh3YbVVfuqBXh3xu/4InfsT+HPBlprvwK/aj+J/gW+13xFp+k6Po+r2+m+JrW7ubifDR2wn+xyp5cHmSfNLJhImJ3tw30V8Sf8Aj80/6t/MVS+O/wDyB/gN/wBl0sP/AE3XlaxxFeCtGRk6cGeU/s6fALSf2SvEt14x/Yc+EGjavr+r6RqHhTxL4p+K/j3Vi+qWFnf200jhbOJ4EeW7gwnkwxRRx24XDs7O3rulfEb/AIKJ6nrsUp+H37Oek6eyAuJ9e8R6lMpwSOEitg3IAxlcdcnpTPgZ/wAixY/9hHxJ/wCneeu90X7x/wCudEpzqPmk7scYqOxX8O3/AO1vqeqpd/FnxN8E7XRAxLWHgPwfriahNj7v+kX2pywwpnr+6dmAxhc5HTXUglilkUOrHJBzkj06Uw/8g7/gBpw/1Ev+5/Q1nJaFxbbP/9k=");
        String response = hkBaseApi.postJsonRequest(url, requestVo);
        JSONObject jsonObject = JSONObject.parseObject(response);
        if (!"0".equals(jsonObject.get("code"))) {
            throw exception("调用以图搜图接口异常");
        }
        CaptureSearchResponseVo captureSearchResponseVo = jsonObject.getObject("data", CaptureSearchResponseVo.class);
        //轨迹记录list
        List<CaptureSearchData> list = captureSearchResponseVo.getList();
        if (CollectionUtils.isEmpty(list)) {
            return new HashMap<>();
        }
        list.forEach(captureSearchData -> {
            //todo设备操作
            DeviceQueryRespDTO queryRespDTO = new DeviceQueryRespDTO().setDeviceCode(captureSearchData.getCameraIndexCode());
            CommonResult<DeviceRespDTO>  device = deviceApi.getByDeviceCode(queryRespDTO);
            if (device.isSuccess() && device.getData() != null) {
                captureSearchData.setDeviceCode(device.getData().getDeviceCode());
                String path = device.getData().getDevicePlace() + "-" + device.getData().getDeviceName();
                captureSearchData.setLocation(path);
            }
        });
        //更新返回数据中的结果集
        captureSearchResponseVo.setList(list);
        HashMap<String, Object> hashMap = new HashMap<>(4);
        hashMap.put("record", captureSearchResponseVo);
        return hashMap;
    }


    @Override
    public List<CaptureEventData> getCaptureEvent(String startTime, String endTime) {
        String url = "/api/frs/v1/event/face_capture/search";
        HashMap<String, Object> hashMap = new HashMap<>();
        String isoStartTime = DateIosUtils.timeToISO(startTime);
        String isoEndTime = DateIosUtils.timeToISO(endTime);
        hashMap.put("startTime", isoStartTime);
        hashMap.put("endTime", isoEndTime);
        String response = hkBaseApi.postJsonRequest(url, hashMap);
        JSONObject jsonObject = JSONObject.parseObject(response);
        if (!"0".equals(jsonObject.get("code"))) {
            throw exception("调用查询人脸抓拍事件接口异常");
        }
        String data = JSONObject.toJSONString(jsonObject.get("data"));
        CaptureEventResponseVo captureEventResponseVo = JSONObject.parseObject(data, CaptureEventResponseVo.class);
        return captureEventResponseVo.getList();
    }

}
