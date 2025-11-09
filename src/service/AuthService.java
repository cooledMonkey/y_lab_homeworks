package service;

import dto.RegistrationRequest;
import entity.User;

import java.util.Optional;

public interface AuthService {

    public void signIn(String username, String password);

    public void signOut();

    public void register(RegistrationRequest registrationRequest);

    public Optional<User> getCurrentUser();
}
