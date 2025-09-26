package com.smartqueue.web;

import com.smartqueue.order.QueueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ClientController {

    private final QueueService queueService;

    public ClientController(QueueService queueService) {
        this.queueService = queueService;
    }

    @GetMapping("/client")
    public String dashboard(Model model) {
        model.addAttribute("waiting", queueService.getWaiting());
        model.addAttribute("serving", queueService.getServing());
        return "client";
    }
}
