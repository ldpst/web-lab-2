package com.ldpst.listeners;


import com.ldpst.beans.ShootHandlerBean;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ShootHandlerListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ShootHandlerBean shootHandlerBean = new ShootHandlerBean();
        sce.getServletContext().setAttribute("shootHandler", shootHandlerBean);
    }
}
