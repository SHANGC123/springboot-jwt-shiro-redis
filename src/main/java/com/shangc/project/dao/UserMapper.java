package com.shangc.project.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shangc.project.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface UserMapper extends BaseMapper<User> {

    List<User> getUserList();

    User getUserInof(@Param("phone") String phone);


    User getUserByPwd(@Param("phone") String phone,@Param("pwd") String pwd);
}