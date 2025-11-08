package service.impl;

import dto.RegistrationRequest;
import entity.ActionType;
import entity.AuditRecord;
import entity.User;
import repository.UserRepository;
import service.AuditService;
import service.AuthService;

import java.util.Optional;

public class AuthServiceImpl implements AuthService {
    private UserRepository userRepository = new UserRepository();
    private Optional<User> currentUser = Optional.empty();
    private AuditService auditService;

    public AuthServiceImpl(AuditService auditService) {
        this.auditService = auditService;
    }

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
                auditService.save(new AuditRecord(getCurrentUser().get(), ActionType.LOGIN));
            }
            else{
                System.out.println("Неправильный пароль");
            }
        }
    }

    @Override
    public void signOut() {
        auditService.save(new AuditRecord(getCurrentUser().get(), ActionType.LOGOUT));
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
            auditService.save(new AuditRecord(user, ActionType.REGISTRATION));
        }
    }
}
