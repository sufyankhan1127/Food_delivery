package com.fooddelivery.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Implements ErrorController to replace Spring Boot's default BasicErrorController.
 * This allows custom error handling while avoiding mapping conflicts.
 */
@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {

        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            model.addAttribute("statusCode", statusCode);

            switch (statusCode) {
                case 404 -> model.addAttribute("message", "Page not found.");
                case 403 -> model.addAttribute("message", "Access denied.");
                case 500 -> model.addAttribute("message", "Server error.");
                default -> model.addAttribute("message", "Something went wrong.");
            }
        } else {
            model.addAttribute("statusCode", "Error");
            model.addAttribute("message", "Unexpected error.");
        }

        return "error";
    }
}