package ru.itk.oauthspring.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/user")
    public String user(@AuthenticationPrincipal OAuth2User principal, Model model) {

        if (principal == null) {
            logger.warn("Попытка доступа к профилю без аутентификации");
            return "redirect:/";
        }

        model.addAttribute("name", principal.getAttribute("name"));
        model.addAttribute("login", principal.getAttribute("login"));
        model.addAttribute("id", principal.getAttribute("id"));
        model.addAttribute("email", principal.getAttribute("email"));

        String role = principal.getAuthorities().toString();
        model.addAttribute("role", role.contains("ADMIN") ? "ADMIN" : "USER");

        return "user";

    }

    @GetMapping("/admin")
    public String admin(@AuthenticationPrincipal OAuth2User principal) {

        if (principal == null) {
            logger.warn("Неавторизованный доступ к админ-панели");
            return "redirect:/";
        }

        return "admin";

    }

}
