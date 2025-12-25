package org.example.demo.controller;

import org.example.demo.domain.Test;
import org.example.demo.service.TestService;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
public class TestController {

    @Value("${test.hello}")
    private String testHello;

    @Resource
    private TestService testService;
    /**
     * GET POST PUT DELETE
     * @return string
     */
//    @RequestMapping(method = RequestMethod.DELETE)
//    @GetMapping
//    @PutMapping
//    @DeleteMapping
    @RequestMapping("/hello")
    public String hello() {
        return "hello world  222" + testHello;
    }

    @PostMapping("/hello/post")
    public String helloPost(String name) {
        return "hello world post " + name;
    }

    @GetMapping("/test/list")
    public List<Test> list() {
        return testService.list();
    }
}
