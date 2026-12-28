package com.example.service.impl;


import com.example.entity.SysUser;
import com.example.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    SysUserService sysUserService;

    @Override
    public UserDetails loadUserByUsername(String s) throws UsernameNotFoundException {
        // 调用之前的方法，根据用户名查询用户
        SysUser sysUser = sysUserService.getByUsername(s);
        // 用户不存在则抛出认证异常
        if (sysUser == null) {
            throw new UsernameNotFoundException("用户名或密码不正确");
        }
        // 封装为自定义的UserDetails实现类（AccountUser），并传入权限信息
        return new AccountUser(
                sysUser.getId(),
                sysUser.getUsername(),
                sysUser.getPassword(),
                getUserAuthority(sysUser.getId()) // 这里可能是sysUser.getId()的笔误
        );
    }

    // 注释：用于获取用户的角色、菜单权限（当前逻辑未实现，返回null）
    public List<GrantedAuthority> getUserAuthority(Long userId) {

        String authority = sysUserService.getUserAuthorityInfo(userId);
        return AuthorityUtils.commaSeparatedStringToAuthorityList(authority);


//        return null;
    }
}