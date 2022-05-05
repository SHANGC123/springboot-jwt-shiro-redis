package com.shangc.project.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangc.project.dao.UserMapper;
import com.shangc.project.entity.User;
import com.shangc.project.service.UserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,User> implements UserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public List<User> getUserList() {
        return userMapper.getUserList();
    }

    @Override
    public User getUserInof(String phone) {
        return userMapper.getUserInof(phone);
    }

    @Override
    public User getUserByPwd(String phone, String pwd) {
        return userMapper.getUserByPwd(phone,pwd);
    }
}
