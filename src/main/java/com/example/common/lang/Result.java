package com.example.common.lang;

import lombok.Data;
import java.io.Serializable;

// Lombok的@Data注解：自动生成get/set、toString等方法
@Data
public class Result implements Serializable {
    // 响应状态码（如200成功、400失败）
    private int code;
    // 响应消息
    private String msg;
    // 响应数据
    private Object data;


    /**
     * 成功响应（默认状态码200+消息“操作成功”）
     */
    public static Result succ(Object data) {
        // 图中“code:200”是错误写法（Java不支持命名参数），修正为直接传值
        return succ(200, "操作成功", data);
    }


    /**
     * 成功响应（自定义状态码、消息、数据）
     */
    public static Result succ(int code, String msg, Object data) {
        Result r = new Result();
        r.setCode(code);
        r.setMsg(msg);
        r.setData(data);
        return r;
    }


    /**
     * 失败响应（默认状态码400）
     */
    public static Result fail(String msg) {
        // 图中“code:400,msg,data:null”是错误写法，修正为直接传值
        return succ(400, msg, null);
    }


    /**
     * 失败响应（自定义状态码、消息、数据）
     */
    public static Result fail(int code, String msg, Object data) {
        Result r = new Result();
        r.setCode(code);
        r.setMsg(msg);
        r.setData(data);
        return r;
    }
}