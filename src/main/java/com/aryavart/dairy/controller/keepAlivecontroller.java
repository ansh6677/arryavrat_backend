package com.aryavrat.dairy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KeepAliveController {

    @GetMapping("/api/cron")
    public String keepAlive() {
        return "OK";
    }
}
