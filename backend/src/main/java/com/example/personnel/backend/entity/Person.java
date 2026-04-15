package com.example.personnel.backend.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 人员实体类
 * 对应数据库表 persons
 *
 * @author example
 * @since 1.0.0
 */
@Data
public class Person {

    /**
     * 人员ID，主键
     */
    private Long id;

    /**
     * 姓名，不能为空
     */
    private String name;

    /**
     * 性别
     */
    private String gender;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 电话号码
     */
    private String phone;

    /**
     * 所属部门
     */
    private String department;

    /**
     * 职位
     */
    private String position;

    /**
     * 地址
     */
    private String address;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
