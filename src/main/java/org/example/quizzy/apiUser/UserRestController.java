package org.example.quizzy.apiUser;

import lombok.RequiredArgsConstructor;
import org.example.quizzy.model.User;
import org.example.quizzy.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value="/user")
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;

    @GetMapping
    public List<User> userList() { return userService.findAllUsers();}

    @PostMapping
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @PutMapping
    public User updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }

    @GetMapping("/me")
    public User getCurrentUser(Authentication authentication) {

        String email = authentication.getName();

        System.out.println("AUTHENTICATED USER: " + email);

        User user = userService.findByEmail(email);

        System.out.println("FOUND USER: " + user);

        return user;
    }

    @PutMapping("/profile")
    public User updateProfile(
            @RequestBody User updatedUser,
            Authentication authentication) {

        String email = authentication.getName();

        User currentUser = userService.findByEmail(email);

        currentUser.setUsername(updatedUser.getUsername());
        currentUser.setEmail(updatedUser.getEmail());

        return userService.updateUser(currentUser);
    }

}
