package io.github.xuganyu96.toykms;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class UserGroup {
    String groupId;

    UserGroup(String id) {
        this.groupId = id;
    }

    @Override
    public String toString() {
        return "<UserGroup id=" + this.groupId + ">";
    }
}

class User {
    UserGroup userGroup;
    String username;

    User(String name, UserGroup userGroup) {
        this.username = name;
        this.userGroup = userGroup;
    }

    @Override
    public String toString() {
        return "<User username=" + this.username + " group=" + this.userGroup + ">";
    }
}

@Configuration
class ApplicationConfig {
    @Bean
    UserGroup adminGroup() {
        UserGroup group = new UserGroup("admin");
        return group;
    }

    @Bean
    User root(UserGroup adminGroup) {
        User root = new User("root", adminGroup);
        return root;
    }

}

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class)) {
            User root = context.getBean(User.class);
            UserGroup adminGroup = context.getBean(UserGroup.class);
            System.out.println(root);
            System.out.println(adminGroup);
        }
    }
}
