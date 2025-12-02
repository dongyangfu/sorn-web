package com.lvdouwanzi.pojo.common;


import com.lvdouwanzi.pojo.enums.ResultCode;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;

/**
 * 返回值
 */
public class ResponseResult<T> implements Serializable {

    private static final long serialVersionUID = 7905031755193475610L;

    public static final String SPLIT_PREFIX = "#";

    private Integer code;

    private String msg;

    private T data;

    public ResponseResult(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public ResponseResult(Integer code, String msg) {
        this(code, msg, null);
    }

    public ResponseResult(T data) {
        this(ResultCode.SUCCESS, data);
    }

    public ResponseResult(IResultCode resultCode) {
        this(resultCode.getCode(), resultCode.getMsg(), null);
    }

    public ResponseResult(IResultCode resultCode, T data) {
        this(resultCode.getCode(), resultCode.getMsg(), data);
    }

    public ResponseResult(IBaseException exception) {
        this(exception.getCode(), exception.getMsg(), null);
    }

    public ResponseResult(IBaseException exception, T data) {
        this(exception.getCode(), exception.getMsg(), data);
    }

    public static <T> ResponseResult<T> httpMethodError() {
        return fail(404, "http 请求方法不正确");
    }

    public static <T> ResponseResult<T> fail(int code, String message) {
        return new ResponseResult<>(code, message);
    }

    public static ResponseResult<Void> paramErrorFail(String msg) {
        return new ResponseResult<>(ResultCode.PARAM_ERROR.getCode(), StringUtils.isBlank(msg) ? ResultCode.PARAM_ERROR.getMsg() : msg);
    }

    public static ResponseResult<Object> paramEmptyFail(String msg) {
        return new ResponseResult<>(ResultCode.PARAM_EMPTY.getCode(), StringUtils.isBlank(msg) ? ResultCode.PARAM_EMPTY.getMsg() : msg);
    }

    public static ResponseResult<Object> success() {
        return new ResponseResult<>(ResultCode.SUCCESS);
    }

    public static ResponseResult<Object> success(String msg) {
        return new ResponseResult<>(ResultCode.SUCCESS.getCode(), msg);
    }

    public static ResponseResult<Void> successVoid(String msg) {
        return new ResponseResult<>(ResultCode.SUCCESS.getCode(), msg, null);
    }

    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(ResultCode.SUCCESS, data);
    }

    public ResponseResult() {
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }
}
