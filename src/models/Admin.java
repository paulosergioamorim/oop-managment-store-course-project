package models;

import exceptions.DomainException;

public class Admin extends User {
    public Admin(String name, String cpf, String email, String password) throws DomainException {
        super(name, cpf, email, password);
    }
}
