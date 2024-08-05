package com.sn.platform.module.rules.service.techniquevolume;

import cn.hutool.core.util.IdUtil;
import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeCreateReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeExportReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumePageReqVO;
import com.sn.platform.module.rules.controller.admin.techniquevolume.vo.TechniqueVolumeUpdateReqVO;
import com.sn.platform.module.rules.dal.dataobject.techniquevolume.TechniqueVolumeDO;
import com.sn.platform.module.rules.dal.mysql.techniquevolume.TechniqueVolumeMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import jakarta.annotation.Resource;
import java.util.List;

import static com.sn.platform.framework.common.util.object.ObjectUtils.cloneIgnoreId;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertPojoEquals;
import static com.sn.platform.framework.test.core.util.AssertUtils.assertServiceException;
import static com.sn.platform.framework.test.core.util.RandomUtils.randomPojo;
import static com.sn.platform.module.rules.enums.ErrorCodeConstants.TECHNIQUE_VOLUME_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link TechniqueVolumeServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(TechniqueVolumeServiceImpl.class)
public class TechniqueVolumeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private TechniqueVolumeServiceImpl techniqueVolumeService;

    @Resource
    private TechniqueVolumeMapper techniqueVolumeMapper;

    @Test
    public void testCreateTechniqueVolume_success() {
        // 准备参数
        TechniqueVolumeCreateReqVO reqVO = randomPojo(TechniqueVolumeCreateReqVO.class);

        // 调用
        String techniqueVolumeId = techniqueVolumeService.createTechniqueVolume(reqVO);
        // 断言
        assertNotNull(techniqueVolumeId);
        // 校验记录的属性是否正确
        TechniqueVolumeDO techniqueVolume = techniqueVolumeMapper.selectById(techniqueVolumeId);
        assertPojoEquals(reqVO, techniqueVolume);
    }

    @Test
    public void testUpdateTechniqueVolume_success() {
        // mock 数据
        TechniqueVolumeDO dbTechniqueVolume = randomPojo(TechniqueVolumeDO.class);
        techniqueVolumeMapper.insert(dbTechniqueVolume);// @Sql: 先插入出一条存在的数据
        // 准备参数
        TechniqueVolumeUpdateReqVO reqVO = randomPojo(TechniqueVolumeUpdateReqVO.class, o -> {
            o.setId(dbTechniqueVolume.getId()); // 设置更新的 ID
        });

        // 调用
        techniqueVolumeService.updateTechniqueVolume(reqVO);
        // 校验是否更新正确
        TechniqueVolumeDO techniqueVolume = techniqueVolumeMapper.selectById(reqVO.getId()); // 获取最新的
        assertPojoEquals(reqVO, techniqueVolume);
    }

    @Test
    public void testUpdateTechniqueVolume_notExists() {
        // 准备参数
        TechniqueVolumeUpdateReqVO reqVO = randomPojo(TechniqueVolumeUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> techniqueVolumeService.updateTechniqueVolume(reqVO), TECHNIQUE_VOLUME_NOT_EXISTS);
    }

    @Test
    public void testDeleteTechniqueVolume_success() {
        // mock 数据
        TechniqueVolumeDO dbTechniqueVolume = randomPojo(TechniqueVolumeDO.class);
        techniqueVolumeMapper.insert(dbTechniqueVolume);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbTechniqueVolume.getId();

        // 调用
        techniqueVolumeService.deleteTechniqueVolume(id);
       // 校验数据不存在了
       assertNull(techniqueVolumeMapper.selectById(id));
    }

    @Test
    public void testDeleteTechniqueVolume_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> techniqueVolumeService.deleteTechniqueVolume(id), TECHNIQUE_VOLUME_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTechniqueVolumePage() {
       // mock 数据
       TechniqueVolumeDO dbTechniqueVolume = randomPojo(TechniqueVolumeDO.class, o -> { // 等会查询到
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setVolume(null);
           o.setVolumeUnit(null);
           o.setVolumeType(null);
           o.setFeedbackVolumeTypeValue(null);
           o.setLeftVolumeTypeValue(null);
           o.setPlanVolumeTypeValue(null);
       });
       techniqueVolumeMapper.insert(dbTechniqueVolume);
       // 测试 planDetailCode 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setPlanDetailName(null)));
       // 测试 volume 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setVolume(null)));
       // 测试 volumeUnit 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setVolumeUnit(null)));
       // 测试 volumeType 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setVolumeType(null)));
       // 测试 feedbackVolumeTypeValue 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setFeedbackVolumeTypeValue(null)));
       // 测试 leftVolumeTypeValue 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setLeftVolumeTypeValue(null)));
       // 测试 planVolumeTypeValue 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setPlanVolumeTypeValue(null)));
       // 准备参数
       TechniqueVolumePageReqVO reqVO = new TechniqueVolumePageReqVO();
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setVolume(null);
       reqVO.setVolumeUnit(null);
       reqVO.setVolumeType(null);
       reqVO.setFeedbackVolumeTypeValue(null);
       reqVO.setLeftVolumeTypeValue(null);
       reqVO.setPlanVolumeTypeValue(null);

       // 调用
       PageResult<TechniqueVolumeDO> pageResult = techniqueVolumeService.getTechniqueVolumePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbTechniqueVolume, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetTechniqueVolumeList() {
       // mock 数据
       TechniqueVolumeDO dbTechniqueVolume = randomPojo(TechniqueVolumeDO.class, o -> { // 等会查询到
           o.setPlanDetailCode(null);
           o.setPlanDetailName(null);
           o.setVolume(null);
           o.setVolumeUnit(null);
           o.setVolumeType(null);
           o.setFeedbackVolumeTypeValue(null);
           o.setLeftVolumeTypeValue(null);
           o.setPlanVolumeTypeValue(null);
       });
       techniqueVolumeMapper.insert(dbTechniqueVolume);
       // 测试 planDetailCode 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setPlanDetailCode(null)));
       // 测试 planDetailName 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setPlanDetailName(null)));
       // 测试 volume 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setVolume(null)));
       // 测试 volumeUnit 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setVolumeUnit(null)));
       // 测试 volumeType 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setVolumeType(null)));
       // 测试 feedbackVolumeTypeValue 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setFeedbackVolumeTypeValue(null)));
       // 测试 leftVolumeTypeValue 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setLeftVolumeTypeValue(null)));
       // 测试 planVolumeTypeValue 不匹配
       techniqueVolumeMapper.insert(cloneIgnoreId(dbTechniqueVolume, o -> o.setPlanVolumeTypeValue(null)));
       // 准备参数
       TechniqueVolumeExportReqVO reqVO = new TechniqueVolumeExportReqVO();
       reqVO.setPlanDetailCode(null);
       reqVO.setPlanDetailName(null);
       reqVO.setVolume(null);
       reqVO.setVolumeUnit(null);
       reqVO.setVolumeType(null);
       reqVO.setFeedbackVolumeTypeValue(null);
       reqVO.setLeftVolumeTypeValue(null);
       reqVO.setPlanVolumeTypeValue(null);

       // 调用
       List<TechniqueVolumeDO> list = techniqueVolumeService.getTechniqueVolumeList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbTechniqueVolume, list.get(0));
    }
    
    private String randomStringId() {
        return IdUtil.fastSimpleUUID();
    }

}
