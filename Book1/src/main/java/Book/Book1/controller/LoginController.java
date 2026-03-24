package Book.Book1.controller;

import Book.Book1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/admin")
    public String login(@RequestParam String email,
                        @RequestParam String password) {

        boolean isValid = userService.login(email, password);

        if(isValid) {
            return "bookRegistrationAndBookEdit";
        } else {
            return "Invalid Email or Password ❌";
        }
    }
}
