package org.example.hyperwebapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class WebController {

    @GetMapping("/")
    public Map<String, ?> index() {
        return Map.of("Gurt", "yo");
    }

}
