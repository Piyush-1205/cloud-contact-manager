package com.scm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.entities.User;
import com.scm.forms.UserForm;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }
    

    // Home Page
    @RequestMapping("/home")
    public String home() {
        System.out.println("home page controller");
        return "home";
    }

    // About Page
    @RequestMapping("/about")
    public String aboutPage() {
        System.out.println("about page controller");
        return "about";
    } 
    
    // services Page
    @RequestMapping("/services")
    public String servicesPage() {
        System.out.println("services page controller");
        return "services";
    }  
    
    // Login Page
    @RequestMapping("/login")
    public String loginPage() {
        System.out.println("login page controller");
        return "login";
    }
    
    // Register Page
    @RequestMapping("/register")
    public String registerPage(Model model) {
        System.out.println("register page controller");
         
        UserForm userForm = new UserForm();
        model.addAttribute("userForm", userForm);

        return "register";
    }

    // Contact Page
    @RequestMapping("/contact")
    public String contactPage() {
        System.out.println("contact page controller");
        return "contact";
    }    

    // do-register Page
    @PostMapping("/do-register")
    public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult, HttpSession session) {
        System.out.println("do-register page controller");

        //fetch data from form
        String name = userForm.getName();
        String email = userForm.getEmail();
        String password = userForm.getPassword();
        String about = userForm.getAbout();
        String phoneNumber = userForm.getPhoneNumber(); 


        //validate form data
        if (rBindingResult.hasErrors()) {
            System.out.println("Validation errors: " + rBindingResult.getAllErrors());
            return "register";
        }


        //save data to database
        // UserForm --> User
        // User user = User.builder().
        //         name(name).
        //         email(email).
        //         password(password).
        //         about(about).
        //         phoneNumber(phoneNumber).
        //     build();

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setAbout(about);
        user.setPhoneNumber(phoneNumber);
        user.setProfilePic("");

        User savedUser = userService.saveUser(user);

        System.out.println("Saved User: " + savedUser.getEmail());

        //message success/failure
        //add the message

        Message message = Message.builder()
            .content("Registered successfully! Please login.")
            .type(MessageType.green)
            .build();
            
        session.setAttribute("message", message);


        //redirect to register page
        return "redirect:/register";
    }
}
