package com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.impl.hk;

import com.alibaba.fastjson.JSONObject;
import com.sn.platform.module.security.api.hk.HkBaseApi;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupCreateReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupDeleteReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupUpdateReqVO;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.factory.FaceGroupFactory;
import com.sn.platform.module.security.controller.admin.videoMonitoring.face.service.SyncFaceGroupService;
import com.sn.platform.module.security.convert.facegroup.FaceGroupConvert;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import com.sn.platform.module.security.service.facegroup.FaceGroupService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 同步新增海康人脸组实现类
 * @author ZHH
 * @date 2023/7/25
 */


@Service
public class HkBaseFaceGroupServiceImpl implements SyncFaceGroupService {


    @Autowired
    private FaceGroupService faceGroupService;

    @Autowired
    private HkBaseApi hkBaseApi;



    private final static String CODE = "HK";

    @PostConstruct
    private void init() {
        //注册类型
        FaceGroupFactory.register(CODE, this);
    }


    @Override
    public void addFaceGroup(FaceGroupCreateReqVO createReqVO) throws Exception {
        try {
            //调用平台新增人脸组
            FaceGroupDO faceGroup = FaceGroupConvert.INSTANCE.convert(createReqVO);
            String result = faceGroupService.createFaceGroup(createReqVO);
            if (StringUtils.isEmpty(result)) {
                throw exception("平台新增人脸组异常");
            }

            String url = "/api/frs/v1/face/group/single/addition";
            //请求参数
            HashMap<String, String> hashMap = new HashMap<>(2);
            hashMap.put("name", faceGroup.getName());
            hashMap.put("description", faceGroup.getDescription());
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest(url, hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("调用同步新增人脸组接口异常");
            }
            //获取返回data中的indexCode,更新进人脸组实体中
            Map<String,String> data = (Map<String, String>) jsonObject.get("data");
            String indexCode = data.get("indexCode");
            faceGroup.setIndexCode(indexCode);
            faceGroup.setId(result);
            //调用平台新增人脸组
            FaceGroupUpdateReqVO updateReqVO = new FaceGroupUpdateReqVO();
            BeanUtils.copyProperties(faceGroup,updateReqVO);
            //调用平台更新人脸组
            faceGroupService.updateFaceGroup(updateReqVO);
        } catch (Exception e) {
            e.printStackTrace();
            throw exception("同步新增人脸组异常");
        }

    }



    @Override
    public void deleteFaceGroup(FaceGroupDeleteReqVO faceGroup) throws Exception {
        try {
            //调用平台删除人脸组
            faceGroupService.deleteFaceGroup(faceGroup.getId());
            String url = "/api/frs/v1/face/group/batch/deletion";
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>(2);
            List<String> list = new ArrayList<>();
            list.add(faceGroup.getIndexCode());
            hashMap.put("indexCodes", list);
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest(url, hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("调用同步删除人脸组接口异常");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw exception("同步删除人脸组异常");
        }
    }

    @Override
    public void updateFaceGroup(FaceGroupUpdateReqVO faceGroup) throws Exception {
        try {
            //调用平台更新人脸组
            FaceGroupUpdateReqVO updateReqVO = new FaceGroupUpdateReqVO();
            BeanUtils.copyProperties(faceGroup,updateReqVO);
            faceGroupService.updateFaceGroup(updateReqVO);
            String url = "/api/frs/v1/face/group/single/update";
            //请求参数
            HashMap<String, Object> hashMap = new HashMap<>(2);
            hashMap.put("name", faceGroup.getName());
            hashMap.put("description", faceGroup.getDescription());
            hashMap.put("indexCode", faceGroup.getIndexCode());
            //调用海康请求方法
            String response = hkBaseApi.postJsonRequest(url, hashMap);
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (!"0".equals(jsonObject.get("code"))) {
                throw exception("调用同步修改人脸组接口异常");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw exception("同步修改人脸组异常");
        }
    }
}
