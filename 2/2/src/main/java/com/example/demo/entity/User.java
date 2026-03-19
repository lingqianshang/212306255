package com.example.demo.entity;

/**
 * 用户实体类，映射前端传递的用户数据
 */
public class User {
    private String name; // 用户名
    private Long id;     // 用户ID
    private Integer age; // 用户年龄

    // 无参构造（必须，JSON反序列化需要）
    public User() {
    }

    // 全参构造
    public User(String name, Long id, Integer age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    // Getter和Setter方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    // 重写toString，方便控制台打印用户信息
    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", age=" + age +
                '}';
    }
}