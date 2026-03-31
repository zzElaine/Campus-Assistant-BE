package org.example.controller;

import org.example.pojo.LoginInfo;
import org.example.pojo.Result;
import org.example.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:8080")
@RequestMapping("login")
@RestController
public class LoginController {
    @Autowired
    private LoginService loginService;

    @PostMapping()
    public Result login(@RequestBody LoginInfo loginInfo) {
        System.out.println("用户登录: " + loginInfo.getUsername() + " " + loginInfo.getPassword());
        if (loginInfo.getUsername() == null || loginInfo.getPassword() == null) {
            return Result.error("用户名和密码不能为空");
        }
        LoginInfo result = loginService.login(loginInfo.getUsername(), loginInfo.getPassword());
        if (result != null) {
            // 登录成功，返回用户信息（包含ID和用户名）
            return Result.success(result);
        } else {
            return Result.error("用户名或密码错误");
        }
    }

    @PostMapping("/register")
    public Result register(@RequestBody LoginInfo loginInfo) {
        System.out.println("用户注册: " + loginInfo.getUsername() + " " + loginInfo.getPassword());

        // 基础验证
        if (loginInfo.getUsername() == null || loginInfo.getPassword() == null) {
            return Result.error("用户名和密码不能为空");
        }

        String username = loginInfo.getUsername().trim();
        String password = loginInfo.getPassword().trim();

        if (username.isEmpty() || password.isEmpty()) {
            return Result.error("用户名和密码不能为空");
        }

        // 直接返回Service层的结果
        return loginService.register(username, password);
    }
}