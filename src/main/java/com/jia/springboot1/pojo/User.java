package com.jia.springboot1.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class User {
    private Integer id;
    private String name;
    private String password;
    private String nickName;
    private String email;
    private String phone;
    private String image;
    private Integer status;
    private Integer role;
    private Integer deleted;
    private Date gmtCreate;
    private Date gmtModified;



}
