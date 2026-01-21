package com.scm.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.scm.entities.User;
import com.scm.helpers.helper;
import com.scm.services.UserService;

@ControllerAdvice
public class RootController {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private UserService userService;

    @ModelAttribute
    public void addLoggedInUserInformation(Model model, Authentication authentication) {
        if(authentication == null){
            return;
        }
        
        System.out.println("adding logged in user information  to model");

        String username = helper.getEmailOfLoggedInUser(authentication);
        logger.info("User Logged in: {}", username);

        User user = userService.getUserByEmail(username);
        System.out.println(user);
        logger.info("User name: {}", user.getName());
        logger.info("User email: {}", user.getEmail());

        model.addAttribute("loggedInUser", user);

    }

}
