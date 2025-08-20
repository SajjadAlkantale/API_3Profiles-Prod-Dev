package com.sajjad.profiletest;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;

@RestController
public class profilwtest {

    @Value("${app.mode}")
    private String mode;
    @Value("${spring.datasource.url}")
    private String dburl;

    @GetMapping("/Profiletest")
    public Map<String, Object> profiletest() {
        return Map.of(
                "profile", mode,
                "db", dburl

        );

    }

}
