package com.sn.platform.module.security.service.facelist;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistCreateReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistExportReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistPageReqVO;
import com.sn.platform.module.security.controller.admin.facelist.vo.FacelistUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.facelist.FacelistDO;
import com.sn.platform.module.security.dal.mysql.facelist.FacelistMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.FACE_LIST_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link FacelistServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(FacelistServiceImpl.class)
public class FacelistServiceImplTest extends BaseDbUnitTest {

    @Resource
    private FacelistServiceImpl facelistService;

    @Resource
    private FacelistMapper facelistMapper;

    @Test
    public void testCreateFacelist_success() {
        // 准备参数
        FacelistCreateReqVO reqVO = randomPojo(FacelistCreateReqVO.class);

        // 调用
        String facelistId = facelistService.createFacelist(reqVO);
        // 断言
        assertNotNull(facelistId);
        // 校验记录的属性是否正确
        FacelistDO facelist = facelistMapper.selectById(facelistId);
        assertPojoEquals(reqVO, facelist);
    }

    @Test
    public void testUpdateFacelist_success() {
        // mock 数据
        FacelistDO dbFacelist = randomPojo(FacelistDO.class);
        facelistMapper.insert(dbFacelist);// @Sql: 先插入出一条存在的数据
        // 准备参数
        FacelistUpdateReqVO reqVO = randomPojo(FacelistUpdateReqVO.class, o -> {
            o.setId(dbFacelist.getId()); // 设置更新的 ID
        });

        // 调用
        facelistService.updateFacelist(reqVO);
        // 校验是否更新正确
        FacelistDO facelist = facelistMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, facelist);
    }

    @Test
    public void testUpdateFacelist_notExists() {
        // 准备参数
        FacelistUpdateReqVO reqVO = randomPojo(FacelistUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> facelistService.updateFacelist(reqVO), FACE_LIST_NOT_EXISTS);
    }

    @Test
    public void testDeleteFacelist_success() {
        // mock 数据
        FacelistDO dbFacelist = randomPojo(FacelistDO.class);
        facelistMapper.insert(dbFacelist);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbFacelist.getId();

        // 调用
        facelistService.deleteFacelist(id);
       // 校验数据不存在了
       assertNull(facelistMapper.selectById(id));
    }

    @Test
    public void testDeleteFacelist_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
        assertServiceException(() -> facelistService.deleteFacelist(id), FACE_LIST_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFacelistPage() {
       // mock 数据
       FacelistDO dbFacelist = randomPojo(FacelistDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setTaskType(null);
           o.setGroupType(null);
           o.setSimilarity(null);
           o.setAlarmLevel(null);
           o.setAlarmType(null);
           o.setCreator(null);
           o.setCreateTime(null);
           o.setUpdater(null);
           o.setRemarks(null);
           o.setGroupId(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setIndexCode(null);
           o.setJobNo(null);
           o.setDeployDeviceRelations(null);
       });
       facelistMapper.insert(dbFacelist);
       // 测试 name 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setName(null)));
       // 测试 taskType 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setTaskType(null)));
       // 测试 groupType 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setGroupType(null)));
       // 测试 similarity 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setSimilarity(null)));
       // 测试 alarmLevel 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setAlarmLevel(null)));
       // 测试 alarmType 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setAlarmType(null)));
       // 测试 createBy 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setCreator(null)));
       // 测试 createTime 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setCreateTime(null)));
       // 测试 updateBy 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setUpdater(null)));
       // 测试 remarks 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setRemarks(null)));
       // 测试 groupId 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setGroupId(null)));
       // 测试 startTime 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setEndTime(null)));
       // 测试 indexCode 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setIndexCode(null)));
       // 测试 jobNo 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setJobNo(null)));
       // 测试 deployDeviceRelations 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setDeployDeviceRelations(null)));
       // 准备参数
       FacelistPageReqVO reqVO = new FacelistPageReqVO();
       reqVO.setName(null);
       reqVO.setTaskType(null);
       reqVO.setGroupType(null);
       reqVO.setSimilarity(null);
       reqVO.setAlarmLevel(null);
       reqVO.setAlarmType(null);
       reqVO.setCreateBy(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setUpdateBy(null);
       reqVO.setRemarks(null);
       reqVO.setGroupId(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setIndexCode(null);
       reqVO.setJobNo(null);
       reqVO.setDeployDeviceRelations(null);

       // 调用
       PageResult<FacelistDO> pageResult = facelistService.getFacelistPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbFacelist, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFacelistList() {
       // mock 数据
       FacelistDO dbFacelist = randomPojo(FacelistDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setTaskType(null);
           o.setGroupType(null);
           o.setSimilarity(null);
           o.setAlarmLevel(null);
           o.setAlarmType(null);
           o.setCreator(null);
           o.setCreateTime(null);
           o.setUpdater(null);
           o.setRemarks(null);
           o.setGroupId(null);
           o.setStartTime(null);
           o.setEndTime(null);
           o.setIndexCode(null);
           o.setJobNo(null);
           o.setDeployDeviceRelations(null);
       });
       facelistMapper.insert(dbFacelist);
       // 测试 name 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setName(null)));
       // 测试 taskType 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setTaskType(null)));
       // 测试 groupType 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setGroupType(null)));
       // 测试 similarity 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setSimilarity(null)));
       // 测试 alarmLevel 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setAlarmLevel(null)));
       // 测试 alarmType 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setAlarmType(null)));
       // 测试 createBy 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setCreator(null)));
       // 测试 createTime 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setCreateTime(null)));
       // 测试 updateBy 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setUpdater(null)));
       // 测试 remarks 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setRemarks(null)));
       // 测试 groupId 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setGroupId(null)));
       // 测试 startTime 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setStartTime(null)));
       // 测试 endTime 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setEndTime(null)));
       // 测试 indexCode 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setIndexCode(null)));
       // 测试 jobNo 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setJobNo(null)));
       // 测试 deployDeviceRelations 不匹配
       facelistMapper.insert(cloneIgnoreId(dbFacelist, o -> o.setDeployDeviceRelations(null)));
       // 准备参数
       FacelistExportReqVO reqVO = new FacelistExportReqVO();
       reqVO.setName(null);
       reqVO.setTaskType(null);
       reqVO.setGroupType(null);
       reqVO.setSimilarity(null);
       reqVO.setAlarmLevel(null);
       reqVO.setAlarmType(null);
       reqVO.setCreateBy(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setUpdateBy(null);
       reqVO.setRemarks(null);
       reqVO.setGroupId(null);
       reqVO.setStartTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setIndexCode(null);
       reqVO.setJobNo(null);
       reqVO.setDeployDeviceRelations(null);

       // 调用
       List<FacelistDO> list = facelistService.getFacelistList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbFacelist, list.get(0));
    }

}
