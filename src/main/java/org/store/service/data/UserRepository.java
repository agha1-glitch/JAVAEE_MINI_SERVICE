package org.store.service.data;

import org.store.service.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    public static List<User> users = new ArrayList<>();

    static {
        users.add(new User("abd","abd","abd@gmail.com", "aaa", "verkaufer"));
        users.add(new User("mo","mo","test@test.com", "1234","verkaufer"));
        users.add(new User("ah","ah","user@demo.com", "pass","kaufer"));
    }
}
