package services;

import exceptions.DomainException;
import models.User;

import java.util.Objects;
import java.util.Optional;

public class AuthService {
    private User currentUser;
    private final UsersService usersService;

    public AuthService(UsersService usersService) {
        this.usersService = usersService;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void signIn(String email, String password) throws DomainException {
        Optional<User> existingUser = usersService.getUserByEmail(email);

        if (existingUser.isEmpty()) throw new DomainException("Usuário não cadastrado no sistema!");

        User user = existingUser.get();

        if (!Objects.equals(user.getPasswordHash(), StringHasher.hash(password)))
            throw new DomainException("Senha inválida!");

        System.out.println("Login realizado com sucesso!");
        currentUser = user;
    }

    public void signUp(User user) throws DomainException {
        usersService.add(user);
    }

    public void signOut() {
        System.out.println("Logout realizado com sucesso!");
        currentUser = null;
    }

    public boolean isLogged() {
        return currentUser != null;
    }
}
