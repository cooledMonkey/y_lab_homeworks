package service.impl;

import entity.User;
import repository.UserRepository;
import service.AuthService;

public class AuthServiceImpl implements AuthService {
    private UserRepository userRepository = new UserRepository();
    private User currentUser;

    @Override
    public void signIn() {

    }

    @Override
    public void signOut() {

    }

    @Override
    public void register() {

    }
}
