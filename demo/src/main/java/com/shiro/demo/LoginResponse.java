package com.shiro.demo;

public class LoginResponse {
    private boolean success;
    private String message;

    // 构造函数用于快速创建响应对象
    public LoginResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Getter/Setter (省略，但实际项目中应包含)

    public void setSuccess(boolean success) {
        this.success = success;
    }

//    public boolean getSuccess() {
//        return success;
//    }
//
    public void setMessage(String message) {
        this.message = message;
    }


    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}