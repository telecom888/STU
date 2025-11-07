package com.shiro.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<Student, Long>： Student 是实体类，Long 是主键类型
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * 自定义查询方法：通过 studentId (学号) 或 phoneNumber (手机号) 查询学生记录。
     * Spring Data JPA 会根据方法名自动生成 SQL 查询：
     * SELECT * FROM student WHERE student_id = ? OR phone_number = ?
     */
    Optional<Student> findByStudentIdOrPhoneNumber(String studentId, String phoneNumber);
}