package com.jia.springboot1.service;

import com.jia.springboot1.pojo.Blog;
import com.jia.springboot1.pojo.query.BlogQuery;
import com.jia.springboot1.pojo.vo.BlogTypeCount;
import com.jia.springboot1.util.LayUITableResult;

import java.util.List;

//接口定义一个标准，没有实现，交给子类去实现
public interface IBlogService {

    LayUITableResult list(BlogQuery blogQuery);

    void deleteById(Integer id);

    void deleteAll(Integer[] ids);
    void add(Blog blog);

    List<BlogTypeCount> selectBlogTypeCount();

    //List<Blog> list();
}