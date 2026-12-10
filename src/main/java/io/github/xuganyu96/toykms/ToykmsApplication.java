package io.github.xuganyu96.toykms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class HealthCheckController {
    @GetMapping("/health")
    public String checkHealth() {
        return "Ok\n";
    }
}

@SpringBootApplication
public class ToykmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ToykmsApplication.class, args);
    }

}
