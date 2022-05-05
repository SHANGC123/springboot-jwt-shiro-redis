package com.shangc.framwork.shiroConfig;

import com.shangc.framwork.result.BizException;
import com.shangc.framwork.util.JwtUtils;
import com.shangc.project.entity.User;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.authc.AuthenticatingFilter;
import org.apache.shiro.web.util.WebUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public class JwtFilter extends AuthenticatingFilter {

    @Override
    public boolean onPreHandle(ServletRequest request, ServletResponse response, Object mappedValue) throws Exception {
        HttpServletRequest httpServletRequest = (HttpServletRequest)request;
        if (RequestMethod.OPTIONS.equals(httpServletRequest.getMethod())){
            return false;
        }
        return isAccessAllowed(request,response,null);
    }

    /*@Override
    protected boolean preHandle(ServletRequest request, ServletResponse response) {
        HttpServletRequest httpServletRequest = (HttpServletRequest)request;
        if (RequestMethod.OPTIONS.equals(httpServletRequest.getMethod())){
            return false;
        }
        return isAccessAllowed(request,response,null);
    }*/


    @Override
    protected boolean isLoginRequest(ServletRequest request, ServletResponse response) {
        return this.pathsMatch("/login/login",request);
    }


    @Override
    protected boolean pathsMatch(String path, ServletRequest request) {
        return super.pathsMatch(path,request);
    }




    @Override
    protected boolean executeLogin(ServletRequest request, ServletResponse response) {
        JwtToken jwtToken = this.createToken(request,response);
        if (jwtToken == null){
            throw new BizException(500,"token创建失败,请重新登录");
        }
        try {
            Subject subject = SecurityUtils.getSubject();
            subject.login(jwtToken);
            return this.onLoginSuccess(jwtToken,subject,request,response);
        }catch (Exception e){
            e.printStackTrace();
            throw new BizException(500,"登录失败,请重新登录");
        }
    }


    @Override
    protected boolean onLoginSuccess(AuthenticationToken token, Subject subject, ServletRequest request, ServletResponse response) throws Exception {
        if (token instanceof JwtToken){
            JwtToken jwtToken = (JwtToken)token;
            boolean flag = shouldTokenRefresh(JwtUtils.getIssuedAt(jwtToken.getJwtToken()));
            if (flag){
                User user = (User)subject.getPrincipal();
                String nowToken = JwtUtils.sign(user.getMobile(),user.getPwd(),36000);
                //存入redis
            }
        }
        return super.onLoginSuccess(token,subject,request,response);
    }


    @Override
    protected JwtToken createToken(ServletRequest servletRequest, ServletResponse servletResponse) {
        String token  = this.getAuthzHeader(servletRequest);
        if (StringUtils.isNotBlank(token)){
            return new JwtToken(token);
        }
        return null;
    }


    @Override
    protected boolean isAccessAllowed(ServletRequest servletRequest, ServletResponse servletResponse, Object o) {
        if (this.isLoginRequest(servletRequest,servletResponse)){
            return true;
        }
        try {
            //String token  = this.getAuthzHeader(servletRequest);
            return this.executeLogin(servletRequest,servletResponse);
        }catch (Exception e){
            System.out.println("转发到登录页面");
        }
        return false;
    }

    @Override
    protected boolean onAccessDenied(ServletRequest servletRequest, ServletResponse servletResponse) {
        return false;
    }


    private String getAuthzHeader(ServletRequest request) {
        HttpServletRequest httpRequest = WebUtils.toHttp(request);
        String header = httpRequest.getHeader("x-auth-token");
        String token = StringUtils.removeStart(header, "Bearer ");
        System.out.println("登陆token》》》》》》"+token);
        return token;
    }


    /**
     * 判断是否刷新token
     * @param issueAt
     * @return
     */
    private boolean shouldTokenRefresh(Date issueAt){
        LocalDateTime issueTime = LocalDateTime.ofInstant(issueAt.toInstant(), ZoneId.systemDefault());
        return LocalDateTime.now().minusSeconds(60*60*3).isAfter(issueTime);
    }


}
