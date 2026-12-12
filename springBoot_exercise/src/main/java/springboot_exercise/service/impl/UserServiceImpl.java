package springboot_exercise.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot_exercise.dao.UserDao;
import springboot_exercise.poro.User;
import springboot_exercise.service.UserService;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserDao userDao;

    @Autowired
    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }


    @Override
    public List<User> listUsers() {
        List<String> lines = userDao.listUserLines();
        return lines.stream()
                .map(User::parseLine)
                .toList();
    }
}
