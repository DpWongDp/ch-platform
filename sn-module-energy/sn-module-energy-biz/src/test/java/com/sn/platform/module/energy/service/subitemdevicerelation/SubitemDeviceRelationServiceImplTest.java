package com.sn.platform.module.energy.service.subitemdevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationCreateReqVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationExportReqVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationPageReqVO;
import com.sn.platform.module.energy.controller.admin.subitemdevicerelation.vo.SubitemDeviceRelationUpdateReqVO;
import com.sn.platform.module.energy.dal.dataobject.subitemdevicerelation.SubitemDeviceRelationDO;
import com.sn.platform.module.energy.dal.mysql.subitemdevicerelation.SubitemDeviceRelationMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.energy.enums.ErrorCodeConstants.SUBITEM_DEVICE_RELATION_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link SubitemDeviceRelationServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(SubitemDeviceRelationServiceImpl.class)
public class SubitemDeviceRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private SubitemDeviceRelationServiceImpl subitemDeviceRelationService;

    @Resource
    private SubitemDeviceRelationMapper subitemDeviceRelationMapper;

    @Test
    public void testCreateSubitemDeviceRelation_success() {
        // 准备参数
        SubitemDeviceRelationCreateReqVO reqVO = randomPojo(SubitemDeviceRelationCreateReqVO.class);

        // 调用
        Long subitemDeviceRelationId = subitemDeviceRelationService.createSubitemDeviceRelation(reqVO);
        // 断言
        assertNotNull(subitemDeviceRelationId);
        // 校验记录的属性是否正确
        SubitemDeviceRelationDO subitemDeviceRelation = subitemDeviceRelationMapper.selectById(subitemDeviceRelationId);
        assertPojoEquals(reqVO, subitemDeviceRelation);
    }

    @Test
    public void testUpdateSubitemDeviceRelation_success() {
        // mock 数据
        SubitemDeviceRelationDO dbSubitemDeviceRelation = randomPojo(SubitemDeviceRelationDO.class);
        subitemDeviceRelationMapper.insert(dbSubitemDeviceRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        SubitemDeviceRelationUpdateReqVO reqVO = randomPojo(SubitemDeviceRelationUpdateReqVO.class, o -> {
            o.setId(dbSubitemDeviceRelation.getId()); // 设置更新的 ID
        });

        // 调用
        subitemDeviceRelationService.updateSubitemDeviceRelation(reqVO);
        // 校验是否更新正确
        SubitemDeviceRelationDO subitemDeviceRelation = subitemDeviceRelationMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, subitemDeviceRelation);
    }

    @Test
    public void testUpdateSubitemDeviceRelation_notExists() {
        // 准备参数
        SubitemDeviceRelationUpdateReqVO reqVO = randomPojo(SubitemDeviceRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> subitemDeviceRelationService.updateSubitemDeviceRelation(reqVO), SUBITEM_DEVICE_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteSubitemDeviceRelation_success() {
        // mock 数据
        SubitemDeviceRelationDO dbSubitemDeviceRelation = randomPojo(SubitemDeviceRelationDO.class);
        subitemDeviceRelationMapper.insert(dbSubitemDeviceRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbSubitemDeviceRelation.getId();

        // 调用
        subitemDeviceRelationService.deleteSubitemDeviceRelation(id);
       // 校验数据不存在了
       assertNull(subitemDeviceRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteSubitemDeviceRelation_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> subitemDeviceRelationService.deleteSubitemDeviceRelation(id), SUBITEM_DEVICE_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSubitemDeviceRelationPage() {
       // mock 数据
       SubitemDeviceRelationDO dbSubitemDeviceRelation = randomPojo(SubitemDeviceRelationDO.class, o -> { // 等会查询到
           o.setSubitemId(null);
           o.setDeviceId(null);
           o.setType(null);
       });
       subitemDeviceRelationMapper.insert(dbSubitemDeviceRelation);
       // 测试 subitemId 不匹配
       subitemDeviceRelationMapper.insert(cloneIgnoreId(dbSubitemDeviceRelation, o -> o.setSubitemId(null)));
       // 测试 deviceId 不匹配
       subitemDeviceRelationMapper.insert(cloneIgnoreId(dbSubitemDeviceRelation, o -> o.setDeviceId(null)));
       // 测试 type 不匹配
       subitemDeviceRelationMapper.insert(cloneIgnoreId(dbSubitemDeviceRelation, o -> o.setType(null)));
       // 准备参数
       SubitemDeviceRelationPageReqVO reqVO = new SubitemDeviceRelationPageReqVO();
       reqVO.setSubitemId(null);
       reqVO.setDeviceId(null);
       reqVO.setType(null);

       // 调用
       PageResult<SubitemDeviceRelationDO> pageResult = subitemDeviceRelationService.getSubitemDeviceRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbSubitemDeviceRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetSubitemDeviceRelationList() {
       // mock 数据
       SubitemDeviceRelationDO dbSubitemDeviceRelation = randomPojo(SubitemDeviceRelationDO.class, o -> { // 等会查询到
           o.setSubitemId(null);
           o.setDeviceId(null);
           o.setType(null);
       });
       subitemDeviceRelationMapper.insert(dbSubitemDeviceRelation);
       // 测试 subitemId 不匹配
       subitemDeviceRelationMapper.insert(cloneIgnoreId(dbSubitemDeviceRelation, o -> o.setSubitemId(null)));
       // 测试 deviceId 不匹配
       subitemDeviceRelationMapper.insert(cloneIgnoreId(dbSubitemDeviceRelation, o -> o.setDeviceId(null)));
       // 测试 type 不匹配
       subitemDeviceRelationMapper.insert(cloneIgnoreId(dbSubitemDeviceRelation, o -> o.setType(null)));
       // 准备参数
       SubitemDeviceRelationExportReqVO reqVO = new SubitemDeviceRelationExportReqVO();
       reqVO.setSubitemId(null);
       reqVO.setDeviceId(null);
       reqVO.setType(null);

       // 调用
       List<SubitemDeviceRelationDO> list = subitemDeviceRelationService.getSubitemDeviceRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbSubitemDeviceRelation, list.get(0));
    }

}
