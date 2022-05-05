package com.shangc.framwork.shiroConfig;


import com.shangc.project.service.UserService;
import org.apache.shiro.authc.pam.AtLeastOneSuccessfulStrategy;
import org.apache.shiro.authc.pam.ModularRealmAuthenticator;
import org.apache.shiro.mgt.DefaultSessionStorageEvaluator;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.realm.Realm;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.spring.web.config.DefaultShiroFilterChainDefinition;
import org.apache.shiro.spring.web.config.ShiroFilterChainDefinition;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.Filter;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;


/**
 * shiro配置
 */
@Configuration
public class ShiroConfig {



    @Bean
    public SecurityManager securityManager(UserService userService){
        DefaultWebSecurityManager defaultSecurityManager = new DefaultWebSecurityManager();
        ModularRealmAuthenticator modularRealmAuthenticator = new ModularRealmAuthenticator();
        modularRealmAuthenticator.setRealms(Arrays.asList(getJwtRealm(userService),getUserRealm(userService)));
        modularRealmAuthenticator.setAuthenticationStrategy(new AtLeastOneSuccessfulStrategy());
        defaultSecurityManager.setAuthenticator(modularRealmAuthenticator);
        return defaultSecurityManager;
    }


    @Bean
    public DefaultSessionStorageEvaluator sessionStorageEvaluator(){
        DefaultSessionStorageEvaluator defaultSessionStorageEvaluator = new DefaultSessionStorageEvaluator();
        defaultSessionStorageEvaluator.setSessionStorageEnabled(false);
        return defaultSessionStorageEvaluator;
    }



    @Bean("userRealm")
    public Realm getUserRealm(UserService userService){
        UserRealm userRealm = new UserRealm(userService);
        return userRealm;
    }

    @Bean("jwtRealm")
    public Realm getJwtRealm(UserService userService){
        JwtRealm jwtRealm = new JwtRealm(userService);
        return jwtRealm;
    }

    @Bean
    public ShiroFilterFactoryBean shiroFilter(SecurityManager securityManager){
        ShiroFilterFactoryBean shiroFilter = new ShiroFilterFactoryBean();
        shiroFilter.setSecurityManager(securityManager);
        Map<String,Filter> filterMap = shiroFilter.getFilters();
        filterMap.put("authc",new JwtFilter());
        shiroFilter.setFilters(filterMap);
        shiroFilter.setFilterChainDefinitionMap(shiroFilterChainDefinition().getFilterChainMap());
        return shiroFilter;
    }


    @Bean
    public ShiroFilterChainDefinition shiroFilterChainDefinition(){
        DefaultShiroFilterChainDefinition shiroFilterChainDefinition = new DefaultShiroFilterChainDefinition();
        Map<String,String> urlMap = new LinkedHashMap<>();
        urlMap.put("/login","anon");
        urlMap.put("/logout","anon");
        urlMap.put("/rabbitmq","anon");
        urlMap.put("/user/*","authc");
        shiroFilterChainDefinition.addPathDefinitions(urlMap);
        return shiroFilterChainDefinition;
    }


}
