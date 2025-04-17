package com.sn.platform.module.cockpit.framework.security.filter;

import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static com.sn.platform.framework.web.core.util.WebFrameworkUtils.HEADER_TENANT_ID;

/**
 * @author 鱼丝
 * @version 1.0
 * @description: BIM统一接口租户处理过滤器
 * @date 2025/4/17
 */
public class BimTenantContextWebFilter extends OncePerRequestFilter {

    private final String BIM_KEY = "/bim";
    private final Long TENANT_ID = 1862435255707201537L;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        if(!request.getRequestURI().contains(BIM_KEY)) {
            filterChain.doFilter(request, response);
            return;
        }
        request.setAttribute(HEADER_TENANT_ID, String.valueOf(TENANT_ID));
        TenantContextHolder.setIgnore(false);
        TenantContextHolder.setTenantId(TENANT_ID);
        filterChain.doFilter(request, response);
    }
}
