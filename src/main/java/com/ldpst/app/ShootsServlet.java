package com.ldpst.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ldpst.beans.ShootHandlerBean;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/iternal/shoots")
public class ShootsServlet extends HttpServlet {
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ShootHandlerBean shootHandlerBean = (ShootHandlerBean) getServletContext().getAttribute("shootHandler");
        String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(shootHandlerBean.getResults());

        response.getWriter().write(json);
    }
}
