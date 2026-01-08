package services;

import exceptions.DomainException;
import models.Customer;
import models.Job;
import models.Professional;
import models.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class UsersService {
    private final List<User> users = new ArrayList<>();

    public void add(User user) throws DomainException {
        Optional<User> existingUserByCpf = users.stream().filter(u -> Objects.equals(user.getCpf(), u.getCpf())).findFirst();

        if (existingUserByCpf.isPresent())
            throw new DomainException("Um usuário com esse CPF já foi cadastrado!");

        Optional<User> existingUserByEmail = users.stream().filter(u -> Objects.equals(user.getEmail(), u.getEmail())).findFirst();

        if (existingUserByEmail.isPresent())
            throw new DomainException("Um usuário com esse email já foi cadastrado!");

        users.add(user);
        System.out.println("Cadastro realizado com sucesso!");
    }

    public Optional<User> getUserByEmail(String email) {
        return users.stream().filter(u -> Objects.equals(u.getEmail(), email)).findFirst();
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Professional> getProfessionals() {
        return users.stream().filter(Professional.class::isInstance).map(Professional.class::cast).toList();
    }

    public List<Professional> getProfessionalsByJob(Job job) {
        return getProfessionals().stream().filter(p -> p.canExecuteJob(job)).toList();
    }

    public List<Customer> getCustomers() {
        return users.stream().filter(Customer.class::isInstance).map(Customer.class::cast).toList();
    }
}
