package com.dong.app.base.filter;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.*;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;


@Component
public class ApiFilterRegistrationBean extends FilterRegistrationBean<Filter> {
    @PostConstruct
    public void init(){
        setOrder(2);
        setFilter(new ApiFilter());
        setUrlPatterns(List.of("/api/*"));
    }

    static class ApiFilter implements Filter{
        @Override
        public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
            System.out.println(servletRequest.getRequestId());
            filterChain.doFilter(servletRequest,servletResponse);
        }
    }
}
