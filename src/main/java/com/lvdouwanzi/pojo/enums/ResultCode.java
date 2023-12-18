package com.lvdouwanzi.pojo.enums;

import com.lvdouwanzi.pojo.common.IResultCode;

/**
 * 返回值码
 */
public enum ResultCode implements IResultCode {

    /* 10000 ～11000 系统状态码 start */
    SUCCESS(10000, "成功"),

    SYSTEM_ERROR(10001, "系统错误"),

    PARAM_ERROR(10002, "参数错误"),

    LOGIN_EXPIRED(10003, "登录身份过期"),

    IP_BLOCKED(10004, "ip被封禁"),

    PARAM_EMPTY(10005, "参数为空"),

    FUNCTION_DISABLED(10007, "该功能暂时停用"),

    LIMITED_CURRENT(10009, "被限流"),

    TOKEN_INVALID(10010, "用户token无效"),

    DATABASE_LIMITED(10011, "数据库限流"),

    INTERFACE_LIMITED(10012, "接口限流"),

    CANNOT_SUBMIT_REPEATEDLY(10013, "不能重复提交数据"),
    ;

    private Integer code;

    private String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

}
