package org.example.quizzy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping(value="/")
    public String indexPage() {
        return "index";
    }

    @GetMapping(value="/signupPage")
    public String signUpPage() {return "signupPage";}

    @GetMapping(value="/signinPage")
    public String signInPage() {return "signinPage";}

    @GetMapping(value="/addQuizPage")
    public String addQuizPage(){
        return "addQuizPage";
    }

    @GetMapping(value="/profile")
    @PreAuthorize("isAuthenticated()")
    public String profilePage() { return "profile"; }


}
