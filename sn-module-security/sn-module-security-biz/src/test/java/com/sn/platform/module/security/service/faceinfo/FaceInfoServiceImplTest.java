package com.sn.platform.module.security.service.faceinfo;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoCreateReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoExportReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoPageReqVO;
import com.sn.platform.module.security.controller.admin.faceinfo.vo.FaceInfoUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.faceinfo.FaceInfoDO;
import com.sn.platform.module.security.dal.mysql.faceinfo.FaceInfoMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomInteger;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.security.enums.ErrorCodeConstants.FACE_INFO_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link FaceInfoServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(FaceInfoServiceImpl.class)
public class FaceInfoServiceImplTest extends BaseDbUnitTest {

    @Resource
    private FaceInfoServiceImpl faceInfoService;

    @Resource
    private FaceInfoMapper faceInfoMapper;

    @Test
    public void testCreateFaceInfo_success() {
        // 准备参数
        FaceInfoCreateReqVO reqVO = randomPojo(FaceInfoCreateReqVO.class);

        // 调用
        String faceInfoId = faceInfoService.createFaceInfo(reqVO);
        // 断言
        assertNotNull(faceInfoId);
        // 校验记录的属性是否正确
        FaceInfoDO faceInfo = faceInfoMapper.selectById(faceInfoId);
        assertPojoEquals(reqVO, faceInfo);
    }

    @Test
    public void testUpdateFaceInfo_success() {
        // mock 数据
        FaceInfoDO dbFaceInfo = randomPojo(FaceInfoDO.class);
        faceInfoMapper.insert(dbFaceInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        FaceInfoUpdateReqVO reqVO = randomPojo(FaceInfoUpdateReqVO.class, o -> {
            o.setId(dbFaceInfo.getId()); // 设置更新的 ID
        });

        // 调用
        faceInfoService.updateFaceInfo(reqVO);
        // 校验是否更新正确
        FaceInfoDO faceInfo = faceInfoMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, faceInfo);
    }

    @Test
    public void testUpdateFaceInfo_notExists() {
        // 准备参数
        FaceInfoUpdateReqVO reqVO = randomPojo(FaceInfoUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> faceInfoService.updateFaceInfo(reqVO), FACE_INFO_NOT_EXISTS);
    }

    @Test
    public void testDeleteFaceInfo_success() {
        // mock 数据
        FaceInfoDO dbFaceInfo = randomPojo(FaceInfoDO.class);
        faceInfoMapper.insert(dbFaceInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbFaceInfo.getId();

        // 调用
        faceInfoService.deleteFaceInfo(id);
       // 校验数据不存在了
       assertNull(faceInfoMapper.selectById(id));
    }

    @Test
    public void testDeleteFaceInfo_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
        assertServiceException(() -> faceInfoService.deleteFaceInfo(id), FACE_INFO_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFaceInfoPage() {
       // mock 数据
       FaceInfoDO dbFaceInfo = randomPojo(FaceInfoDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setTaskType(null);
           o.setPersonnelId(null);
           o.setSimilarity(null);
           o.setAlarmLevel(null);
           o.setAlarmType(null);
           o.setListId(null);
           o.setCreateTime(null);
           o.setRemarks(null);
           o.setGroupType(null);
           o.setStartTime(null);
           o.setEndTime(null);
       });
       faceInfoMapper.insert(dbFaceInfo);
       // 测试 name 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setName(null)));
       // 测试 taskType 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setTaskType(null)));
       // 测试 personnelId 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setPersonnelId(null)));
       // 测试 similarity 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setSimilarity(null)));
       // 测试 alarmLevel 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setAlarmLevel(null)));
       // 测试 alarmType 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setAlarmType(null)));
       // 测试 listId 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setListId(null)));
       // 测试 createTime 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setRemarks(null)));
       // 测试 groupType 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setGroupType(null)));
       // 测试 startTime 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setEndTime(null)));
       // 准备参数
       FaceInfoPageReqVO reqVO = new FaceInfoPageReqVO();
       reqVO.setName(null);
       reqVO.setTaskType(null);
       reqVO.setPersonnelId(null);
       reqVO.setSimilarity(null);
       reqVO.setAlarmLevel(null);
       reqVO.setAlarmType(null);
       reqVO.setListId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);
       reqVO.setGroupType(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<FaceInfoDO> pageResult = faceInfoService.getFaceInfoPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbFaceInfo, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFaceInfoList() {
       // mock 数据
       FaceInfoDO dbFaceInfo = randomPojo(FaceInfoDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setTaskType(null);
           o.setPersonnelId(null);
           o.setSimilarity(null);
           o.setAlarmLevel(null);
           o.setAlarmType(null);
           o.setListId(null);
           o.setCreateTime(null);
           o.setRemarks(null);
           o.setGroupType(null);
           o.setStartTime(null);
           o.setEndTime(null);
       });
       faceInfoMapper.insert(dbFaceInfo);
       // 测试 name 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setName(null)));
       // 测试 taskType 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setTaskType(null)));
       // 测试 personnelId 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setPersonnelId(null)));
       // 测试 similarity 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setSimilarity(null)));
       // 测试 alarmLevel 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setAlarmLevel(null)));
       // 测试 alarmType 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setAlarmType(null)));
       // 测试 listId 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setListId(null)));
       // 测试 createTime 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setRemarks(null)));
       // 测试 groupType 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setGroupType(null)));
       // 测试 startTime 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       faceInfoMapper.insert(cloneIgnoreId(dbFaceInfo, o -> o.setEndTime(null)));
       // 准备参数
       FaceInfoExportReqVO reqVO = new FaceInfoExportReqVO();
       reqVO.setName(null);
       reqVO.setTaskType(null);
       reqVO.setPersonnelId(null);
       reqVO.setSimilarity(null);
       reqVO.setAlarmLevel(null);
       reqVO.setAlarmType(null);
       reqVO.setListId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);
       reqVO.setGroupType(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<FaceInfoDO> list = faceInfoService.getFaceInfoList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbFaceInfo, list.get(0));
    }

}
