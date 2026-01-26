package org.wujiaohuang.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.wujiaohuang.pojo.Emp;
import org.wujiaohuang.pojo.LoginInfo;
import org.wujiaohuang.pojo.Result;
import org.wujiaohuang.service.EmpService;

@Slf4j
@RestController
public class LoginController {
    @Autowired
    private EmpService empService;

    //登录
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("登录:{}",emp);
        LoginInfo result = empService.login(emp);
        if(result!=null){
            return Result.success(result);
        }
        return Result.error("用户名或密码错误");
    }
}
