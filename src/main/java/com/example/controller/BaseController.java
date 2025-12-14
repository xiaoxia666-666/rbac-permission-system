// 包声明（图中写的是con，实际一般是com）
package com.example.controller;

// 导入的类
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.service.*;
import com.example.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.ServletRequestUtils;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;

// 定义BaseController类
public class BaseController {
    // 自动注入HttpServletRequest对象
    @Autowired
    HttpServletRequest req;

    @Autowired
    RedisUtil redisUtil;

    @Autowired
    SysUserService sysUserService;

    @Autowired
    SysRoleService sysRoleService;

    @Autowired
    SysMenuService sysMenuService;

    @Autowired
    SysUserRoleService sysUserRoleService;

    @Autowired
    SysRoleMenuService sysRoleMenuService;

    //注意这里的Page类导的包是com.baomidou的包
public Page getPage(){
    int current = ServletRequestUtils.getIntParameter(req, "current", 1);
    int size = ServletRequestUtils.getIntParameter(req, "size", 10);
    return new Page(current,size);
}
}