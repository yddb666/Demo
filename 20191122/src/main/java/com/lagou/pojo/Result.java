package com.lagou.pojo;

import java.io.Serializable;

/**
 * @author yddb
 * @date 2018/7/14 下午7:18
 */
public class Result implements Serializable {
    private Boolean success;// 返回结构状态
    private String message;//返回消息
    private Object data; // 返回数据内容

    public Result(Boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public Result(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public Result() {
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
