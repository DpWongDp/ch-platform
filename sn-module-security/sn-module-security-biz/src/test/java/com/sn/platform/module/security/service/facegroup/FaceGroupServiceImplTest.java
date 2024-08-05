package com.sn.platform.module.security.service.facegroup;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupCreateReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupExportReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupPageReqVO;
import com.sn.platform.module.security.controller.admin.facegroup.vo.FaceGroupUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.facegroup.FaceGroupDO;
import com.sn.platform.module.security.dal.mysql.facegroup.FaceGroupMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.FACE_GROUP_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link FaceGroupServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(FaceGroupServiceImpl.class)
public class FaceGroupServiceImplTest extends BaseDbUnitTest {

    @Resource
    private FaceGroupServiceImpl faceGroupService;

    @Resource
    private FaceGroupMapper faceGroupMapper;

    @Test
    public void testCreateFaceGroup_success() {
        // 准备参数
        FaceGroupCreateReqVO reqVO = randomPojo(FaceGroupCreateReqVO.class);

        // 调用
        String faceGroupId = faceGroupService.createFaceGroup(reqVO);
        // 断言
        assertNotNull(faceGroupId);
        // 校验记录的属性是否正确
        FaceGroupDO faceGroup = faceGroupMapper.selectById(faceGroupId);
        assertPojoEquals(reqVO, faceGroup);
    }

    @Test
    public void testUpdateFaceGroup_success() {
        // mock 数据
        FaceGroupDO dbFaceGroup = randomPojo(FaceGroupDO.class);
        faceGroupMapper.insert(dbFaceGroup);// @Sql: 先插入出一条存在的数据
        // 准备参数
        FaceGroupUpdateReqVO reqVO = randomPojo(FaceGroupUpdateReqVO.class, o -> {
            o.setId(dbFaceGroup.getId()); // 设置更新的 ID
        });

        // 调用
        faceGroupService.updateFaceGroup(reqVO);
        // 校验是否更新正确
        FaceGroupDO faceGroup = faceGroupMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, faceGroup);
    }

    @Test
    public void testUpdateFaceGroup_notExists() {
        // 准备参数
        FaceGroupUpdateReqVO reqVO = randomPojo(FaceGroupUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> faceGroupService.updateFaceGroup(reqVO), FACE_GROUP_NOT_EXISTS);
    }

    @Test
    public void testDeleteFaceGroup_success() {
        // mock 数据
        FaceGroupDO dbFaceGroup = randomPojo(FaceGroupDO.class);
        faceGroupMapper.insert(dbFaceGroup);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbFaceGroup.getId();

        // 调用
        faceGroupService.deleteFaceGroup(id);
       // 校验数据不存在了
       assertNull(faceGroupMapper.selectById(id));
    }

    @Test
    public void testDeleteFaceGroup_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
        assertServiceException(() -> faceGroupService.deleteFaceGroup(id), FACE_GROUP_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFaceGroupPage() {
       // mock 数据
       FaceGroupDO dbFaceGroup = randomPojo(FaceGroupDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setDescription(null);
           o.setIndexCode(null);
           o.setCreateTime(null);
           o.setRemarks(null);
       });
       faceGroupMapper.insert(dbFaceGroup);
       // 测试 name 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setName(null)));
       // 测试 description 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setDescription(null)));
       // 测试 indexCode 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setIndexCode(null)));
       // 测试 createTime 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setRemarks(null)));
       // 准备参数
       FaceGroupPageReqVO reqVO = new FaceGroupPageReqVO();
       reqVO.setName(null);
       reqVO.setDescription(null);
       reqVO.setIndexCode(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);

       // 调用
       PageResult<FaceGroupDO> pageResult = faceGroupService.getFaceGroupPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbFaceGroup, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFaceGroupList() {
       // mock 数据
       FaceGroupDO dbFaceGroup = randomPojo(FaceGroupDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setDescription(null);
           o.setIndexCode(null);
           o.setCreateTime(null);
           o.setRemarks(null);
       });
       faceGroupMapper.insert(dbFaceGroup);
       // 测试 name 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setName(null)));
       // 测试 description 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setDescription(null)));
       // 测试 indexCode 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setIndexCode(null)));
       // 测试 createTime 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       faceGroupMapper.insert(cloneIgnoreId(dbFaceGroup, o -> o.setRemarks(null)));
       // 准备参数
       FaceGroupExportReqVO reqVO = new FaceGroupExportReqVO();
       reqVO.setName(null);
       reqVO.setDescription(null);
       reqVO.setIndexCode(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);

       // 调用
       List<FaceGroupDO> list = faceGroupService.getFaceGroupList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbFaceGroup, list.get(0));
    }

}
