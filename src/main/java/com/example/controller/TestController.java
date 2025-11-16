package com.example.controller;

// 导入对应的Service接口
import com.example.common.lang.Result;
import com.example.service.SysUserService;
// 自动注入注解的包
import org.springframework.beans.factory.annotation.Autowired;
// Get请求映射注解的包
import org.springframework.web.bind.annotation.GetMapping;
// 标识Rest风格控制器的注解包
import org.springframework.web.bind.annotation.RestController;

// 注意：不要漏@RestController注解（图中提示）
@RestController
public class TestController {

    // 自动注入SysUserService（注意变量名后不要多余空格）
    @Autowired
    SysUserService sysUserService;

    // Get请求映射路径为/test
    @GetMapping("/test")
    public Result test(){
        // 调用Service的list方法并返回结果
        return Result.succ(sysUserService.list());
    }
}