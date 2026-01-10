package models;

import exceptions.DomainException;
import services.StringHasher;

import java.util.regex.Pattern;

public abstract class User {
    private static final String cpfRegex = Pattern.compile("^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$").pattern();
    private static final String emailRegex = Pattern.compile("[\\w.-]+@gmail\\.com").pattern();

    private String name;
    private String cpf;
    private String email;
    private String passwordHash;

    public User(String name, String cpf, String email, String password) throws DomainException {
        setName(name);
        setCpf(cpf);
        setEmail(email);
        setPasswordHash(StringHasher.hash(password));
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) throws DomainException {
        if (!cpf.matches(cpfRegex))
            throw new DomainException("CPF INVALIDO (DIGITE NO FORMATO 111.222.333-44)");

        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws DomainException {
        if (!email.matches(emailRegex))
            throw new DomainException("EMAIL INVALIDO (DIGITE NO FORMATO algumacoisa@gmail.com)");

        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public String toString() {
        return name;
    }
}
