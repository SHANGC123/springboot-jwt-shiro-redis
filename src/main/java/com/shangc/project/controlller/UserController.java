package com.shangc.project.controlller;


import com.shangc.project.entity.User;
import com.shangc.project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;


    @ResponseBody
    @RequestMapping("/userList")
    public List<User> getUserList(){
       /* try{
            return userService.getUserList();
        }catch (Exception e){
            System.out.println("-----------");
        }
        return null;*/
        if (userService == null){
            throw new RuntimeException();
        }else{
            return userService.getUserList();
        }
    }
}
