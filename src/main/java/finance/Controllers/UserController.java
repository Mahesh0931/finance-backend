package finance.Controllers;

import finance.Entity.User;
import finance.Entity.Role;
import finance.Service.UserService;
import finance.Utility.AccessService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;
    private final AccessService accessService;

    public UserController(UserService service, AccessService accessService) {
        this.service = service;
        this.accessService = accessService;
    }

    // 🔐 CREATE USER (ADMIN ONLY)
    @PostMapping
    public User createUser(@Valid @RequestBody User user,
                           @RequestHeader("role") Role role) {

        accessService.checkAdmin(role);

        return service.createUser(user);
    }

    // 🔐 GET USERS (ANALYST + ADMIN)
    @GetMapping
    public List<User> getUsers(@RequestHeader("role") Role role) {

        accessService.checkAnalystOrAdmin(role);

        return service.getAllUsers();
    }
}