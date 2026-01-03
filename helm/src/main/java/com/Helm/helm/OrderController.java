package com.Helm.helm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @Value("${spring.application.name}")
    private String appName;

    @Value("${application.message:Hello}")
    private String message;

    @Value("${db.user}")
    private String dbUser;


    @GetMapping("/details")
    public String test() {
        return """
            App: %s
            Message: %s
            DB User: %s
            """.formatted(appName, message, dbUser);
    }
}