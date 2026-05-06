package com.hmdp.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 统一响应结果
 *
 * @param <T> 响应数据类型
 */
@Data
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Result<T> {

    private Boolean success;
    private Integer code;
    private String errorMsg;
    private T data;
    private Long total;

    // ========== 成功响应 ==========

    public static Result ok() {
        return build(true, ResultCode.SUCCESS.getCode(), null, null, null);
    }

    public static <T> Result<T> ok(T data) {
        return build(true, ResultCode.SUCCESS.getCode(), null, data, null);
    }

    public static Result ok(List<?> data, Long total) {
        return build(true, ResultCode.SUCCESS.getCode(), null, data, total);
    }

    // ========== 失败响应 ==========

    public static <T> Result<T> fail(String errorMsg) {
        return build(false, ResultCode.SERVER_ERROR.getCode(), errorMsg, null, null);
    }

    public static <T> Result<T> fail(ResultCode resultCode) {
        return build(false, resultCode.getCode(), resultCode.getMsg(), null, null);
    }

    public static <T> Result<T> fail(ResultCode resultCode, String errorMsg) {
        return build(false, resultCode.getCode(), errorMsg, null, null);
    }

    // ========== 快捷判断 ==========

    public boolean isSuccess() {
        return Boolean.TRUE.equals(this.success);
    }

    // ========== 私有构造器 ==========

    @SuppressWarnings("unchecked")
    private static <T> Result<T> build(boolean success, int code, String errorMsg, T data, Long total) {
        Result<T> r = new Result<>();
        r.success = success;
        r.code = code;
        r.errorMsg = errorMsg;
        r.data = data;
        r.total = total;
        return r;
    }
}
