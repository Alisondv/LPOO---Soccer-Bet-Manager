package users;

import interfaces.Authenticatable;

// Implementação de Classe Abstrata para cumprir os requisitos de LPOO
public abstract class User implements Authenticatable {
    // Encapsulamento: atributos privados
    private String name;
    private String id;

    // Construtor para inicialização correta dos objetos
    public User(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // Polimorfismo: método abstrato que será sobrescrito pelas subclasses
    public abstract void displayInfo();

    // Métodos de acesso (Getters e Setters)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}