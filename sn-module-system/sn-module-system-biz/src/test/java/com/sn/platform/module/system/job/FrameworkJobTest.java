package com.sn.platform.module.system.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.sn.platform.framework.desensitize.core.regex.annotation.RegexDesensitize;
import com.sn.platform.module.system.dal.dataobject.dept.DeptDO;
import com.sn.platform.module.system.dal.dataobject.tenant.TenantDO;
import com.sn.platform.module.system.dal.mysql.dept.DeptMapper;
import com.sn.platform.module.system.job.vo.*;
import com.sn.platform.module.system.util.flattening.FlatteningUtils;
import com.sn.platform.module.system.util.flyrise.HttpUtils;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

/**
 * @author wangyusi
 * @version 1.0
 * @description: TODO
 * @date 2024/9/29
 */
@SpringBootTest
public class FrameworkJobTest {

    @Value("${group.code}")
    private String code;

    @Resource
    private FrameworkInformationImportJob job;

    @Resource
    private HttpUtils httpUtils;

    @Resource
    private FlatteningUtils flatteningUtils;

    @Resource
    private DeptMapper deptMapper;

    @Test
    void testJob(){
        WebClient webClient = WebClient.create();
        //根据集团code拿到集团第三方id
//        String code = "EB9RYYXV";
        String tokenValue = "c2cf87dc-58a8-4d02-8db9-915cfa6c0be0";
        Mono<GroupInfoRespVO> groupInfoVoMono = webClient.get()
                .uri("http://39.108.55.230:31080/operate-api/group/v1/info/{code}",code)
                .header("Authorization", "Bearer " + tokenValue)
                .retrieve()
                .bodyToMono(GroupInfoRespVO.class);
        GroupInfoRespVO block = groupInfoVoMono.block();
        GroupInfoVO groupInfo = block.getData();
    }

    @Test
    void testJobFramework(){
        WebClient webClient =  WebClient.create("http://39.108.55.230:31080/operate-api");
        String tokenValue = "7ae6933a-0d68-4197-9c0a-6c8bc14ff186";
        String entId = "1762403875734708225";
        Mono<FrameworkInfoRespVO> templateMono = webClient.get()
                .uri("/group/v1/tree?entId={entId}",entId)
                .header("Authorization", "Bearer " + tokenValue)
                .retrieve()
                .bodyToMono(FrameworkInfoRespVO.class);
        FrameworkInfoRespVO block = templateMono.block();
        List<TenantDO> tenantList = new ArrayList<>();
        if (ObjectUtil.isNotEmpty(block.getData())){
            tenantList = flatteningInfo(block.getData());
        }
        System.out.println(tenantList);
    }

    @Test
    void testJobFinal(){
        job.importFrameworkInfoJob();
    }

    @Test
    void testJobDept(){
        WebClient webClient =  WebClient.create("http://39.108.55.230:31080/operate-api");
        String tokenValue = "7ae6933a-0d68-4197-9c0a-6c8bc14ff186";
        String entId = "1833804612425093120";
        Mono<DeptInfoRespVO> deptTemplateMono = webClient.get()
                .uri("/organization/v1/tree/{entId}", entId)
                .header("Authorization", "Bearer " + tokenValue)
                .retrieve()
                .bodyToMono(DeptInfoRespVO.class);
        deptTemplateMono.subscribe(
                response->{
                    if (ObjectUtil.isNotEmpty(response.getData())){
                        //2、响应数据扁平化并处理父子关系
                        List<DeptDO> deptDOList = flatteningUtils.flatteningDeptInfo(response.getData());
                        //3、落库
                        Boolean result = deptMapper.insertOrUpdateBatch(deptDOList);

                    }
                },
                error -> {
                    //错误处理
//                    throw exception(TENANT_OBTAIN_FRAMEWORK_INFO_ERROR);
                }
        );
//        DeptInfoRespVO block = deptTemplateMono.block();
    }

    @Test
    void testGroup(){job.importFrameworkInfoJob();}

    @Test
    void testDept(){
        job.importDeptInfoJob();
    }

    @Test
    void testRole(){
        job.importRoleInfoJob();
    }

    @Test
    void testUser(){job.importUserInfoJob();}



    private List<TenantDO> flatteningInfo(FrameworkInfoTemplateVO info){
        List<TenantDO> tenantList = new ArrayList<>();
        return getList(info, "0", tenantList);
    }

    private List<TenantDO> getList(FrameworkInfoTemplateVO info, String parentId, List<TenantDO> tenantList){
        TenantDO tenantDO = new TenantDO();
        BeanUtils.copyProperties(info,tenantDO);
        tenantDO.setParentId(parentId);
        tenantList.add(tenantDO);
        List<FrameworkInfoTemplateVO> childrenList = info.getChildren();
        if (CollUtil.isNotEmpty(childrenList)){
            for (FrameworkInfoTemplateVO children : childrenList){
                getList(children,info.getId(),tenantList);
            }
        }
        return tenantList;
    }

    @Test
    void testToken(){
        String token = httpUtils.getToken();
    }


}
