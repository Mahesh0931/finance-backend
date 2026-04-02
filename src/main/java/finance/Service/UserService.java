package finance.Service;

import finance.Entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private Long counter = 1L;

    public User createUser(User user) {

        // ✅ FIX 1: Default active = true
        if (user.getActive() == null) {
            user.setActive(true);
        }

        // ✅ FIX 2: Generate ID
        user.setId(counter++);

        users.add(user);
        return user;
    }

    public List<User> getAllUsers() {
        return users;
    }
}