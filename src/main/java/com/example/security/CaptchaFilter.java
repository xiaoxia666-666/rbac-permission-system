package com.example.security;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.example.common.exception.CaptchaException;
import com.example.common.lang.Const;
import com.example.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class CaptchaFilter extends OncePerRequestFilter {

    @Autowired
    RedisUtil redisUtil;

    @Autowired
    LoginFailureHandler loginFailureHandler;

    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest,
                                    HttpServletResponse httpServletResponse, FilterChain filterChain)
            throws ServletException, IOException {
        System.out.println("CaptchaFilter_doFilterInternal......");
        String url = httpServletRequest.getRequestURI();
        if("/login".equals(url)&&httpServletRequest.getMethod().equals("POST")){
            try {
                validate(httpServletRequest);
            } catch (CaptchaException e) {
                loginFailureHandler.onAuthenticationFailure(httpServletRequest,httpServletResponse,e);
            }
        }
        filterChain.doFilter(httpServletRequest,httpServletResponse);
    }

    private void validate(HttpServletRequest httpServletRequest){
        String code = httpServletRequest.getParameter("code");
        System.out.println("页面传递的验证码为:"+code);
        String key = httpServletRequest.getParameter("token");
        System.out.println("页面传递的key为:"+key);
        if(StringUtils.isBlank(code)||StringUtils.isBlank(key)){
            throw new CaptchaException("验证码错误");
        }
        // 从Redis中获取指定key对应的验证码（使用hash结构的hget方法）
        String redis_Code = (String) redisUtil.hget(Const.CAPTCHA_KEY, key);
// 控制台打印从Redis取出的验证码
        System.out.println("从Redis中取出的验证码："+redis_Code);
// 对比传入的验证码与Redis中的验证码，不匹配则抛出自定义验证码异常
        if(!code.equals(redis_Code)){
            throw new CaptchaException("验证码错误");
        }
//        if(!code.equals(redisUtil.hget(Const.CAPTCHA_KEY,key))){
//            System.out.println("Redis中的key为:"+redisUtil.hget(Const.CAPTCHA_KEY,key));
//            throw new CaptchaException("验证码错误");
//        }
        redisUtil.hdel(Const.CAPTCHA_KEY,key);
    }
}