package Whatsapp;

import java.util.Map;
import java.util.LinkedHashMap;

class Base_user {
    String userId;
    String userName;
    String lastMessage;
    String lastSeen;
}

class UserRepository {

private Map<String, User> userDB = new LinkedHashMap<>();

    public void save(User user) {
        userDB.put(user.userId, user);
    }

    public User find(String userId) {
        return userDB.get(userId);
    }

    public Map<String, User> findAll() {
        return userDB;
    }
}

class UserService {

    private UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public void register(User user) {
        repo.save(user);
    }

    public User login(String userId) {
        return repo.find(userId);
    }
}

class UserStatusService {
    public void updateLastSeen(User user) {
        user.lastSeen = new java.util.Date().toString();
    }
}

public class User extends Base_user {

    public User(String id, String name) {
        this.userId = id;
        this.userName = name;
        this.lastSeen = "Online";
    }
}
