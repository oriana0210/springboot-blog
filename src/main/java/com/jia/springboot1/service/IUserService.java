package com.jia.springboot1.service;

import com.jia.springboot1.pojo.User;
import com.jia.springboot1.util.LayUITableResult;

//接口定义一个标准，没有实现，交给子类去实现
public interface IUserService {

    LayUITableResult list(com.jia.springboot1.pojo.query.UserQuery userQuery);

    void deleteById(Integer id);
    void deleteAll(Integer[] ids);
    void add(User user);

    User login(String name, String password);

}
