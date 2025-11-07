package com.shiro.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student") // 映射到数据库中的 student 表
public class Student {

    @Id
    private Long id; // 主键

    private String studentId; // 对应数据库字段 student_id
    private String phoneNumber; // 对应数据库字段 phone_number
    private String password; // 对应数据库字段 password

    // 必须有无参构造函数
    public Student() {}

    // **重要：提供 Getter 方法**
    public Long getId() { return id; }
    public String getStudentId() { return studentId; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPassword() { return password; }

    // 实际项目中也需要 Setter，这里省略
    public void setId(Long id) { this.id = id; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setPassword(String password) { this.password = password; }
}