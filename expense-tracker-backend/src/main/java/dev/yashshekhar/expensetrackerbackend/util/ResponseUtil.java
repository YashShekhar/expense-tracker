package dev.yashshekhar.expensetrackerbackend.util;

import dev.yashshekhar.expensetrackerbackend.request.SuccessResponse;

import java.util.List;

public class ResponseUtil {

    public static SuccessResponse successResponse(String status, List<Object> data) {
        return new SuccessResponse(status, data);
    }
}
