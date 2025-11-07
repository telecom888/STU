package com.shiro.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

@RestController
public class LoginController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/api/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        //get前端传来的账号和密码
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        System.out.println("收到登录请求-账号" + username);

        Optional<Student> studentOptional = studentRepository.findByStudentIdOrPhoneNumber(
                username,
                username
        );

        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();

            if (student.getPassword().equals(password)) {
                System.out.println("登录成功 " + username);
                return new LoginResponse(true, "登录成功");
            } else {
                return new LoginResponse(false, "登录失败，账号或密码错误");
            }
        } else {
            return new LoginResponse(false, "登录失败，请检查账号或密码");
        }
    }
}
