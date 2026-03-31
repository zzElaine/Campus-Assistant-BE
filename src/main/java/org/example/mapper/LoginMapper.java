package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.example.pojo.LoginInfo;

@Mapper
public interface LoginMapper {

    @Select("select id, username, password from users where username = #{username} and password = #{password}")
    LoginInfo login(String username, String password);

    @Select("select id, username, password from users where username = #{username}")
    LoginInfo findByUsername(String username);

    @Insert("insert into users(username, password) values(#{username}, #{password})")
    void register(String username, String password); // 改为 void，不需要返回 Result
}