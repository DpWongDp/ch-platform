package com.sn.platform.module.security.service.personnelgrouprelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationPageReqVO;
import com.sn.platform.module.security.controller.admin.personnelgrouprelation.vo.PersonnelGroupRelationUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.personnelgrouprelation.PersonnelGroupRelationDO;
import com.sn.platform.module.security.dal.mysql.personnelgrouprelation.PersonnelGroupRelationMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.PERSONNEL_GROUP_RELATION_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link PersonnelGroupRelationServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(PersonnelGroupRelationServiceImpl.class)
public class PersonnelGroupRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private PersonnelGroupRelationServiceImpl personnelGroupRelationService;

    @Resource
    private PersonnelGroupRelationMapper personnelGroupRelationMapper;

    @Test
    public void testCreatePersonnelGroupRelation_success() {
        // 准备参数
        PersonnelGroupRelationCreateReqVO reqVO = randomPojo(PersonnelGroupRelationCreateReqVO.class);

        // 调用
        String personnelGroupRelationId = personnelGroupRelationService.createPersonnelGroupRelation(reqVO);
        // 断言
        assertNotNull(personnelGroupRelationId);
        // 校验记录的属性是否正确
        PersonnelGroupRelationDO personnelGroupRelation = personnelGroupRelationMapper.selectById(personnelGroupRelationId);
        assertPojoEquals(reqVO, personnelGroupRelation);
    }

    @Test
    public void testUpdatePersonnelGroupRelation_success() {
        // mock 数据
        PersonnelGroupRelationDO dbPersonnelGroupRelation = randomPojo(PersonnelGroupRelationDO.class);
        personnelGroupRelationMapper.insert(dbPersonnelGroupRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        PersonnelGroupRelationUpdateReqVO reqVO = randomPojo(PersonnelGroupRelationUpdateReqVO.class, o -> {
            o.setPersonnelId(dbPersonnelGroupRelation.getPersonnelId()); // 设置更新的 ID
        });

        // 调用
        personnelGroupRelationService.updatePersonnelGroupRelation(reqVO);
        // 校验是否更新正确
        PersonnelGroupRelationDO personnelGroupRelation = personnelGroupRelationMapper.selectById(reqVO.getPersonnelId()); // 获取最新的
        assertPojoEquals(reqVO, personnelGroupRelation);
    }

    @Test
    public void testUpdatePersonnelGroupRelation_notExists() {
        // 准备参数
        PersonnelGroupRelationUpdateReqVO reqVO = randomPojo(PersonnelGroupRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> personnelGroupRelationService.updatePersonnelGroupRelation(reqVO), PERSONNEL_GROUP_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeletePersonnelGroupRelation_success() {
        // mock 数据
        PersonnelGroupRelationDO dbPersonnelGroupRelation = randomPojo(PersonnelGroupRelationDO.class);
        personnelGroupRelationMapper.insert(dbPersonnelGroupRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbPersonnelGroupRelation.getPersonnelId();

        // 调用
        personnelGroupRelationService.deletePersonnelGroupRelation(id);
       // 校验数据不存在了
       assertNull(personnelGroupRelationMapper.selectById(id));
    }

    @Test
    public void testDeletePersonnelGroupRelation_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
        assertServiceException(() -> personnelGroupRelationService.deletePersonnelGroupRelation(id), PERSONNEL_GROUP_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetPersonnelGroupRelationPage() {
       // mock 数据
       PersonnelGroupRelationDO dbPersonnelGroupRelation = randomPojo(PersonnelGroupRelationDO.class, o -> { // 等会查询到
           o.setCreateTime(null);
       });
       personnelGroupRelationMapper.insert(dbPersonnelGroupRelation);
       // 测试 createTime 不匹配
       personnelGroupRelationMapper.insert(cloneIgnoreId(dbPersonnelGroupRelation, o -> o.setCreateTime(null)));
       // 准备参数
       PersonnelGroupRelationPageReqVO reqVO = new PersonnelGroupRelationPageReqVO();
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<PersonnelGroupRelationDO> pageResult = personnelGroupRelationService.getPersonnelGroupRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbPersonnelGroupRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetPersonnelGroupRelationList() {
       // mock 数据
       PersonnelGroupRelationDO dbPersonnelGroupRelation = randomPojo(PersonnelGroupRelationDO.class, o -> { // 等会查询到
           o.setCreateTime(null);
       });
       personnelGroupRelationMapper.insert(dbPersonnelGroupRelation);
       // 测试 createTime 不匹配
       personnelGroupRelationMapper.insert(cloneIgnoreId(dbPersonnelGroupRelation, o -> o.setCreateTime(null)));
       // 准备参数
       PersonnelGroupRelationExportReqVO reqVO = new PersonnelGroupRelationExportReqVO();
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<PersonnelGroupRelationDO> list = personnelGroupRelationService.getPersonnelGroupRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbPersonnelGroupRelation, list.get(0));
    }

}
