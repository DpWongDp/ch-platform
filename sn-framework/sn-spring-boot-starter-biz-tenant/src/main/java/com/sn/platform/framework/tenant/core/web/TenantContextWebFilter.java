package com.sn.platform.framework.tenant.core.web;

import cn.hutool.core.collection.CollUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.framework.tenant.core.enums.TenantWebFilterIgnoreUrlConstants;
import com.sn.platform.framework.tenant.core.service.TenantFrameworkService;
import com.sn.platform.framework.web.core.util.WebFrameworkUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * 多租户 Context Web 过滤器
 * 将请求 Header 中的 tenant-id 解析出来，添加到 {@link TenantContextHolder} 中，这样后续的 DB 等操作，可以获得到租户编号。
 *
 * @author 芋道源码
 */
public class TenantContextWebFilter extends OncePerRequestFilter {

    private final TenantFrameworkService tenantFrameworkService;

    public TenantContextWebFilter(TenantFrameworkService tenantFrameworkService){
        this.tenantFrameworkService = tenantFrameworkService;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        //FIXME:忽略多租户查询接口,待完善!
        if (TenantWebFilterIgnoreUrlConstants.TENANT_AND_CHILD_URL.getUrl().matches(request.getRequestURI())){
            chain.doFilter(request,response);
            return;
        }
        // 设置
        Long tenantId = WebFrameworkUtils.getTenantId(request);
        if (tenantId != null) {
            TenantContextHolder.setTenantId(tenantId);
            List<Long> tenantIdList = tenantFrameworkService.getTenantAndChildrenIds(TenantContextHolder.getTenantId());
            if (CollUtil.isNotEmpty(tenantIdList)){
                TenantContextHolder.setTenantIdList(tenantIdList);
            }
        }
        try {
            chain.doFilter(request, response);
        } finally {
            // 清理
            TenantContextHolder.clear();
        }
    }

}
