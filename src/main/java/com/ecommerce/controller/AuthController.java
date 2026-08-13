package com.ecommerce.controller;

import com.ecommerce.dao.UserDao;
import com.ecommerce.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private UserDao userDao;

    // ✅ OPEN LOGIN PAGE
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String loginPage() {
        return "login";  // login.jsp
    }

    // ✅ OPEN REGISTER PAGE
    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String registerPage() {
        return "register"; // register.jsp
    }

    // ✅ HANDLE LOGIN
    @RequestMapping(value = "/doLogin", method = RequestMethod.POST)
    public String doLogin(String username, String password, HttpSession session, Model model) {

        User user = userDao.login(username, password);

        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/products";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }

    // ✅ HANDLE REGISTER
    @RequestMapping(value = "/doRegister", method = RequestMethod.POST)
    public String doRegister(User user, Model model) {
        if (userDao.usernameExists(user.getUsername())) {
            model.addAttribute("error", "Username is already in use");
            return "register";
        }
        userDao.register(user);
        return "redirect:/login";
    }
}
