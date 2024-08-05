package com.sn.platform.module.risk.service.form;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.form.vo.FormInfoCreateReqVO;
import com.sn.platform.module.risk.controller.admin.form.vo.FormInfoExportReqVO;
import com.sn.platform.module.risk.controller.admin.form.vo.FormInfoPageReqVO;
import com.sn.platform.module.risk.controller.admin.form.vo.FormInfoUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.form.FormInfoDO;
import com.sn.platform.module.risk.dal.mysql.form.FormInfoMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.date.LocalDateTimeUtils.buildBetweenTime;
import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomLongId;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.FORM_INFO_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link FormInfoServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(FormInfoServiceImpl.class)
public class FormInfoServiceImplTest extends BaseDbUnitTest {

    @Resource
    private FormInfoServiceImpl formInfoService;

    @Resource
    private FormInfoMapper formInfoMapper;

    @Test
    public void testCreateFormInfo_success() {
        // 准备参数
        FormInfoCreateReqVO reqVO = randomPojo(FormInfoCreateReqVO.class);

        // 调用
        Long formInfoId = formInfoService.createFormInfo(reqVO);
        // 断言
        assertNotNull(formInfoId);
        // 校验记录的属性是否正确
        FormInfoDO formInfo = formInfoMapper.selectById(formInfoId);
        assertPojoEquals(reqVO, formInfo);
    }

    @Test
    public void testUpdateFormInfo_success() {
        // mock 数据
        FormInfoDO dbFormInfo = randomPojo(FormInfoDO.class);
        formInfoMapper.insert(dbFormInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        FormInfoUpdateReqVO reqVO = randomPojo(FormInfoUpdateReqVO.class, o -> {
            o.setId(dbFormInfo.getId()); // 设置更新的 ID
        });

        // 调用
        formInfoService.updateFormInfo(reqVO);
        // 校验是否更新正确
        FormInfoDO formInfo = formInfoMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, formInfo);
    }

    @Test
    public void testUpdateFormInfo_notExists() {
        // 准备参数
        FormInfoUpdateReqVO reqVO = randomPojo(FormInfoUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> formInfoService.updateFormInfo(reqVO), FORM_INFO_NOT_EXISTS);
    }

    @Test
    public void testDeleteFormInfo_success() {
        // mock 数据
        FormInfoDO dbFormInfo = randomPojo(FormInfoDO.class);
        formInfoMapper.insert(dbFormInfo);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbFormInfo.getId();

        // 调用
        formInfoService.deleteFormInfo(id);
       // 校验数据不存在了
       assertNull(formInfoMapper.selectById(id));
    }

    @Test
    public void testDeleteFormInfo_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> formInfoService.deleteFormInfo(id), FORM_INFO_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFormInfoPage() {
       // mock 数据
       FormInfoDO dbFormInfo = randomPojo(FormInfoDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setType(null);
           o.setDeviceType(null);
           o.setEnabled(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       formInfoMapper.insert(dbFormInfo);
       // 测试 code 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setCode(null)));
       // 测试 name 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setName(null)));
       // 测试 type 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setType(null)));
       // 测试 deviceType 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setDeviceType(null)));
       // 测试 enabled 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setEnabled(null)));
       // 测试 desc 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setCreateTime(null)));
       // 准备参数
       FormInfoPageReqVO reqVO = new FormInfoPageReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setType(null);
       reqVO.setDeviceType(null);
       reqVO.setEnabled(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<FormInfoDO> pageResult = formInfoService.getFormInfoPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbFormInfo, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetFormInfoList() {
       // mock 数据
       FormInfoDO dbFormInfo = randomPojo(FormInfoDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setType(null);
           o.setDeviceType(null);
           o.setEnabled(null);
           o.setDescription(null);
           o.setCreateTime(null);
       });
       formInfoMapper.insert(dbFormInfo);
       // 测试 code 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setCode(null)));
       // 测试 name 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setName(null)));
       // 测试 type 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setType(null)));
       // 测试 deviceType 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setDeviceType(null)));
       // 测试 enabled 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setEnabled(null)));
       // 测试 desc 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setDescription(null)));
       // 测试 createTime 不匹配
       formInfoMapper.insert(cloneIgnoreId(dbFormInfo, o -> o.setCreateTime(null)));
       // 准备参数
       FormInfoExportReqVO reqVO = new FormInfoExportReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setType(null);
       reqVO.setDeviceType(null);
       reqVO.setEnabled(null);
       reqVO.setDescription(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<FormInfoDO> list = formInfoService.getFormInfoList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbFormInfo, list.get(0));
    }

}
