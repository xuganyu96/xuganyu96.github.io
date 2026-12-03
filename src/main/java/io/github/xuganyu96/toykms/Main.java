package io.github.xuganyu96.toykms;

import jakarta.annotation.PostConstruct;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
class UserGroup {
    String groupId;

    UserGroup() {
        this.groupId = null;
    }

    @PostConstruct
    void setGroupId() {
        this.groupId = "admin";
    }

    @Override
    public String toString() {
        return "<UserGroup id=" + this.groupId + ">";
    }
}

@Component
class User {
    UserGroup userGroup;
    String username;

    User(UserGroup group) {
        this.username = null;
        this.userGroup = group;
    }

    @Override
    public String toString() {
        return "<User username=" + this.username + " group=" + this.userGroup + ">";
    }
}

@Configuration
@ComponentScan("io.github.xuganyu96.toykms")
class ApplicationConfig {
}

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
                ApplicationConfig.class)) {
            User root = context.getBean(User.class);
            UserGroup adminGroup = context.getBean(UserGroup.class);
            System.out.println(root);
            System.out.println(adminGroup);
        }
    }
}
