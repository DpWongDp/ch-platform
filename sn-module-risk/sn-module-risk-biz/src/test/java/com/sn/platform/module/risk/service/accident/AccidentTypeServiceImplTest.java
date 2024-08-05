package com.sn.platform.module.risk.service.accident;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeCreateReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeExportReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypePageReqVO;
import com.sn.platform.module.risk.controller.admin.accident.vo.AccidentTypeUpdateReqVO;
import com.sn.platform.module.risk.dal.dataobject.accident.AccidentTypeDO;
import com.sn.platform.module.risk.dal.mysql.accident.AccidentTypeMapper;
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
import static com.sn.platform.module.risk.enums.ErrorCodeConstants.ACCIDENT_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link AccidentTypeServiceImpl} 的单元测试类
 *
 * @author 广西文船
 */
@Import(AccidentTypeServiceImpl.class)
public class AccidentTypeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AccidentTypeServiceImpl accidentTypeService;

    @Resource
    private AccidentTypeMapper accidentTypeMapper;

    @Test
    public void testCreateAccidentType_success() {
        // 准备参数
        AccidentTypeCreateReqVO reqVO = randomPojo(AccidentTypeCreateReqVO.class);

        // 调用
        Long accidentTypeId = accidentTypeService.createAccidentType(reqVO);
        // 断言
        assertNotNull(accidentTypeId);
        // 校验记录的属性是否正确
        AccidentTypeDO accidentType = accidentTypeMapper.selectById(accidentTypeId);
        assertPojoEquals(reqVO, accidentType);
    }

    @Test
    public void testUpdateAccidentType_success() {
        // mock 数据
        AccidentTypeDO dbAccidentType = randomPojo(AccidentTypeDO.class);
        accidentTypeMapper.insert(dbAccidentType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AccidentTypeUpdateReqVO reqVO = randomPojo(AccidentTypeUpdateReqVO.class, o -> {
            o.setId(dbAccidentType.getId()); // 设置更新的 ID
        });

        // 调用
        accidentTypeService.updateAccidentType(reqVO);
        // 校验是否更新正确
        AccidentTypeDO accidentType = accidentTypeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, accidentType);
    }

    @Test
    public void testUpdateAccidentType_notExists() {
        // 准备参数
        AccidentTypeUpdateReqVO reqVO = randomPojo(AccidentTypeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> accidentTypeService.updateAccidentType(reqVO), ACCIDENT_TYPE_NOT_EXISTS);
    }

    @Test
    public void testDeleteAccidentType_success() {
        // mock 数据
        AccidentTypeDO dbAccidentType = randomPojo(AccidentTypeDO.class);
        accidentTypeMapper.insert(dbAccidentType);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbAccidentType.getId();

        // 调用
        accidentTypeService.deleteAccidentType(id);
       // 校验数据不存在了
       assertNull(accidentTypeMapper.selectById(id));
    }

    @Test
    public void testDeleteAccidentType_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> accidentTypeService.deleteAccidentType(id), ACCIDENT_TYPE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAccidentTypePage() {
       // mock 数据
       AccidentTypeDO dbAccidentType = randomPojo(AccidentTypeDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setMeasure(null);
       });
       accidentTypeMapper.insert(dbAccidentType);
       // 测试 code 不匹配
       accidentTypeMapper.insert(cloneIgnoreId(dbAccidentType, o -> o.setCode(null)));
       // 测试 name 不匹配
       accidentTypeMapper.insert(cloneIgnoreId(dbAccidentType, o -> o.setName(null)));
       // 测试 measure 不匹配
       accidentTypeMapper.insert(cloneIgnoreId(dbAccidentType, o -> o.setMeasure(null)));
       // 准备参数
       AccidentTypePageReqVO reqVO = new AccidentTypePageReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setMeasure(null);

       // 调用
       PageResult<AccidentTypeDO> pageResult = accidentTypeService.getAccidentTypePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAccidentType, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAccidentTypeList() {
       // mock 数据
       AccidentTypeDO dbAccidentType = randomPojo(AccidentTypeDO.class, o -> { // 等会查询到
           o.setCode(null);
           o.setName(null);
           o.setMeasure(null);
       });
       accidentTypeMapper.insert(dbAccidentType);
       // 测试 code 不匹配
       accidentTypeMapper.insert(cloneIgnoreId(dbAccidentType, o -> o.setCode(null)));
       // 测试 name 不匹配
       accidentTypeMapper.insert(cloneIgnoreId(dbAccidentType, o -> o.setName(null)));
       // 测试 measure 不匹配
       accidentTypeMapper.insert(cloneIgnoreId(dbAccidentType, o -> o.setMeasure(null)));
       // 准备参数
       AccidentTypeExportReqVO reqVO = new AccidentTypeExportReqVO();
       reqVO.setCode(null);
       reqVO.setName(null);
       reqVO.setMeasure(null);

       // 调用
       List<AccidentTypeDO> list = accidentTypeService.getAccidentTypeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbAccidentType, list.get(0));
    }

}
