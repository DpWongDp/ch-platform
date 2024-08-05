package com.sn.platform.module.security.service.deploydevicerelation;

import com.sn.platform.framework.common.pojo.PageResult;
import com.sn.platform.framework.test.core.ut.BaseDbUnitTest;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationCreateReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationExportReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationPageReqVO;
import com.sn.platform.module.security.controller.admin.deploydevicerelation.vo.DeployDeviceRelationUpdateReqVO;
import com.sn.platform.module.security.dal.dataobject.deploydevicerelation.DeployDeviceRelationDO;
import com.sn.platform.module.security.dal.mysql.deploydevicerelation.DeployDeviceRelationMapper;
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
import static com.sn.platform.module.security.enums.ErrorCodeConstants.DEPLOY_DEVICE_RELATION_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * {@link DeployDeviceRelationServiceImpl} 的单元测试类
 *
 * @author ZhangHH
 */
@Import(DeployDeviceRelationServiceImpl.class)
public class DeployDeviceRelationServiceImplTest extends BaseDbUnitTest {

    @Resource
    private DeployDeviceRelationServiceImpl deployDeviceRelationService;

    @Resource
    private DeployDeviceRelationMapper deployDeviceRelationMapper;

    @Test
    public void testCreateDeployDeviceRelation_success() {
        // 准备参数
        DeployDeviceRelationCreateReqVO reqVO = randomPojo(DeployDeviceRelationCreateReqVO.class);

        // 调用
        String deployDeviceRelationId = deployDeviceRelationService.createDeployDeviceRelation(reqVO);
        // 断言
        assertNotNull(deployDeviceRelationId);
        // 校验记录的属性是否正确
        DeployDeviceRelationDO deployDeviceRelation = deployDeviceRelationMapper.selectById(deployDeviceRelationId);
        assertPojoEquals(reqVO, deployDeviceRelation);
    }

    @Test
    public void testUpdateDeployDeviceRelation_success() {
        // mock 数据
        DeployDeviceRelationDO dbDeployDeviceRelation = randomPojo(DeployDeviceRelationDO.class);
        deployDeviceRelationMapper.insert(dbDeployDeviceRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        DeployDeviceRelationUpdateReqVO reqVO = randomPojo(DeployDeviceRelationUpdateReqVO.class, o -> {
            o.setDeployId(dbDeployDeviceRelation.getDeployId()); // 设置更新的 ID
        });

        // 调用
        deployDeviceRelationService.updateDeployDeviceRelation(reqVO);
        // 校验是否更新正确
        DeployDeviceRelationDO deployDeviceRelation = deployDeviceRelationMapper.selectById(reqVO.getDeployId()); // 获取最新的
        assertPojoEquals(reqVO, deployDeviceRelation);
    }

    @Test
    public void testUpdateDeployDeviceRelation_notExists() {
        // 准备参数
        DeployDeviceRelationUpdateReqVO reqVO = randomPojo(DeployDeviceRelationUpdateReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> deployDeviceRelationService.updateDeployDeviceRelation(reqVO), DEPLOY_DEVICE_RELATION_NOT_EXISTS);
    }

    @Test
    public void testDeleteDeployDeviceRelation_success() {
        // mock 数据
        DeployDeviceRelationDO dbDeployDeviceRelation = randomPojo(DeployDeviceRelationDO.class);
        deployDeviceRelationMapper.insert(dbDeployDeviceRelation);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbDeployDeviceRelation.getDeployId();

        // 调用
        deployDeviceRelationService.deleteDeployDeviceRelation(id);
       // 校验数据不存在了
       assertNull(deployDeviceRelationMapper.selectById(id));
    }

    @Test
    public void testDeleteDeployDeviceRelation_notExists() {
        // 准备参数
        String id = randomInteger().toString();

        // 调用, 并断言异常
        assertServiceException(() -> deployDeviceRelationService.deleteDeployDeviceRelation(id), DEPLOY_DEVICE_RELATION_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeployDeviceRelationPage() {
       // mock 数据
       DeployDeviceRelationDO dbDeployDeviceRelation = randomPojo(DeployDeviceRelationDO.class, o -> { // 等会查询到
           o.setCreateTime(null);
       });
       deployDeviceRelationMapper.insert(dbDeployDeviceRelation);
       // 测试 createTime 不匹配
       deployDeviceRelationMapper.insert(cloneIgnoreId(dbDeployDeviceRelation, o -> o.setCreateTime(null)));
       // 准备参数
       DeployDeviceRelationPageReqVO reqVO = new DeployDeviceRelationPageReqVO();
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<DeployDeviceRelationDO> pageResult = deployDeviceRelationService.getDeployDeviceRelationPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbDeployDeviceRelation, pageResult.getList().get(0));
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetDeployDeviceRelationList() {
       // mock 数据
       DeployDeviceRelationDO dbDeployDeviceRelation = randomPojo(DeployDeviceRelationDO.class, o -> { // 等会查询到
           o.setCreateTime(null);
       });
       deployDeviceRelationMapper.insert(dbDeployDeviceRelation);
       // 测试 createTime 不匹配
       deployDeviceRelationMapper.insert(cloneIgnoreId(dbDeployDeviceRelation, o -> o.setCreateTime(null)));
       // 准备参数
       DeployDeviceRelationExportReqVO reqVO = new DeployDeviceRelationExportReqVO();
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       List<DeployDeviceRelationDO> list = deployDeviceRelationService.getDeployDeviceRelationList(reqVO);
       // 断言
       assertEquals(1, list.size());
       assertPojoEquals(dbDeployDeviceRelation, list.get(0));
    }

}
