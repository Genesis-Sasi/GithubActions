package com.javatechie.github;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class GitHubActionsApplication {

    @GetMapping("/getWecome")
    public String welcome(){

        return "Welcome Java Techie";
    }

    public static void main(String[] args) {
        SpringApplication.run(GitHubActionsApplication.class, args);
    }

}
