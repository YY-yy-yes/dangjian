package org.exmaple.controller;

import org.exmaple.entiy.LoginInfo;
import org.exmaple.entiy.Result;
import org.exmaple.entiy.User;
import org.exmaple.mapper.UserMapper;
import org.exmaple.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class LoginController {

    @Autowired
    private IUserService iUserService;

//    登陆
    @PostMapping("/login")
    public Result login(@RequestBody User user){
         LoginInfo info =  iUserService.login(user);
         if(info!=null){
             return Result.success(info);
         }else {
             return  Result.error("用户名或密码错误");
         }
    }
}
