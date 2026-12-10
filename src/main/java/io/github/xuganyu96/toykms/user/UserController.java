package io.github.xuganyu96.toykms.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping("/new")
    public ResponseEntity<String> createUser() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
            .body("User creation is not implemented\n");
    }
}
