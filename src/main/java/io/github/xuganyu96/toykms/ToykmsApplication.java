package io.github.xuganyu96.toykms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
class HealthCheck {
    @RequestMapping(value = "/health", method = RequestMethod.GET)
    @ResponseBody
    public String health() {
        return "Ok.";
    }
}

@SpringBootApplication
public class ToykmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ToykmsApplication.class, args);
    }

}
