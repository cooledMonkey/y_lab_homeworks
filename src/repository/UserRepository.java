package repository;

import entity.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    private Map<String, User> users = new HashMap<>();

    public User findByUsername(String login){
        return users.get(login);
    }

    public void save(User user){
        users.put(user.getUsername(), user);
    }
}
