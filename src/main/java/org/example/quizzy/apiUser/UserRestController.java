package org.example.quizzy.apiUser;

import lombok.RequiredArgsConstructor;
import org.example.quizzy.model.User;
import org.example.quizzy.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value="/user")
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;

    @GetMapping
    public List<User> findAll() { return userService.findAllUsers();}

    @PostMapping
    public User saveUser(@RequestBody User user) {
        return userService.addUser(user);
    }

}
