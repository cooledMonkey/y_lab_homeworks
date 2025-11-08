package repository;

import entity.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class UserRepository {
    private Map<String, User> users = new HashMap<>();

    public UserRepository() {
        User user = new User(UUID.randomUUID().toString(), "1", "1");
        users.put(user.getUsername(), user);
    }

    public Optional<User> findByUsername(String login){
        return Optional.ofNullable(users.get(login));
    }

    public void save(User user){
        user.setId(UUID.randomUUID().toString());
        users.put(user.getUsername(), user);
    }
}
