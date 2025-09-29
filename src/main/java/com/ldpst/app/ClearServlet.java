package com.ldpst.app;

import com.ldpst.beans.ShootHandlerBean;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/api/clear")
public class ClearServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        ShootHandlerBean shootHandlerBean = (ShootHandlerBean) getServletContext().getAttribute("shootHandler");
        shootHandlerBean.clear();
    }
}
