package ru.itk.oauthspring.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.itk.oauthspring.exception.UserException;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(UserException.class)
    public String handleUserNotFound(UserException e, RedirectAttributes redirectAttributes) {

        logger.error("Ошибка аутентификации: {}", e.getMessage());
        redirectAttributes.addFlashAttribute("error", "Пользователь не зарегистрирован в системе");

        return "redirect:/";

    }

    @ExceptionHandler(AuthenticationException.class)
    public String handleAuthenticationException(AuthenticationException e, RedirectAttributes redirectAttributes) {

        logger.error("Ошибка аутентификации: {}", e.getMessage());
        redirectAttributes.addFlashAttribute("error", "Ошибка аутентификации");

        return "redirect:/";

    }

    @ExceptionHandler(AccessDeniedException.class)
    public ModelAndView handleAccessDeniedException(AccessDeniedException e) {

        logger.warn("Доступ запрещен: {}", e.getMessage());

        ModelAndView mav = new ModelAndView("error");
        mav.addObject("status", 403);
        mav.addObject("error", "Доступ запрещен");
        mav.addObject("message", "У вас недостаточно прав для доступа к этой странице.");
        mav.setStatus(HttpStatus.FORBIDDEN);

        return mav;

    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleGenericException(Exception e) {

        logger.error("Непредвиденная ошибка: ", e);

        ModelAndView mav = new ModelAndView("error");
        mav.addObject("status", 500);
        mav.addObject("error", "Внутренняя ошибка сервера");
        mav.addObject("message", "Произошла ошибка. Пожалуйста, попробуйте позже.");
        mav.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);

        return mav;

    }

    @ExceptionHandler(org.springframework.security.oauth2.core.OAuth2AuthenticationException.class)
    public String handleOAuth2Exception(OAuth2AuthenticationException e, RedirectAttributes redirectAttributes) {

        logger.error("OAuth2 ошибка: {}", e.getMessage());

        if (e.getMessage().contains("expired")) {
            redirectAttributes.addFlashAttribute("error", "Сессия истекла. Пожалуйста, войдите снова.");
        } else {
            redirectAttributes.addFlashAttribute("error", "Ошибка авторизации через GitHub");
        }

        return "redirect:/";

    }

}
