package com.ldpst.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ldpst.beans.ShootHandlerBean;
import com.ldpst.utils.RequestManager;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@WebServlet("/api")
public class ControllerServlet extends HttpServlet {
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String x = request.getParameter("x");
        String y = request.getParameter("y");
        String r = request.getParameter("r");

        if (x != null && y != null && r != null) {
            Map<String, BigDecimal> requestBody;
            try {
                requestBody = RequestManager.parseRequestBody(x, y, r);
            } catch (NumberFormatException | NullPointerException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            if (!RequestManager.validate(requestBody)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            RequestDispatcher dispatcher = request.getRequestDispatcher("/iternal/areacheck");
            dispatcher.forward(request, response);
        }

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/iternal/shoots");
        dispatcher.forward(request, response);
    }

    @Override
    public void init() throws ServletException {
    }
}
