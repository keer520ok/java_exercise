package springboot_exercise.controller;

import cn.hutool.core.io.IoUtil;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import poro.User;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    @RequestMapping("/list")
    public List<User> list() {
        InputStream resourceAsStream = this.getClass().getClassLoader().getResourceAsStream("user.txt");
        ArrayList<String> strings = IoUtil.readLines(resourceAsStream, StandardCharsets.UTF_8, new ArrayList<>());
        return strings.stream()
                .map(User::join)
                .toList();
    }
}
