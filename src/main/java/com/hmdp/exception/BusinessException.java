package com.hmdp.exception;

import com.hmdp.dto.ResultCode;

/**
 * 业务异常
 * <p>
 * 用于封装可预期的业务错误，避免在 Service 层直接返回 Result。
 * 由 {@link com.hmdp.config.WebExceptionAdvice} 统一捕获并包装为响应。
 */
public class BusinessException extends RuntimeException {

    private final ResultCode code;

    public BusinessException(ResultCode code) {
        super(code.getMsg());
        this.code = code;
    }

    public BusinessException(ResultCode code, String message) {
        super(message);
        this.code = code;
    }

    public ResultCode getCode() {
        return code;
    }
}
