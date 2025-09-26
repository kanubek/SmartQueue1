package com.smartqueue.web;

import com.smartqueue.order.QueueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    private final QueueService queueService;

    public AdminController(QueueService queueService) {
        this.queueService = queueService;
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
        model.addAttribute("waiting", queueService.getWaiting());
        model.addAttribute("serving", queueService.getServing());
        model.addAttribute("lastIssued", queueService.getLastIssued());
        return "admin";
    }

    @PostMapping("/admin/next")
    public String issueNext() {
        queueService.issueNext();
        return "redirect:/admin";
    }

    @PostMapping("/admin/move/{number}")
    public String moveToServing(@PathVariable int number) {
        queueService.moveToServing(number);
        return "redirect:/admin";
    }

    @PostMapping("/admin/remove/{number}")
    public String removeFromServing(@PathVariable int number) {
        queueService.removeFromServing(number);
        return "redirect:/admin";
    }

    @PostMapping("/admin/reset")
    public String resetQueue() {
        queueService.reset();
        return "redirect:/admin";
    }
}
