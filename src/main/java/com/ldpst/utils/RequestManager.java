package com.ldpst.utils;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class RequestManager {
    public static Map<String, BigDecimal> parseRequestBody(String x, String y, String r) throws NumberFormatException, NullPointerException {
        Map<String, BigDecimal> map = new HashMap<>();
        map.put("x", new BigDecimal(x));
        map.put("y", new BigDecimal(y));
        map.put("r", new BigDecimal(r));
        return map;
    }

    public static boolean validate(Map<String, BigDecimal> requestBody) {
        BigDecimal x = requestBody.get("x");
        BigDecimal y = requestBody.get("y");
        BigDecimal r = requestBody.get("r");

        if (y.compareTo(new BigDecimal("-5")) < 0 || y.compareTo(new BigDecimal("3")) > 0) {
            return false;
        }

        try {
            double value = r.doubleValue();
            if (value < 1 || value > 3) {
                return false;
            }
        } catch (ArithmeticException e) {
            return false;
        }
        return true;
    }
}
