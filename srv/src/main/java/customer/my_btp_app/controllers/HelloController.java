package customer.my_btp_app.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class HelloController {

    @GetMapping("/hello")
    public Map<String, String> hello() {
        Map<String, String> result = new HashMap<>();
        result.put("message", "Hello from SAP BTP CAP Application!");
        result.put("timestamp", Instant.now().toString());
        result.put("service", "Java Spring Boot Backend");
        return result;
    }

    @PostMapping("/hello")
    public Map<String, String> helloPost() {
        return hello();
    }
}