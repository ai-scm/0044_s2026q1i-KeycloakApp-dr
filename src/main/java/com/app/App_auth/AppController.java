package com.app.App_auth;

import java.security.Principal;

import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

 @GetMapping("/")
    public String home(Model model, Principal principal) {
        if (principal != null) {
            model.addAttribute("authenticated", true);
            model.addAttribute("username", ((OAuth2AuthenticatedPrincipal) principal).getAttribute("name"));
        } else {
            model.addAttribute("authenticated", false);
        }
        return "home";
    }

}