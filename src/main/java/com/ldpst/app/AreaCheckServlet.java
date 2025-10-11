package com.ldpst.app;

import com.ldpst.beans.ShootHandlerBean;
import com.ldpst.beans.ShootResult;
import com.ldpst.utils.Checker;
import com.ldpst.utils.RequestManager;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

@WebServlet("/iternal/areacheck")
public class AreaCheckServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String x = request.getParameter("x");
        String y = request.getParameter("y");
        String r = request.getParameter("r");

        Map<String, BigDecimal> requestBody;
        try {
            requestBody = RequestManager.parseRequestBody(x, y, r);
        } catch (NumberFormatException | NullPointerException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        boolean check = Checker.check(requestBody);
        ShootHandlerBean shootHandlerBean = (ShootHandlerBean) getServletContext().getAttribute("shootHandler");

        long startTime = (long) request.getAttribute("timestamp");
        String date = (String) request.getAttribute("date");

        ShootResult shootResult = buildShootResult(x, y, r, date, check, startTime);

        shootHandlerBean.add(shootResult);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/views/result.jsp");
        dispatcher.forward(request, response);
    }

    private ShootResult buildShootResult(String x, String y, String r, String date, boolean check, long startTime) {
        ShootResult shootResult = new ShootResult();
        shootResult.setX(x);
        shootResult.setY(y);
        shootResult.setR(r);

        shootResult.setDate(date);

        shootResult.setCheck(check);

        String duration = Math.round(((System.nanoTime() - startTime) / 1e6) * 1e6) / 1e6 + " ms";
        shootResult.setDuration(duration);

        nullTest(new Object());

        return shootResult;
    }

    private String nullTest(Object object) {
        return object.toString();
    }

}
