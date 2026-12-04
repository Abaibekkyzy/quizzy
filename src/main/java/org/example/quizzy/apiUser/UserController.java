package org.example.quizzy.apiUser;

import org.example.quizzy.model.User;
import org.example.quizzy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/to-sign-up")
    public String register(User user) {

        userService.addUser(user);

        return "redirect:/profile";
    }
}
