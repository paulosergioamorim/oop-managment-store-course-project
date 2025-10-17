/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author paulosergio
 */
public abstract class User {
    private Cpf cpf;
    private EmailAddress email;
    
    public User(Cpf cpf, EmailAddress email) {
        this.cpf = cpf;
        this.email = email;
    }
    
    public String getCpf() {
        return cpf.getValue();
    }
    
    public String getEmail() {
        return email.getValue();
    }
}
