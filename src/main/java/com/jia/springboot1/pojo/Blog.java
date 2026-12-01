package com.jia.springboot1.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class Blog {
    private Integer id;
    private String title;
    private String image;
    private Integer clickCount;
    private String content;
    private Integer typeId;
    private Integer status;
    private Integer deleted;
    private Date gmtCreate;
    private Date gmtModified;
}