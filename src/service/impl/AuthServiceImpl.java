package service.impl;

import dto.RegistrationRequest;
import entity.User;
import repository.UserRepository;
import service.AuthService;

import java.util.Optional;

public class AuthServiceImpl implements AuthService {
    private UserRepository userRepository = new UserRepository();
    private Optional<User> currentUser = Optional.empty();

    public Optional<User> getCurrentUser() {
        return currentUser;
    }

    @Override
    public void signIn(String username, String password) {
        Optional<User> optionalUser = userRepository.findByUsername(username);
        if(optionalUser.isEmpty()){
            System.out.println("Пользователя с таким username не существует");
        }
        else{
            if(optionalUser.get().getPassword().equals(password)){
                currentUser = Optional.of(optionalUser.get());

            }
            else{
                System.out.println("Неправильный пароль");
            }
        }
    }

    @Override
    public void signOut() {
        currentUser = Optional.empty();
    }

    @Override
    public void register(RegistrationRequest registrationRequest) {
        Optional<User> optionalUser = userRepository.findByUsername(registrationRequest.getUsername());
        if(optionalUser.isPresent()){
            System.out.println("Пользователь с таким username уже существует");
        }
        else{
            User user = new User(registrationRequest.getUsername(), registrationRequest.getPassword());
            userRepository.save(user);
            System.out.println("Пользователь успешно зарегистрирован");
        }
    }
}
