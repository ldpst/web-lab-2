package com.ldpst.filters;


import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebFilter("/*")
public class LoggerFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;

        System.out.println("=== FILTER LOG ===");
        System.out.println("Method: " + httpRequest.getMethod());
        System.out.println("URI: " + httpRequest.getRequestURI());
        System.out.println("Query: " + httpRequest.getQueryString());
        System.out.println("Remote Addr: " + httpRequest.getRemoteAddr());

        long startTime = System.currentTimeMillis();
        filterChain.doFilter(servletRequest, servletResponse);
        long duration = System.currentTimeMillis() - startTime;

        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;
        System.out.println("Response status: " + httpResponse.getStatus() + " (" + duration + "ms)");
        System.out.println("================");
    }
}