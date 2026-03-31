package org.example.service;

import org.example.pojo.LoginInfo;
import org.example.pojo.Result;

public interface LoginService {
    LoginInfo login(String username, String password);
    Result register(String username, String password); // 返回 Result 类型
    //LoginInfo findByUsername(String username);
}