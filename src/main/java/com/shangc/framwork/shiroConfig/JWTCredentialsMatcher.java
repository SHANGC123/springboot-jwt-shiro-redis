package com.shangc.framwork.shiroConfig;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.shangc.project.entity.User;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.credential.CredentialsMatcher;


public class JWTCredentialsMatcher implements CredentialsMatcher {

    @Override
    public boolean doCredentialsMatch(AuthenticationToken authenticationToken, AuthenticationInfo authenticationInfo) {
        String token = "";
        try{
            token =((JwtToken)authenticationToken).getJwtToken();
            //校验token是否被篡改
        }catch (Exception e){
            e.printStackTrace();
        }

        Object stord = authenticationInfo.getCredentials();
        String salt = stord.toString();
        try {
            User user = (User) authenticationInfo.getPrincipals().getPrimaryPrincipal();
            Algorithm algorithm = Algorithm.HMAC256(salt);
            JWTVerifier jwtVerifier = JWT.require(algorithm)
                    .withClaim("username",user.getMobile())
                    .build();
            DecodedJWT decodedJWT = jwtVerifier.verify(token);
            String username = decodedJWT.getClaim("username").asString();
            if (username.equals(user.getMobile()))
                return true;
            else
                return false;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
