package com.sn.platform.module.risk.service.casualphoto;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoCreateReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoExportReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoPageReqVO;
import com.sn.platform.module.risk.controller.admin.casualphoto.vo.CasualPhotoUpdateReqVO;
import com.sn.platform.module.risk.convert.casualphoto.CasualPhotoConvert;
import com.sn.platform.module.risk.dal.dataobject.casualphoto.CasualPhotoDO;
import com.sn.platform.module.risk.dal.mysql.casualphoto.CasualPhotoMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.CASUAL_PHOTO_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link CasualPhotoServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import({
        CasualPhotoServiceImpl.class
})
public class CasualPhotoServiceImplTest extends BaseDbUnitTest {

    @Resource
    private CasualPhotoServiceImpl casualPhotoService;

    @Resource
    private CasualPhotoMapper casualPhotoMapper;

    @Test
    public void testCreateCasualPhotoByMapper_success() {
        // 准备参数
        CasualPhotoCreateReqVO reqVO = randomPojo(CasualPhotoCreateReqVO.class);

        // 调用
        CasualPhotoDO casualPhotoDO = CasualPhotoConvert.INSTANCE.convert(reqVO);
        Integer casualPhotoId = casualPhotoMapper.insert(casualPhotoDO);
        // 断言
        assertNotNull(casualPhotoId);
        // 校验记录的属性是否正确
        CasualPhotoDO casualPhoto = casualPhotoMapper.selectById(casualPhotoId);
        assertPojoEquals(reqVO, casualPhoto);
    }


    @Test
    public void testCreateCasualPhoto_success() {
        // 准备参数
        CasualPhotoCreateReqVO reqVO = randomPojo(CasualPhotoCreateReqVO.class);

        // 调用
        Long casualPhotoId = casualPhotoService.createCasualPhoto(reqVO);
        // 断言
        assertNotNull(casualPhotoId);
        // 校验记录的属性是否正确
        CasualPhotoDO casualPhoto = casualPhotoMapper.selectById(casualPhotoId);
        assertPojoEquals(reqVO, casualPhoto);
    }

    @Test
    public void testUpdateCasualPhoto_success() {
        // mock 数据
        CasualPhotoDO dbCasualPhoto = randomPojo(CasualPhotoDO.class);
        casualPhotoMapper.insert(dbCasualPhoto);// @Sql: 先插入出一条存在的数据
        // 准备参数
        CasualPhotoUpdateReqVO reqVO = randomPojo(CasualPhotoUpdateReqVO.class, o -> {
            o.setId(dbCasualPhoto.getId()); // 设置更新的 ID
        });

        // 调用
        casualPhotoService.updateCasualPhoto(reqVO);
        // 校验是否更新正确
        CasualPhotoDO casualPhoto = casualPhotoMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, casualPhoto);
    }

    @Test
    public void testUpdateCasualPhoto_notExists() {
        // 准备参数
        CasualPhotoUpdateReqVO reqVO = randomPojo(CasualPhotoUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> casualPhotoService.updateCasualPhoto(reqVO), CASUAL_PHOTO_NOT_EXISTS);
    }

    @Test
    public void testDeleteCasualPhoto_success() {
        // mock 数据
        CasualPhotoDO dbCasualPhoto = randomPojo(CasualPhotoDO.class);
        casualPhotoMapper.insert(dbCasualPhoto);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbCasualPhoto.getId();

        // 调用
        casualPhotoService.deleteCasualPhoto(id);
        // 校验数据不存在了
        assertNull(casualPhotoMapper.selectById(id));
    }

    @Test
    public void testDeleteCasualPhoto_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> casualPhotoService.deleteCasualPhoto(id), CASUAL_PHOTO_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCasualPhotoPage() {
        // mock 数据
        CasualPhotoDO dbCasualPhoto = randomPojo(CasualPhotoDO.class, o -> { // 等会查询到
            o.setName(null);
            o.setProcessInstanceId(null);
            o.setVulnerabilityTypeId(null);
            o.setVulnerabilityTypeName(null);
            o.setVulnerabilityLevel(null);
            o.setOccurTime(null);
            o.setOccurLocation(null);
            o.setDeviceIds(null);
            o.setDeviceNames(null);
            o.setJudgeId(null);
            o.setJudgeName(null);
            o.setCopierForIds(null);
            o.setCopierForName(null);
            o.setDescription(null);
            o.setAttach(null);
            o.setDeptId(null);
            o.setDeptName(null);
            o.setLimitTime(null);
            o.setActualTime(null);
            o.setState(null);
            o.setCreateTime(null);
        });
        casualPhotoMapper.insert(dbCasualPhoto);
        // 测试 name 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setName(null)));
        // 测试 processInstanceId 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setProcessInstanceId(null)));
        // 测试 vulnerTypeId 不匹配
//       casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setVulnerTypeId(null)));
//       // 测试 vulnerTypeName 不匹配
//       casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setVulnerTypeName(null)));
//       // 测试 vulnerLevel 不匹配
//       casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setVulnerLevel(null)));
        // 测试 occurTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setOccurTime(null)));
        // 测试 occurLocation 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setOccurLocation(null)));
        // 测试 deviceIds 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeviceIds(null)));
        // 测试 deviceNames 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeviceNames(null)));
        // 测试 judgeId 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setJudgeId(null)));
        // 测试 judgeName 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setJudgeName(null)));
        // 测试 copierForIds 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setCopierForIds(null)));
        // 测试 copierForName 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setCopierForName(null)));
        // 测试 desc 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDescription(null)));
        // 测试 attach 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setAttach(null)));
        // 测试 deptId 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeptId(null)));
        // 测试 deptName 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeptName(null)));
        // 测试 limitTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setLimitTime(null)));
        // 测试 actualTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setActualTime(null)));
        // 测试 state 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setState(null)));
        // 测试 createTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setCreateTime(null)));
        // 准备参数
        CasualPhotoPageReqVO reqVO = new CasualPhotoPageReqVO();
        reqVO.setName(null);
        reqVO.setProcessInstanceId(null);
//       reqVO.setVulnerTypeId(null);
//       reqVO.setVulnerTypeName(null);
//       reqVO.setVulnerLevel(null);
//       reqVO.setOccurTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setOccurLocation(null);
        reqVO.setDeviceIds(null);
        reqVO.setDeviceNames(null);
        reqVO.setJudgeId(null);
        reqVO.setJudgeName(null);
        reqVO.setCopierForIds(null);
        reqVO.setCopierForName(null);
        reqVO.setDescription(null);
        reqVO.setAttach(null);
        reqVO.setDeptId(null);
        reqVO.setDeptName(null);
//       reqVO.setLimitTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setActualTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setState(null);
        reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        PageResult<CasualPhotoDO> pageResult = casualPhotoService.getCasualPhotoPage(reqVO);
        // 断言
        assertEquals(1, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbCasualPhoto, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetCasualPhotoList() {
        // mock 数据
        CasualPhotoDO dbCasualPhoto = randomPojo(CasualPhotoDO.class, o -> { // 等会查询到
            o.setName(null);
            o.setProcessInstanceId(null);
//           o.setVulnerTypeId(null);
//           o.setVulnerTypeName(null);
//           o.setVulnerLevel(null);
            o.setOccurTime(null);
            o.setOccurLocation(null);
            o.setDeviceIds(null);
            o.setDeviceNames(null);
            o.setJudgeId(null);
            o.setJudgeName(null);
            o.setCopierForIds(null);
            o.setCopierForName(null);
            o.setDescription(null);
            o.setAttach(null);
            o.setDeptId(null);
            o.setDeptName(null);
            o.setLimitTime(null);
            o.setActualTime(null);
            o.setState(null);
            o.setCreateTime(null);
        });
        casualPhotoMapper.insert(dbCasualPhoto);
        // 测试 name 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setName(null)));
        // 测试 processInstanceId 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setProcessInstanceId(null)));
//       // 测试 vulnerTypeId 不匹配
//       casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setVulnerTypeId(null)));
//       // 测试 vulnerTypeName 不匹配
//       casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setVulnerTypeName(null)));
//       // 测试 vulnerLevel 不匹配
//       casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setVulnerLevel(null)));
        // 测试 occurTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setOccurTime(null)));
        // 测试 occurLocation 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setOccurLocation(null)));
        // 测试 deviceIds 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeviceIds(null)));
        // 测试 deviceNames 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeviceNames(null)));
        // 测试 judgeId 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setJudgeId(null)));
        // 测试 judgeName 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setJudgeName(null)));
        // 测试 copierForIds 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setCopierForIds(null)));
        // 测试 copierForName 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setCopierForName(null)));
        // 测试 desc 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDescription(null)));
        // 测试 attach 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setAttach(null)));
        // 测试 deptId 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeptId(null)));
        // 测试 deptName 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setDeptName(null)));
        // 测试 limitTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setLimitTime(null)));
        // 测试 actualTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setActualTime(null)));
        // 测试 state 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setState(null)));
        // 测试 createTime 不匹配
        casualPhotoMapper.insert(cloneIgnoreId(dbCasualPhoto, o -> o.setCreateTime(null)));
        // 准备参数
        CasualPhotoExportReqVO reqVO = new CasualPhotoExportReqVO();
        reqVO.setName(null);
        reqVO.setProcessInstanceId(null);
//       reqVO.setVulnerTypeId(null);
//       reqVO.setVulnerTypeName(null);
//       reqVO.setVulnerLevel(null);
//       reqVO.setOccurTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setOccurLocation(null);
        reqVO.setDeviceIds(null);
        reqVO.setDeviceNames(null);
        reqVO.setJudgeId(null);
        reqVO.setJudgeName(null);
        reqVO.setCopierForIds(null);
        reqVO.setCopierForName(null);
        reqVO.setDescription(null);
        reqVO.setAttach(null);
        reqVO.setDeptId(null);
        reqVO.setDeptName(null);
//       reqVO.setLimitTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setActualTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
        reqVO.setState(null);
//       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

        // 调用
        List<CasualPhotoDO> list = casualPhotoService.getCasualPhotoList(reqVO);
        // 断言
        assertEquals(1, list.size());
        assertPojoEquals(dbCasualPhoto, list.get(0));
    }

}
