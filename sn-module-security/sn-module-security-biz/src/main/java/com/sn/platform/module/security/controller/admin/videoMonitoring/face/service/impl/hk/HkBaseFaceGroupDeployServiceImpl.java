package com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.impl.hk;

import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.sn.platform.module.security.api.hk.HkBaseApi;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeployVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory.FaceGroupDeployFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.SyncFaceGroupDeployService;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.vo.GroupDeployRequestVo;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import com.sn.platform.module.security.enums.security.GroupTypeEnum;
import com.sn.platform.module.security.service.deploydevicerelation.DeployDeviceRelationService;
import com.sn.platform.module.security.service.facegroup.FaceGroupService;
import com.sn.platform.module.security.service.facelist.FacelistService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 同步新增海康人脸组布控实现类
 * @author ZHH
 * @date 2023/7/26
 */
@Slf4j
@Service
public class HkBaseFaceGroupDeployServiceImpl implements SyncFaceGroupDeployService {


    @Autowired
    private FacelistService facelistService;

    @Autowired
    private FaceGroupService faceGroupService;

    @Autowired
    private DeployDeviceRelationService deployDeviceRelService;

    @Autowired
    private HkBaseApi hkBaseApi;



    private final static String CODE = "HK";

    @PostConstruct
    private void init() {
        //注册类型
        FaceGroupDeployFactory.register(CODE, this);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addFaceGroupDeploy(FaceGroupDeployVO faceGroupDeploy) throws Exception {
        //平台新增人脸组布控
        String result = facelistService.insertFaceList(faceGroupDeploy);
        if (StringUtils.isEmpty(result)) {
            throw exception("平台新增人脸组布控异常");
        }

        List<String> list = new ArrayList<>();
        String code = null;
        List<DeployDeviceRelationDO> deployDeviceRelationList = faceGroupDeploy.getDeployDeviceRelations();
        for (DeployDeviceRelationDO deployDeviceRelation : deployDeviceRelationList) {
            //平台新增组布控和设备关系
            deployDeviceRelation.setDeployId(result);
            deployDeviceRelService.insertDeployDeviceRel(deployDeviceRelation);
            //请求参数-抓拍点通道集合
            list.add(deployDeviceRelation.getCameraIndexCodes());
            if (StringUtils.isBlank(code)) {
                code = deployDeviceRelation.getCameraIndexCodes();
            } else {
                code += "," + deployDeviceRelation.getCameraIndexCodes();
            }
        }

        //通过组id查询组信息
        FaceGroupDO faceGroup = faceGroupService.getFaceGroup(faceGroupDeploy.getGroupId());

        //调用海康同步新增人脸组布控
        //请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        //请求参数
        String[] str = {faceGroup.getIndexCode()};
        String[] arr = new String[list.size()];
        GroupDeployRequestVo groupDeployRequestVo = GroupDeployRequestVo.builder()
                //识别计划名称
                .name(faceGroupDeploy.getName())
                //人脸分组唯一标识的集合
                .faceGroupIndexCodes(str)
                //抓拍点通道唯一标识的集合
                .cameraIndexCodes(list.toArray(arr))
                .recognitionResourceIndexCodes(code)
                //识别资源类型: 暂时默认传了 超脑SUPER_BRAIN
                .recognitionResourceType("SUPER_BRAIN")
                //相似度
                .threshold(Integer.parseInt(faceGroupDeploy.getSimilarity())).build();
        String response;
        //调用海康请求方法
        if (faceGroupDeploy.getGroupType().equals(GroupTypeEnum.BLACKLIST.getValue())) {
            response = hkBaseApi.postJsonRequest("/api/frs/v1/plan/recognition/black/addition", groupDeployRequestVo);
        } else {
            response = hkBaseApi.postJsonRequest("/api/frs/v1/plan/recognition/white/addition", groupDeployRequestVo);
        }
        JSONObject jsonObject = JSONObject.parseObject(response);
        //解析响应数据
        //fixme 模拟
//        if (!"0".equals(jsonObject.get("code"))) {
//            throw exception("调用同步新增人脸组接口异常");
//        }
//        //把返回的 识别计划的唯一标识 更新进人脸组布控中
//        String indexCode = (String) jsonObject.get("data");
        String indexCode = "jihua";
        faceGroupDeploy.setIndexCode(indexCode);
        facelistService.updateFaceList(faceGroupDeploy);
    }

    @Override
    public void deleteFaceGroupDeploy(FaceGroupDeployVO faceGroupDeploy) throws Exception {
        //平台删除人脸组布控
        Boolean result = facelistService.deleteFaceList(faceGroupDeploy.getId());
        if (result == false) {
            throw exception("平台删除人脸组布控异常");
        }
        //平台删除组布控和设备关联关系
        List<DeployDeviceRelationDO> deployDeviceRelationList = faceGroupDeploy.getDeployDeviceRelations();
        for (DeployDeviceRelationDO deployDeviceRelation : deployDeviceRelationList) {
            //删除平台组布控和设备关系
            deployDeviceRelService.deleteDeployDeviceRel(deployDeviceRelation);
        }

        //调用海康同步新增人脸组布控
        //请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        //请求参数
        HashMap<String, Object> hashMap = new HashMap<>();
        List<String> list = Lists.newArrayList();
        list.add(faceGroupDeploy.getIndexCode());
        hashMap.put("indexCodes", list);
        String response;
        //调用海康请求方法
        if (faceGroupDeploy.getGroupType().equals(GroupTypeEnum.BLACKLIST.getValue())) {
            response = hkBaseApi.postJsonRequest("/api/frs/v1/plan/recognition/black/deletion", hashMap);
        } else {
            response = hkBaseApi.postJsonRequest("/api/frs/v1/plan/recognition/white/deletion", hashMap);
        }
        JSONObject jsonObject = JSONObject.parseObject(response);
        if (!"0".equals(jsonObject.get("code"))) {
            throw exception("调用同步删除人脸组接口异常");
        }
    }


    @Override
    public void updateFaceGroupDeploy(FaceGroupDeployVO faceGroupDeploy) throws Exception {
        //平台修改人脸组布控
        facelistService.updateFaceList(faceGroupDeploy);
        List<String> list = new ArrayList<>();
        List<DeployDeviceRelationDO> deployDeviceRelationList = faceGroupDeploy.getDeployDeviceRelations();
        for (DeployDeviceRelationDO deployDeviceRelation : deployDeviceRelationList) {
            //更新平台组布控和设备关联关系表
            deployDeviceRelService.deleteDeployDeviceRel(deployDeviceRelation);
            deployDeviceRelService.insertDeployDeviceRel(deployDeviceRelation);
            //请求参数-抓拍点通道集合
            list.add(deployDeviceRelation.getCameraIndexCodes());
        }
        //通过组id查询组信息
        FaceGroupDO faceGroup = faceGroupService.getFaceGroup(faceGroupDeploy.getGroupId());
        String url;
        if (faceGroupDeploy.getGroupType().equals(GroupTypeEnum.BLACKLIST.getValue())) {
            url = "/api/frs/v1/plan/recognition/black/update";
        } else {
            url = "/api/frs/v1/plan/recognition/white/update";
        }
        //构造请求体参数
        //请求参数
        String[] str = {faceGroup.getIndexCode()};
        GroupDeployRequestVo groupDeployRequestVo = GroupDeployRequestVo.builder()
                //识别计划名称
                .name(faceGroupDeploy.getName())
                //人脸分组唯一标识的集合
                .faceGroupIndexCodes(str)
                //抓拍点通道唯一标识的集合
                .cameraIndexCodes((String[]) list.toArray())
                //识别资源类型
                .recognitionResourceType("SUPER_BRAIN")
                //相似度
                .threshold(Integer.parseInt(faceGroupDeploy.getSimilarity()))
                .build();
        //调用海康请求方法
        String response = hkBaseApi.postJsonRequest(url, groupDeployRequestVo);
        JSONObject jsonObject = JSONObject.parseObject(response);
        if (!"0".equals(jsonObject.get("code"))) {
            throw exception("调用同步修改人脸组布控接口异常");
        }
    }
}
