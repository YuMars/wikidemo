package org.example.demo.controller;

import org.example.demo.domain.Demo;
import org.example.demo.service.DemoService;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

//@Controller 返回页面

/**
 * @author red-fish
 */
@RestController // 返回字符串
@MapperScan("com.example.demo.mapper")
@RequestMapping("demo")
public class DemoController {

    @Resource
    private DemoService demoService;
    @GetMapping("/list1")
    public List<Demo> list() {
        return demoService.list();
    }
}
