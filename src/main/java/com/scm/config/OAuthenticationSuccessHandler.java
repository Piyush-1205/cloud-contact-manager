package com.scm.config;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.scm.entities.Providers;
import com.scm.entities.User;
import com.scm.helpers.AppConstants;
import com.scm.repositories.UserRepo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuthenticationSuccessHandler implements AuthenticationSuccessHandler{

    Logger logger = LoggerFactory.getLogger(OAuthenticationSuccessHandler.class);

    @Autowired
    private UserRepo userRepo;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
        
        logger.info("OAuth2 Login Successful!");
        
        // identify the provider 
        var oauth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        // get the provider id
        String authorizedClientRegistrationId = oauth2AuthenticationToken.getAuthorizedClientRegistrationId();

        logger.info("Authorized Client Registration Id: " + authorizedClientRegistrationId);

        var oauthUser = (DefaultOAuth2User)authentication.getPrincipal();

        User user = new User();
        user.setUserId(UUID.randomUUID().toString());
        user.setRoleList(List.of(AppConstants.ROLE_USER));
        user.setEmailVerified(true);
        user.setEnabled(true);

        
        // google (then we get google attributes)
        if(authorizedClientRegistrationId.equalsIgnoreCase("google")){

            user.setEmail(oauthUser.getAttribute("email").toString());
            user.setProfilePic(oauthUser.getAttribute("picture").toString());
            user.setName(oauthUser.getAttribute("name").toString());
            user.setProvider(Providers.GOOGLE);
            user.setProviderUserId(oauthUser.getName());
            user.setPassword("google_oauth2_user");
            user.setAbout("This account is created using Google");
        }
        // github (then we get github attributes)
        else if(authorizedClientRegistrationId.equalsIgnoreCase("github")){

            String email = oauthUser.getAttribute( "email") != null ? oauthUser.getAttribute("email").toString() : 
                oauthUser.getAttribute("login").toString() + "@github.com";
            user.setEmail(email);
            user.setProfilePic(oauthUser.getAttribute("avatar_url").toString());
            user.setName(oauthUser.getAttribute("login").toString());
            user.setProvider(Providers.GITHUB);
            user.setProviderUserId(oauthUser.getName());
            user.setPassword("github_oauth2_user");
            user.setAbout("This account is created using Github");
        }

        else{
            logger.info("Unknown Provider :  " + authorizedClientRegistrationId);
        }

        // save user to database which we get from oauth2 provider
        User user2 = userRepo.findByEmail(user.getEmail()).orElse(null);
        if(user2 == null){
            userRepo.save(user);
            logger.info("New user created: " + user.getEmail());
        }

        // github (then we get github attributes)

        // save data to database which we get from oauth2 provider(google or hithub or any other)
        /*
        DefaultOAuth2User user = (DefaultOAuth2User) authentication.getPrincipal();
        String email = user.getAttribute("email").toString();
        String name = user.getAttribute("name").toString();
        String picture = user.getAttribute("picture").toString();

        //create a new user object and set the data and then save it to database
        User user1 = new User();
        user1.setEmail(email);
        user1.setName(name);
        user1.setProfilePic(picture);
        user1.setPassword("password"); 
        user1.setUserId(UUID.randomUUID().toString());
        user1.setProvider(Providers.GOOGLE);
        user1.setEnabled(true);
        user1.setEmailVerified(true);
        user1.setProviderUserId(user.getName());
        user1.setRoleList(List.of(AppConstants.ROLE_USER));
        user1.setAbout("This account is created using google");

        User user2 = userRepo.findByEmail(email).orElse(null);
        if(user2 == null){
            userRepo.save(user1);
            logger.info("New user created: " + email);
        }
            */

        // response.sendRedirect("/user/dashboard");
        // or another method is 
        new DefaultRedirectStrategy().sendRedirect(request, response, "/user/profile");
    }



}
