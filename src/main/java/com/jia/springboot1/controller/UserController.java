package com.jia.springboot1.controller;

import com.jia.springboot1.pojo.User;
import com.jia.springboot1.pojo.query.UserQuery;
import com.jia.springboot1.service.IUserService;
import com.jia.springboot1.util.LayUITableResult;
import com.jia.springboot1.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private IUserService userService;

    @RequestMapping("/toLogin")
    public String toLogin() {
        return "login";
    }

    @RequestMapping("/login")
    @ResponseBody

        public Result login(String name, String password, HttpSession session) {
            User user = userService.login(name, password);
            if (user != null) {
                //用戶登录后，把用户信息放到session里面
                //每个用户对应一个独立的session会话
                session.setAttribute("user", user);
                //有这个用户，登录成功
                return Result.ok("登录成功");
            } else {
                return Result.error("登录失败");
            }
        }

        @RequestMapping("/logout")
        public String logout(HttpSession session) {
            session.removeAttribute("user");
            return "redirect:/user/toLogin";
        }

        @RequestMapping("/toAdd")
        public String toAdd() {
            return "user_add";
        }

        @RequestMapping("/add")
        @ResponseBody
        public Result add(User user) {
            userService.add(user);
            return Result.ok("添加成功");
        }

        @RequestMapping("/deleteAll")
        @ResponseBody
        public Result deleteAll(Integer[] ids) {
            userService.deleteAll(ids);
            return Result.ok("删除成功");
        }

        @RequestMapping("/deleteById")
        @ResponseBody
        public Result deleteById(Integer id) {
            userService.deleteById(id);
            return Result.ok("删除成功");
        }

        @RequestMapping("/toList")
        public String toList() {
            return "user_list";
        }

        //http://localhost:8080/user/list?page=1&limit=10
        //http://localhost:8080/user/list?page=1&limit=10&name=zhangsan&email=shsdh
        @RequestMapping("/list")
        @ResponseBody
        public LayUITableResult list(UserQuery userQuery) {
            LayUITableResult layUITableResult = userService.list(userQuery);
            return layUITableResult;
        }

    /*
    // /user/deleteById?id=1
    @RequestMapping("/deleteById")
    public String deleteById(Integer id) {
        userService.deleteById(id);
        return "redirect:/user/list";
    }

    @RequestMapping("/toAdd")
    public String toAdd() {
        return "user_add";
    }

    @RequestMapping("/add")
    public String add(User user) {
        System.out.println(user);
        //Alt+Enter
        userService.add(user);

        //添加完之后，重新查找所有数据，展示最新数据
        return "redirect:/user/list";
    }

    @RequestMapping("/list")
    public String list(Model model) {
        List<User> list = userService.list();
        //把查找出来的list数据放到内存里面
        model.addAttribute("list", list);
        //转发到user_list.html这个界面展示数据
        return "user_list";
    }

    // http://localhost:8080/user/list
    @RequestMapping("/list1")
    @ResponseBody   //把数据以JOSN形式返回
    public List<User> list1() {
       *//* User user1 = new User();
        user1.setId(1);
        user1.setName("zhangsan");
        user1.setAge(23);
        User user2 = new User();
        user2.setId(2);
        user2.setName("lisi");
        user2.setAge(23);

        List<User> list = new ArrayList<>();
        list.add(user1);
        list.add(user2);*//*

        List<User> list = userService.list();
        return list;
    }*/
    }