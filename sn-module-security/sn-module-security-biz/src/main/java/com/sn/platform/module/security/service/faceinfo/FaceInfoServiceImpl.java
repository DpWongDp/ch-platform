package com.sn.platform.module.security.service.faceinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.common.util.number.IdGenerator;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoCreateReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoExportReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoUpdateReqVO;
import com.sn.platform.module.security.convert.faceinfo.FaceInfoConvert;
import com.sn.platform.module.security.dal.dataobject.faceinfo.FaceInfoDO;
import com.sn.platform.module.security.dal.mysql.faceinfo.FaceInfoMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.sn.platform.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.FACE_INFO_NOT_EXISTS;

/**
 * 人脸信息 Service 实现类
 *
 * @author ZhangHH
 */
@Service
@Validated
public class FaceInfoServiceImpl implements FaceInfoService {

    @Resource
    private FaceInfoMapper faceInfoMapper;

    @Override
    public String createFaceInfo(FaceInfoCreateReqVO createReqVO) {
        // 插入
        FaceInfoDO faceInfo = FaceInfoConvert.INSTANCE.convert(createReqVO);
        faceInfo.setId(IdGenerator.getGeneratorId());
        faceInfoMapper.insert(faceInfo);
        // 返回
        return faceInfo.getId();
    }

    @Override
    public void updateFaceInfo(FaceInfoUpdateReqVO updateReqVO) {
        // 校验存在
        validateFaceInfoExists(updateReqVO.getId());
        // 更新
        FaceInfoDO updateObj = FaceInfoConvert.INSTANCE.convert(updateReqVO);
        faceInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteFaceInfo(String id) {
        // 校验存在
        validateFaceInfoExists(id);
        // 删除
        faceInfoMapper.deleteById(id);
    }

    private void validateFaceInfoExists(String id) {
        if (faceInfoMapper.selectById(id) == null) {
            throw exception(FACE_INFO_NOT_EXISTS);
        }
    }

    @Override
    public FaceInfoDO getFaceInfo(String id) {
        return faceInfoMapper.selectById(id);
    }

    @Override
    public List<FaceInfoDO> getFaceInfoList(Collection<String> ids) {
        return faceInfoMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<FaceInfoDO> getFaceInfoPage(FaceInfoPageReqVO pageReqVO) {
        return faceInfoMapper.selectPage(pageReqVO);
    }

    @Override
    public List<FaceInfoDO> getFaceInfoList(FaceInfoExportReqVO exportReqVO) {
        return faceInfoMapper.selectList(exportReqVO);
    }

}
