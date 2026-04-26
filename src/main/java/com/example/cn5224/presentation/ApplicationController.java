package com.example.cn5224.presentation;

import com.example.cn5224.application.usecase.SubmitApplicationUseCase;
import com.example.cn5224.application.usecase.ApproveApplicationUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ApplicationController {

    private final SubmitApplicationUseCase submitUseCase;
    private final ApproveApplicationUseCase approveUseCase;

    public ApplicationController(SubmitApplicationUseCase submitUseCase,
                                 ApproveApplicationUseCase approveUseCase) {
        this.submitUseCase = submitUseCase;
        this.approveUseCase = approveUseCase;
    }

    // Displays the User page
    @GetMapping("/submit")
    public String showSubmitPage(Model model) {
        model.addAttribute("allRequests", submitUseCase.getAll());
        return "submit";
    }

    // Displays the Admin page
    @GetMapping("/admin")
    public String showAdminPage(Model model) {
        model.addAttribute("allRequests", submitUseCase.getAll());
        return "admin";
    }

    // Handles submissions from both Admin and User
    @PostMapping("/submit")
    public String submit(@RequestParam String license,
                         @RequestParam String applicantName,
                         @RequestParam String applicantEmail,
                         @RequestParam(defaultValue = "false") boolean priority,
                         HttpServletRequest request) {
        submitUseCase.execute(license, applicantName, applicantEmail, priority);
        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/submit");
    }

    // This is the core "Approve/Reject" logic
    @PostMapping("/decision")
    public String decision(@RequestParam Long id, @RequestParam String status) {
        // status will be "APPROVED" or "REJECTED" from the HTML buttons
        approveUseCase.execute(id, status);
        return "redirect:/admin";
    }
}