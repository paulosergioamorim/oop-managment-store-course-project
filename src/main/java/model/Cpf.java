/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author paulosergio
 */
public class Cpf {
    private final String value;

    public Cpf(String value) {
        this.value = value;
    }

    public static boolean isValid(String cpf) {
        // TODO: Regex Pattern
        return true;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return this.value;
    }
}
