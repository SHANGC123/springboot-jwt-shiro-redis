package com.shangc.project.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.shangc.project.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserService extends IService<User> {

    List<User> getUserList();

    User getUserInof(String phone);

    User getUserByPwd(@Param("phone") String phone,@Param("pwd") String pwd);
}
