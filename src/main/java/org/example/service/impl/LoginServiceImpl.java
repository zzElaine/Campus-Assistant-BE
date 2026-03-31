package org.example.service.impl;

import org.example.mapper.LoginMapper;
import org.example.pojo.LoginInfo;
import org.example.pojo.Result;
import org.example.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginMapper loginMapper;

    @Override
    public LoginInfo login(String username, String password) {
        return loginMapper.login(username, password);
    }

    @Override
    public Result register(String username, String password) {
        // 检查用户名是否已存在
        LoginInfo existingUser = loginMapper.findByUsername(username);
        if (existingUser != null) {
            return Result.error("用户名已存在"); // 直接返回错误结果
        }

        // 检查用户名长度
        if (username.length() < 3 || username.length() > 20) {
            return Result.error("用户名长度需在3-20位之间");
        }

        // 检查密码长度
        if (password.length() < 6 || password.length() > 20) {
            return Result.error("密码长度需在6-20位之间");
        }

        // 检查用户名格式（只能包含字母、数字、下划线）
        if (!username.matches("^[a-zA-Z0-9_]+$")) {
            return Result.error("用户名只能包含字母、数字和下划线");
        }

        try {
            // 注册用户
            loginMapper.register(username, password);
            return Result.success("注册成功");
        } catch (Exception e) {
            e.printStackTrace();
            // 如果数据库层面出现唯一约束冲突，也返回用户名重复
            if (e.getMessage().contains("Duplicate") || e.getMessage().contains("唯一约束")) {
                return Result.error("用户名已存在");
            }
            return Result.error("注册失败，请重试");
        }
    }


}