package com.shiro.demo;

// 这是一个简单的数据传输对象（DTO）data transform object，用来接收前端传来的JSON数据
public class LoginRequest {
    private String username;
    private String password;

    // 必须有无参构造函数（Spring Boot 需要）
    public LoginRequest() {}

    // 必须有 Getter 和 Setter 方法，Spring Boot 才能自动将 JSON 映射到这些字段
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.setPassword(password);
    }
}