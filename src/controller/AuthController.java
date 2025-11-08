package controller;

import dto.RegistrationRequest;
import entity.User;
import service.AuditService;
import service.AuthService;
import service.impl.AuthServiceImpl;

import java.util.Optional;

public class AuthController {
    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    public void signIn(String username, String password){
        authService.signIn(username, password);
    }

    public void signOut(){
        authService.signOut();
    }

    public void register(String username, String password){
        RegistrationRequest registrationRequest = new RegistrationRequest(username, password);
        authService.register(registrationRequest);
    }
    public Optional<User> getCurrentUser(){
        return authService.getCurrentUser();
    }
}
