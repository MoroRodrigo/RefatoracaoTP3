package br.com.ecommerce.model;

/**
 * Representa um cliente do sistema.
 * Esta classe encapsula informações básicas que podem
 * ser reutilizadas em diferentes partes da aplicação.
 */
public class Client {

    private String name;
    private String email;

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}