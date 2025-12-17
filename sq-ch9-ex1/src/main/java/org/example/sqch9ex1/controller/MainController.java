package org.example.sqch9ex1.controller;

import com.sun.tools.javac.Main;
import org.example.sqch9ex1.processor.LoginProcessor;
import org.example.sqch9ex1.service.LoggedUserManagementService;
import org.example.sqch9ex1.service.LoginCountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {
    private final LoggedUserManagementService loggedUserManagementService;
    private final LoginProcessor loginProcessor;
    private final LoginCountService loginCountService;

    public MainController(LoggedUserManagementService loggedUserManagementService,  LoginProcessor loginProcessor, LoginCountService loginCountService) {
        this.loggedUserManagementService = loggedUserManagementService;
        this.loginProcessor = loginProcessor;
        this.loginCountService = loginCountService;
    }

    @GetMapping("/main")
    public String home(
            @RequestParam(required = false) String logout,
            Model model
    ) {
        if (logout != null) {
            loggedUserManagementService.setUsername(null);
        }

        String username = loggedUserManagementService.getUsername();
        int count = loginCountService.getCount();

        if (username == null) {
            return "redirect:/";
        }

        model.addAttribute("username" , username);
        model.addAttribute("loginCount", count);

        return "main.html";
    }


    @PostMapping("/")
    public String loginPost(@RequestParam String username, @RequestParam String password, Model model) {
        loginProcessor.setUsername(username);
        loginProcessor.setPassword(password);
        boolean loggedIn = loginProcessor.login();
        if(loggedIn) {
            loggedUserManagementService.setUsername(username);
            return "redirect:/main";
        }
        model.addAttribute("message", "Login failed!");
        return "login.html";
    }
    @GetMapping("/")
    public String loginGet() {
        return "login.html";
    }
}
