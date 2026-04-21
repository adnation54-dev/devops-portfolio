package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/")
    public String home() {
        return """
        <h1>Adarsh - DevOps Engineer</h1>
        <p>Skills: Docker, Kubernetes, Jenkins, Terraform, AWS</p>
        <p>Projects: CI/CD Pipeline, GitOps with ArgoCD</p>
        <p>Status: Open for DevOps Opportunities 🚀</p>
        """;
    }
}
