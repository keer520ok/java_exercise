package springboot_exercise.dao.impl;

import cn.hutool.core.io.IoUtil;
import org.springframework.stereotype.Repository;
import springboot_exercise.dao.UserDao;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {
    @Override
    public List<String> listUserLines() {
        try (InputStream is = this.getClass().getClassLoader().getResourceAsStream("user.txt")) {
            return IoUtil.readLines(is, StandardCharsets.UTF_8, new ArrayList<>());
        } catch (IOException e) {
            throw new RuntimeException("読み取りエラー", e);
        }
    }
}
