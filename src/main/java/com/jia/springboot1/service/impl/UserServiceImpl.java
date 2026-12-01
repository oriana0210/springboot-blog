package com.jia.springboot1.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.jia.springboot1.mapper.UserMapper;
import com.jia.springboot1.pojo.User;
import com.jia.springboot1.service.IUserService;
import com.jia.springboot1.util.LayUITableResult;
import com.jia.springboot1.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService {
    @Autowired
    private UserMapper userMapper;


    @Override
    public LayUITableResult list(com.jia.springboot1.pojo.query.UserQuery userQuery) {
        //开启分页

        PageHelper.startPage(userQuery.getPage(), userQuery.getLimit());
        //因为我们使用PageHelper开启了分页，那么查找所有的sql语句会自动拼接分页参数limit

        List<User> list = userMapper.list(userQuery);
        PageInfo pageInfo = new PageInfo(list);
        long totalCount = pageInfo.getTotal();

        return LayUITableResult.ok((int) totalCount, list);
    }

    @Override
    @Transactional
    public void deleteById(Integer id) {
        userMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void deleteAll(Integer[] ids) {
        //一条 SQL 批量删除，配合事务，中途失败整体回滚
        if (ids != null && ids.length > 0) {
            userMapper.deleteByIds(ids);
        }
    }

    @Override
    @Transactional
    public void add(User user) {
        //入库前先把明文密码哈希，避免密码明文落库
        if (user.getPassword() != null && !PasswordUtil.isHashed(user.getPassword())) {
            user.setPassword(PasswordUtil.encode(user.getPassword()));
        }
        userMapper.add(user);
    }

    @Override
    @Transactional
    public User login(String name, String password) {
        if (name == null || password == null) {
            return null;
        }
        User user = userMapper.selectByName(name);
        if (user == null) {
            return null;
        }
        String stored = user.getPassword();
        if (PasswordUtil.isHashed(stored)) {
            //新数据：BCrypt 校验
            return PasswordUtil.matches(password, stored) ? user : null;
        }
        //历史数据：库里还是明文时先按明文比对，登录成功后立即升级为 BCrypt 哈希（透明迁移）
        if (stored != null && stored.equals(password)) {
            userMapper.updatePassword(user.getId(), PasswordUtil.encode(password));
            return user;
        }
        return null;
    }
}
