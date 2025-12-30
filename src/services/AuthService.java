package services;

import exceptions.DomainException;
import models.User;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class AuthService {
    private final List<User> users;
    private User currentUser;

    public AuthService(List<User> users) {
        this.users = users;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void signIn(String email, String password) throws DomainException {
        Optional<User> existingUser = users.stream().filter(u -> Objects.equals(u.getEmail(), email)).findFirst();

        if (existingUser.isEmpty()) throw new DomainException("Usuário não cadastrado no sistema!");

        User user = existingUser.get();

        if (!Objects.equals(user.getPasswordHash(), StringHasher.hash(password)))
            throw new DomainException("Senha inválida!");

        System.out.println("Login realizado com sucesso!");
        currentUser = user;
    }

    public void signUp(User user) throws DomainException {
        Optional<User> existingUserByCpf = users.stream().filter(u -> Objects.equals(user.getCpf(), u.getCpf())).findFirst();

        if (existingUserByCpf.isPresent())
            throw new DomainException("Um usuário com esse CPF já foi cadastrado!");

        Optional<User> existingUserByEmail = users.stream().filter(u -> Objects.equals(user.getEmail(), u.getEmail())).findFirst();

        if (existingUserByEmail.isPresent())
            throw new DomainException("Um usuário com esse email já foi cadastrado!");

        users.add(user);
        System.out.println("Cadastro realizado com sucesso!");
    }

    public void signOut() {
        System.out.println("Logout realizado com sucesso!");
        currentUser = null;
    }

    public boolean isLogged() {
        return currentUser != null;
    }
}
