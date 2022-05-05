package com.shangc.project.controlller;


import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.shangc.framwork.result.ResponseResult;
import com.shangc.framwork.util.JwtUtils;
import com.shangc.project.entity.User;
import com.shangc.project.service.UserService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/login")
public class LoginController {

    @Resource
    private UserService userService;

    @GetMapping("/login")
    public void login(User user, HttpServletRequest request, HttpServletResponse response){
        UsernamePasswordToken usernamePasswordToken = new UsernamePasswordToken(user.getMobile(),user.getPwd());
        try {
            SecurityUtils.getSubject().login(usernamePasswordToken);
            PrintWriter writer= response.getWriter();
            Map<String,String> map = new HashMap<>();
            map.put("ceshi","ceshi");
            map.put("sign",JwtUtils.sign(user.getMobile(),user.getPwd(),36000));
            writer.write(JSONObject.toJSONString(map));
            writer.flush();
            writer.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
