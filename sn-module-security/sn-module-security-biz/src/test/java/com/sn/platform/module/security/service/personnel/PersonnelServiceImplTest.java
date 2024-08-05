package com.sn.platform.module.security.service.personnel;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelCreateReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelExportReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelPageReqVO;
import com.sn.platform.module.security.controller.admin.personnel.vo.PersonnelUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.personnel.PersonnelDO;
import com.sn.platform.module.security.dal.mysql.personnel.PersonnelMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.PERSONNEL_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link PersonnelServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(PersonnelServiceImpl.class)
public class PersonnelServiceImplTest extends BaseDbUnitTest {

    @Resource
    private PersonnelServiceImpl personnelService;

    @Resource
    private PersonnelMapper personnelMapper;

    @Test
    public void testCreatePersonnel_success() throws Exception {
        // 准备参数
        PersonnelCreateReqVO reqVO = randomPojo(PersonnelCreateReqVO.class);

        // 调用
        String personnelId = personnelService.createPersonnel(reqVO);
        // 断言
        assertNotNull(personnelId);
        // 校验记录的属性是否正确
        PersonnelDO personnel = personnelMapper.selectById(personnelId);
        assertPojoEquals(reqVO, personnel);
    }

    @Test
    public void testUpdatePersonnel_success() {
        // mock 数据
        PersonnelDO dbPersonnel = randomPojo(PersonnelDO.class);
        personnelMapper.insert(dbPersonnel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        PersonnelUpdateReqVO reqVO = randomPojo(PersonnelUpdateReqVO.class, o -> {
            o.setId(dbPersonnel.getId()); // 设置更新的 ID
        });

        // 调用
//        personnelService.updatePersonnel(reqVO);
        // 校验是否更新正确
        PersonnelDO personnel = personnelMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, personnel);
    }

    @Test
    public void testUpdatePersonnel_notExists() {
        // 准备参数
        PersonnelUpdateReqVO reqVO = randomPojo(PersonnelUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> personnelService.updatePersonnel(reqVO), PERSONNEL_NOT_EXISTS);
    }

    @Test
    public void testDeletePersonnel_success() {
        // mock 数据
        PersonnelDO dbPersonnel = randomPojo(PersonnelDO.class);
        personnelMapper.insert(dbPersonnel);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbPersonnel.getId();

//        // 调用
//        personnelService.deletePersonnel(id);
       // 校验数据不存在了
       assertNull(personnelMapper.selectById(id));
    }

    @Test
    public void testDeletePersonnel_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
//        assertServiceException(() -> personnelService.deletePersonnel(id), PERSONNEL_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetPersonnelPage() {
       // mock 数据
       PersonnelDO dbPersonnel = randomPojo(PersonnelDO.class, o -> { // 等会查询到
           o.setThirdPartyName(null);
           o.setThirdPartyUniqueId(null);
           o.setName(null);
           o.setGender(null);
           o.setType(null);
           o.setJobNumber(null);
           o.setPhone(null);
           o.setCertificateType(null);
           o.setCertificateNumber(null);
           o.setEmail(null);
           o.setDepartment(null);
           o.setStatus(null);
           o.setPictureUrl(null);
           o.setCreateTime(null);
           o.setRemarks(null);
           o.setTagNumber(null);
           o.setIndexCode(null);
       });
       personnelMapper.insert(dbPersonnel);
       // 测试 thirdPartyName 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setThirdPartyName(null)));
       // 测试 thirdPartyUniqueId 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setThirdPartyUniqueId(null)));
       // 测试 name 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setName(null)));
       // 测试 gender 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setGender(null)));
       // 测试 type 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setType(null)));
       // 测试 jobNumber 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setJobNumber(null)));
       // 测试 phone 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setPhone(null)));
       // 测试 certificateType 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setCertificateType(null)));
       // 测试 certificateNumber 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setCertificateNumber(null)));
       // 测试 email 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setEmail(null)));
       // 测试 department 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setDepartment(null)));
       // 测试 status 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setStatus(null)));
       // 测试 pictureUrl 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setPictureUrl(null)));
       // 测试 createTime 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setRemarks(null)));
       // 测试 tagNumber 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setTagNumber(null)));
       // 测试 indexCode 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setIndexCode(null)));
       // 准备参数
       PersonnelPageReqVO reqVO = new PersonnelPageReqVO();
       reqVO.setName("");
       reqVO.setGender("");
       reqVO.setCertificateNumber("");
       reqVO.setGroupId("");
       reqVO.setPageNo(0);
       reqVO.setPageSize(0);
       reqVO.setName(null);
       reqVO.setGender(null);
       reqVO.setCertificateNumber(null);

       // 调用
       PageResult<PersonnelDO> pageResult = personnelService.getPersonnelPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbPersonnel, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetPersonnelList() {
       // mock 数据
       PersonnelDO dbPersonnel = randomPojo(PersonnelDO.class, o -> { // 等会查询到
           o.setThirdPartyName(null);
           o.setThirdPartyUniqueId(null);
           o.setName(null);
           o.setGender(null);
           o.setType(null);
           o.setJobNumber(null);
           o.setPhone(null);
           o.setCertificateType(null);
           o.setCertificateNumber(null);
           o.setEmail(null);
           o.setDepartment(null);
           o.setStatus(null);
           o.setPictureUrl(null);
           o.setCreateTime(null);
           o.setRemarks(null);
           o.setTagNumber(null);
           o.setIndexCode(null);
       });
       personnelMapper.insert(dbPersonnel);
       // 测试 thirdPartyName 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setThirdPartyName(null)));
       // 测试 thirdPartyUniqueId 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setThirdPartyUniqueId(null)));
       // 测试 name 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setName(null)));
       // 测试 gender 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setGender(null)));
       // 测试 type 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setType(null)));
       // 测试 jobNumber 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setJobNumber(null)));
       // 测试 phone 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setPhone(null)));
       // 测试 certificateType 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setCertificateType(null)));
       // 测试 certificateNumber 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setCertificateNumber(null)));
       // 测试 email 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setEmail(null)));
       // 测试 department 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setDepartment(null)));
       // 测试 status 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setStatus(null)));
       // 测试 pictureUrl 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setPictureUrl(null)));
       // 测试 createTime 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setCreateTime(null)));
       // 测试 remarks 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setRemarks(null)));
       // 测试 tagNumber 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setTagNumber(null)));
       // 测试 indexCode 不匹配
       personnelMapper.insert(cloneIgnoreId(dbPersonnel, o -> o.setIndexCode(null)));
       // 准备参数
       PersonnelExportReqVO reqVO = new PersonnelExportReqVO();
       reqVO.setThirdPartyName(null);
       reqVO.setThirdPartyUniqueId(null);
       reqVO.setName(null);
       reqVO.setGender(null);
       reqVO.setType(null);
       reqVO.setJobNumber(null);
       reqVO.setPhone(null);
       reqVO.setCertificateType(null);
       reqVO.setCertificateNumber(null);
       reqVO.setEmail(null);
       reqVO.setDepartment(null);
       reqVO.setStatus(null);
       reqVO.setPictureUrl(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setRemarks(null);
       reqVO.setTagNumber(null);
       reqVO.setIndexCode(null);

       // 调用
       List<PersonnelDO> list = personnelService.getPersonnelList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbPersonnel, list.get(0));
    }

}
