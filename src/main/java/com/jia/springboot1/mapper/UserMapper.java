package com.jia.springboot1.mapper;

import com.jia.springboot1.pojo.User;
import com.jia.springboot1.pojo.query.UserQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    List<User> list(UserQuery userQuery);

    void add(User user);

    void deleteById(Integer id);

    void deleteByIds(@Param("ids") Integer[] ids);

    /** 登录用：按用户名查用户（含密码哈希），密码校验在 Service 层用 BCrypt 做 */
    User selectByName(@Param("name") String name);

    /** 把密码更新为新的（哈希）值，用于历史明文密码登录成功后的自动升级 */
    void updatePassword(@Param("id") Integer id, @Param("password") String password);
}
