package com.hmdp.dto;

import lombok.Getter;

/**
 * 统一状态码枚举
 */
@Getter
public enum ResultCode {

    // ===== 系统级别 =====
    SUCCESS(200, "成功"),
    PARAM_ERROR(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录"),
    FORBIDDEN(403, "无权限"),
    NOT_FOUND(404, "资源不存在"),
    SERVER_ERROR(500, "服务器内部错误"),

    // ===== 用户模块 1000 =====
    PHONE_FORMAT_ERROR(1001, "手机号格式错误"),
    CODE_EXPIRED(1002, "验证码已过期"),
    CODE_ERROR(1003, "验证码错误"),
    USER_NOT_EXIST(1004, "用户不存在"),

    // ===== 商铺模块 2000 =====
    SHOP_NOT_FOUND(2001, "商铺不存在"),
    SHOP_TYPE_NOT_FOUND(2002, "商铺类型不存在"),

    // ===== 笔记模块 3000 =====
    BLOG_NOT_FOUND(3001, "笔记不存在"),

    // ===== 优惠券模块 4000 =====
    VOUCHER_STOCK_EMPTY(4001, "库存不足"),
    VOUCHER_ALREADY_GRAB(4002, "每人限购一单，请勿重复下单"),
    VOUCHER_NOT_FOUND(4003, "优惠券不存在");

    private final int code;
    private final String msg;

    ResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

}
