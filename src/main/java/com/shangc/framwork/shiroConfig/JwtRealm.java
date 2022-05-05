package com.shangc.framwork.shiroConfig;

import com.shangc.framwork.util.JwtUtils;
import com.shangc.project.entity.User;
import com.shangc.project.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;

public class JwtRealm extends AuthorizingRealm {

    private UserService userService;

    public JwtRealm(UserService userService){
        this.userService=userService;
        this.setCredentialsMatcher(new JWTCredentialsMatcher());
    }

    @Override
    public boolean supports(AuthenticationToken token) {
        return token instanceof JwtToken;
    }

    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        return new SimpleAuthorizationInfo();
    }

    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken){
        String token = ((JwtToken)authenticationToken).getJwtToken();
        String userName = JwtUtils.getUserInfo(token,"username");
        User user = userService.getUserInof(userName);
        if (user == null){
            throw new AuthenticationException("token过期，请重新登录");
        }

        if (StringUtils.isBlank(token)){
            throw new AuthenticationException("token过期，请重新登录");
        }

        SimpleAuthenticationInfo simpleAuthenticationInfo = new SimpleAuthenticationInfo(user,user.getPwd(),"JwtRealm");
        return simpleAuthenticationInfo;
    }
}
